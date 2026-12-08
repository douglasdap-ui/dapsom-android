package com.dapsom.buildlogic

import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

/** BOM do Compose e ferramentas de preview (estas só no build de debug). */
internal fun Project.configureComposeDependencies() {
    dependencies {
        val bom = platform(libs.findLibrary("androidx-compose-bom").get())
        add("implementation", bom)
        add("implementation", libs.findLibrary("androidx-compose-ui-tooling-preview").get())
        add("debugImplementation", libs.findLibrary("androidx-compose-ui-tooling").get())
    }
}
