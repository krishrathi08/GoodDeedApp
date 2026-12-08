plugins {
    id("com.android.application") version "9.5.3" apply false
    id("com.android.library") version "8.6.0" apply false
    id("org.jetbrains.kotlin.android") version "2.0.0" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.0" apply false // ✅ must match Kotlin version
    id("com.google.gms.google-services") version "4.4.2" apply false
}
