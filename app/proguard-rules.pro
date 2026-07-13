# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# Keep line numbers for debugging crash logs in production
-keepattributes SourceFile,LineNumberTable,Signature,InnerClasses,EnclosingMethod,Deprecated,AnnotationDefault,*Annotation*

# OkHttp/Retrofit configurations
-keepattributes Signature, ElementPrecision
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn javax.annotation.**
-dontwarn org.conscrypt.**
-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }

# Kotlinx Serialization rules
-keepattributes *Annotation*,ProtoNumber,ProtoPacked
-keepclassmembers class * {
    @kotlinx.serialization.SerialName <fields>;
}
-keep,unused class kotlinx.serialization.json.Json { *; }

# Keep our Room Entities and App Database safe from obfuscation
-keep class com.example.data.** { *; }
-keep class com.example.ui.** { *; }
-keepclassmembers class * extends androidx.room.RoomDatabase {
    <init>(...);
}

# Keep Jetpack Compose classes
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**

