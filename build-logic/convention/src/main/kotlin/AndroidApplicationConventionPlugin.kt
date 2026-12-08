import com.android.build.api.dsl.ApplicationExtension
import com.dapsom.buildlogic.ProjectConfig
import com.dapsom.buildlogic.configureDapsomLint
import com.dapsom.buildlogic.configureKotlinJvmTarget
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

/** Configuração base do módulo app. O Kotlin vem embutido no AGP 9. */
class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("com.android.application")

            extensions.configure<ApplicationExtension> {
                compileSdk {
                    version =
                        release(ProjectConfig.COMPILE_SDK) {
                            minorApiLevel = ProjectConfig.COMPILE_SDK_MINOR
                        }
                }
                defaultConfig {
                    minSdk = ProjectConfig.MIN_SDK
                    targetSdk = ProjectConfig.TARGET_SDK
                }
                compileOptions {
                    sourceCompatibility = ProjectConfig.JAVA_VERSION
                    targetCompatibility = ProjectConfig.JAVA_VERSION
                }
                buildTypes {
                    getByName("release") {
                        isMinifyEnabled = true
                        isShrinkResources = true
                        proguardFiles(
                            getDefaultProguardFile("proguard-android-optimize.txt"),
                            "proguard-rules.pro",
                        )
                    }
                }
                buildFeatures {
                    buildConfig = true
                }
                lint {
                    configureDapsomLint()
                }
            }
            configureKotlinJvmTarget()
        }
    }
}
