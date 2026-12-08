import com.android.build.api.dsl.LibraryExtension
import com.dapsom.buildlogic.configureComposeDependencies
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

/** Liga o Jetpack Compose em módulos de biblioteca (designsystem, ui, features). */
class AndroidLibraryComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("dapsom.android.library")
            pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
            extensions.configure<LibraryExtension> {
                buildFeatures { compose = true }
            }
            configureComposeDependencies()
        }
    }
}
