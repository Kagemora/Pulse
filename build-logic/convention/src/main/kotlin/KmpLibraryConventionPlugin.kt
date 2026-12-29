import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType
import org.gradle.kotlin.dsl.withType

class KmpLibraryConventionPlugin : Plugin<Project> {

    override fun apply(target: Project) = with(target) {
        pluginManager.apply("org.jetbrains.kotlin.multiplatform")
        pluginManager.apply("com.android.kotlin.multiplatform.library")

        val libs = extensions
            .getByType<VersionCatalogsExtension>()
            .named("libs")

        extensions.configure<KotlinMultiplatformExtension> {
            jvm()
            iosArm64()
            iosSimulatorArm64()

            targets.withType<KotlinMultiplatformAndroidLibraryTarget>()
                .configureEach {
                    compileSdk {
                        version = release(
                            libs.findVersion("android-compileSdk")
                                .get().requiredVersion.toInt()
                        ) {
                            minorApiLevel = libs.findVersion("android-compileSdkMinor")
                                .get().requiredVersion.toInt()
                        }
                    }

                    minSdk = libs.findVersion("android-minSdk")
                        .get().requiredVersion.toInt()
                }
        }
    }
}