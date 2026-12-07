package com.pik.core.network

import com.pik.core.security.PiiLogRedactor
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.CertificatePinner
import okhttp3.ConnectionPool
import okhttp3.ConnectionSpec
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.TlsVersion
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.util.UUID
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

data class CertificatePinConfig(
    val host: String,
    val sha256Pins: List<String>,
)

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
    }

    @Provides
    @Singleton
    fun provideValidatedNetworkConfig(): ValidatedNetworkConfig =
        NetworkEnvironmentValidator.validate(
            environmentRaw = BuildConfig.PIK_ENV,
            baseUrlRaw = BuildConfig.API_BASE_URL,
            pinHost = BuildConfig.TLS_PIN_HOST,
            pinSha256Csv = BuildConfig.TLS_PIN_SHA256,
        ).requireOperational()

    @Provides
    @Singleton
    fun provideMutableAuthTokenProvider(secureTokenStore: com.pik.core.security.SecureTokenStore): MutableAuthTokenProvider =
        PersistentAuthTokenProvider(secureTokenStore)

    @Provides
    @Singleton
    fun provideAuthTokenProvider(impl: MutableAuthTokenProvider): AuthTokenProvider = impl

    @Provides
    @Singleton
    fun provideOkHttpClient(
        config: ValidatedNetworkConfig,
        tokenProvider: AuthTokenProvider,
        requestGovernor: ApiRequestGovernor,
    ): OkHttpClient = buildOkHttpClient(
        isDebug = BuildConfig.DEBUG,
        pinConfigs = config.pinConfigs,
        tokenProvider = tokenProvider,
        requestGovernor = requestGovernor,
        logger = { /* No-op in release builds (SEC-09) */ },
    )

    @Provides
    @Singleton
    fun provideRetrofit(
        config: ValidatedNetworkConfig,
        okHttpClient: OkHttpClient,
        json: Json,
    ): Retrofit = Retrofit.Builder()
        .baseUrl(config.baseUrl)
        .client(okHttpClient)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    @Provides
    @Singleton
    fun providePikApiService(retrofit: Retrofit): PikApiService =
        retrofit.create(PikApiService::class.java)

    fun buildOkHttpClient(
        isDebug: Boolean,
        pinConfigs: List<CertificatePinConfig>,
        tokenProvider: AuthTokenProvider = AuthTokenProvider { null },
        requestGovernor: ApiRequestGovernor = ApiRequestGovernor(),
        logger: (String) -> Unit,
    ): OkHttpClient {
        val tlsSpec = ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS)
            .tlsVersions(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2)
            .build()

        val correlationInterceptor = Interceptor { chain ->
            val request = chain.request().newBuilder()
                .header("X-Correlation-Id", UUID.randomUUID().toString())
                .build()
            chain.proceed(request)
        }

        val builder = OkHttpClient.Builder()
            .connectionSpecs(listOf(tlsSpec))
            .connectionPool(ConnectionPool(5, 5, TimeUnit.MINUTES))
            .retryOnConnectionFailure(false)
            .addInterceptor(correlationInterceptor)
            .addInterceptor(AuthInterceptor(tokenProvider))
            .addInterceptor(requestGovernor)
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(20, TimeUnit.SECONDS)

        if (pinConfigs.isNotEmpty()) {
            val pinnerBuilder = CertificatePinner.Builder()
            pinConfigs.forEach { cfg ->
                cfg.sha256Pins.forEach { pin ->
                    pinnerBuilder.add(cfg.host, pin)
                }
            }
            builder.certificatePinner(pinnerBuilder.build())
        }

        if (isDebug) {
            val loggingInterceptor = HttpLoggingInterceptor { message ->
                logger(sanitizeNetworkLog(message))
            }.apply {
                redactHeader("Authorization")
                redactHeader("Cookie")
                level = HttpLoggingInterceptor.Level.HEADERS
            }
            builder.addInterceptor(loggingInterceptor)
        }

        return builder.build()
    }

    fun sanitizeNetworkLog(message: String): String = PiiLogRedactor.redact(message)
}
