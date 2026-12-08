plugins {
    alias(libs.plugins.dapsom.android.application.compose)
    alias(libs.plugins.dapsom.hilt)
}

android {
    namespace = "com.dapsom.app"

    defaultConfig {
        // Provisório: o applicationId definitivo deve ser escolhido antes da
        // primeira publicação na Google Play, pois não pode mudar depois.
        applicationId = "com.dapsom.app"
        versionCode = 1
        versionName = "0.1.0"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.material3)
}
