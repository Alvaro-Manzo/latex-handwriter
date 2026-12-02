plugins {
    alias(latexlibs.plugins.app.jvm.library)
    alias(latexlibs.plugins.app.detekt)
}

dependencies {
    implementation(latexlibs.kotlinx.coroutines.core)
    implementation(latexlibs.java.inject)
}
