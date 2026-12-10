# --- Moshi ---
-dontwarn moshi.**
-keep class **.*JsonAdapter { *; }
-keep class com.squareup.moshi.** { *; }
-keep class kotlin.reflect.** { *; }

# --- Retrofit ---
-dontwarn retrofit2.**
-dontwarn okhttp3.**
-dontwarn okio.**
-keepattributes Signature
-keepattributes *Annotation*

# --- Wildberries DTO: Moshi обращается к полям рефлексией ---
-keep class ru.marketplace.aggregator.data.remote.dto.** { *; }
