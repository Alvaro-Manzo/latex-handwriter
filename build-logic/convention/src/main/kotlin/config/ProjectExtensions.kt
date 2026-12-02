/*
 * Project extension utilities
 * Provides: Version catalog accessor
 */

import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

/**
 * Access the convention version catalog from any Project
 */
val Project.convention: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("latexlibs")
