package com.pik.data.di

import com.pik.data.auth.DefaultAuthRepository
import com.pik.data.chat.DefaultChatRepository
import com.pik.data.chat.DefaultE2eeCipher
import com.pik.data.chat.DefaultMediaUploadRepository
import com.pik.data.chat.DefaultSafetyRepository
import com.pik.data.discovery.DefaultDiscoveryRepository
import com.pik.data.discovery.DefaultMatchingRepository
import com.pik.data.eligibility.DefaultEligibilityRepository
import com.pik.data.financial.DefaultDuoExpenseRepository
import com.pik.data.financial.DefaultExperienceRepository
import com.pik.data.growth.DefaultGrowthRepository
import com.pik.data.notifications.DefaultFcmTokenRepository
import com.pik.data.profile.DefaultProfileRepository
import com.pik.core.notifications.FcmTokenRepository
import com.pik.data.settings.DefaultSettingsAndAnalyticsRepository
import com.pik.data.social.DefaultSocialRepository
import com.pik.data.support.DefaultSupportRepository
import com.pik.data.system.DefaultSystemHealthRepository
import com.pik.data.system.SystemHealthRepository
import com.pik.domain.auth.AuthRepository
import com.pik.domain.chat.ChatRepository
import com.pik.domain.chat.E2eeCipher
import com.pik.domain.chat.MediaUploadRepository
import com.pik.domain.discovery.DiscoveryRepository
import com.pik.domain.discovery.MatchingRepository
import com.pik.domain.eligibility.EligibilityRepository
import com.pik.domain.financial.DuoExpenseRepository
import com.pik.domain.financial.ExperienceRepository
import com.pik.domain.growth.GrowthRepository
import com.pik.domain.profile.ProfileRepository
import com.pik.domain.safety.SafetyRepository
import com.pik.domain.settings.SettingsAndAnalyticsRepository
import com.pik.domain.social.SocialRepository
import com.pik.domain.support.SupportRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: DefaultAuthRepository): AuthRepository

    @Binds
    @Singleton
    abstract fun bindProfileRepository(impl: DefaultProfileRepository): ProfileRepository

    @Binds
    @Singleton
    abstract fun bindDiscoveryRepository(impl: DefaultDiscoveryRepository): DiscoveryRepository

    @Binds
    @Singleton
    abstract fun bindMatchingRepository(impl: DefaultMatchingRepository): MatchingRepository

    @Binds
    @Singleton
    abstract fun bindChatRepository(impl: DefaultChatRepository): ChatRepository

    @Binds
    @Singleton
    abstract fun bindSafetyRepository(impl: DefaultSafetyRepository): SafetyRepository

    @Binds
    @Singleton
    abstract fun bindSocialRepository(impl: DefaultSocialRepository): SocialRepository

    @Binds
    @Singleton
    abstract fun bindDuoExpenseRepository(impl: DefaultDuoExpenseRepository): DuoExpenseRepository

    @Binds
    @Singleton
    abstract fun bindExperienceRepository(impl: DefaultExperienceRepository): ExperienceRepository

    @Binds
    @Singleton
    abstract fun bindSettingsAndAnalyticsRepository(
        impl: DefaultSettingsAndAnalyticsRepository,
    ): SettingsAndAnalyticsRepository

    @Binds
    @Singleton
    abstract fun bindEligibilityRepository(impl: DefaultEligibilityRepository): EligibilityRepository

    @Binds
    @Singleton
    abstract fun bindFcmTokenRepository(impl: DefaultFcmTokenRepository): FcmTokenRepository

    @Binds
    @Singleton
    abstract fun bindSupportRepository(impl: DefaultSupportRepository): SupportRepository

    @Binds
    @Singleton
    abstract fun bindGrowthRepository(impl: DefaultGrowthRepository): GrowthRepository

    @Binds
    @Singleton
    abstract fun bindSystemHealthRepository(impl: DefaultSystemHealthRepository): SystemHealthRepository

    @Binds
    @Singleton
    abstract fun bindE2eeCipher(impl: DefaultE2eeCipher): E2eeCipher

    @Binds
    @Singleton
    abstract fun bindMediaUploadRepository(impl: DefaultMediaUploadRepository): MediaUploadRepository
}
