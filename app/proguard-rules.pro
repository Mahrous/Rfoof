# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# Preserve generic signatures and runtime annotations
# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# Preserve generic signatures and runtime annotations
-keepattributes Signature
-keepattributes *Annotation*
-keepattributes InnerClasses
-keepattributes EnclosingMethod

# Preserve line numbers for crash reports
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile



# Keep annotations and generic signatures
-keepattributes Signature,*Annotation*,InnerClasses,EnclosingMethod

# Gson
-keepclassmembers,allowobfuscation class * {
    @com.google.gson.annotations.SerializedName <fields>;
}

# Moshi - Keep generated JsonAdapters
-keep class **JsonAdapter {
    *;
}

# Moshi - Keep classes annotated with JsonClass
-keep @com.squareup.moshi.JsonClass class * {
    *;
}
-keep public class app.rofoof.core.generic.dto.** { *; }

-keep public class app.rofoof.features.auth.data.response.** { *; }
-keep public class app.rofoof.features.auth.data.request.** { *; }

-keep public class app.rofoof.features.categories.data.response.** { *; }
-keep public class app.rofoof.features.categories.data.request.** { *; }


-keep public class app.rofoof.features.home.data.response.** { *; }
-keep public class app.rofoof.features.home.data.request.** { *; }

-keep public class app.rofoof.features.notification.data.response.** { *; }
-keep public class app.rofoof.features.notification.data.request.** { *; }

-keep public class app.rofoof.features.profile.data.response.** { *; }
-keep public class app.rofoof.features.profile.data.request.** { *; }

-keep public class app.rofoof.features.search.data.response.** { *; }
-keep public class app.rofoof.features.search.data.request.** { *; }

-keep public class app.rofoof.features.stores.data.response.** { *; }
-keep public class app.rofoof.features.stores.data.request.** { *; }



-dontwarn okhttp3.internal.platform.**
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**
