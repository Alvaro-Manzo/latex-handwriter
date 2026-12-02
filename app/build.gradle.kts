plugins {
    alias(latexlibs.plugins.app.android.application)
    alias(latexlibs.plugins.app.android.application.compose)
    alias(latexlibs.plugins.hilt)
    alias(latexlibs.plugins.ksp)
    alias(latexlibs.plugins.app.detekt)
}

android {
    namespace = "com.latexhandwriter"

    defaultConfig {
        applicationId = "com.latexhandwriter"
        versionCode = 1
        versionName = "0.1.0"
    }
}

dependencies {
    implementation(latexlibs.androidx.core)
    implementation(latexlibs.androidx.activity.compose)
    implementation(latexlibs.androidx.compose.ui)
    implementation(latexlibs.androidx.compose.material3)
    implementation(latexlibs.androidx.compose.foundation)
    implementation(latexlibs.androidx.lifecycle.runtime.compose)
    implementation(latexlibs.androidx.lifecycle.runtime.ktx)
    implementation(latexlibs.androidx.lifecycle.viewmodel.compose)
    implementation(latexlibs.androidx.lifecycle.viewmodel.ktx)
    implementation(latexlibs.androidx.hilt.lifecycle.viewmodel.compose)
    implementation(latexlibs.hilt.android)
    implementation(latexlibs.kotlinx.coroutines.android)
    implementation(latexlibs.coil.compose)
    ksp(latexlibs.hilt.compiler)

    implementation(project(":core:domain"))
    implementation(project(":core:data"))

    debugImplementation(latexlibs.androidx.compose.ui.tooling)
}
