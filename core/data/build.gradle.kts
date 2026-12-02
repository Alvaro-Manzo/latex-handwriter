plugins {
    alias(latexlibs.plugins.app.android.library)
    alias(latexlibs.plugins.hilt)
    alias(latexlibs.plugins.ksp)
    alias(latexlibs.plugins.app.detekt)
}

android {
    namespace = "com.latexhandwriter.core.data"
}

dependencies {
    implementation(latexlibs.androidx.core)
    implementation(latexlibs.hilt.android)
    implementation(latexlibs.kotlinx.coroutines.android)
    implementation(latexlibs.kotlinx.coroutines.play.services)
    implementation(latexlibs.google.mlkit.text.recognition)
    implementation(latexlibs.hilt.compiler)
    ksp(latexlibs.hilt.compiler)

    implementation(project(":core:domain"))
}
