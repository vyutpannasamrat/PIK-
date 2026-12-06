# Pik Release Hardening (OWASP MASVS-CODE / TM-06 / REM-029)
# Strip verbose and debug logs in release builds
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
    public static int i(...);
}

# Keep Kotlin Serialization & Hilt metadata
-keepattributes *Annotation*, InnerClasses
-keepclassmembers class kotlinx.serialization.json.** { *; }
-keep,includedescriptorclasses class com.pik.**$$serializer { *; }

# Keep SQLCipher JNI & native bindings
-keep class net.zetetic.database.** { *; }
-keep class org.sqlite.database.** { *; }

# Keep Google Tink & AndroidX Biometric
-keep class com.google.crypto.tink.** { *; }
-keep class androidx.biometric.** { *; }

# Keep Coil 3 image pipeline
-keep class coil3.** { *; }
