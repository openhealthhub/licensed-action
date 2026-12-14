import org.cyclonedx.gradle.CyclonedxDirectTask
import org.cyclonedx.gradle.CyclonedxPlugin

initscript {
    repositories {
        gradlePluginPortal()
    }
    dependencies {
        classpath("org.cyclonedx.bom:org.cyclonedx.bom.gradle.plugin:3.6.1")
        // TODO OP-21714 remove once the CycloneDX plugin brings jackson-databind >= 2.23.1 and guava >= 33.7.2
        // TODO OP-22840 jackson 2.23.1 (was 2.22.4) also fixes GHSA-qfgh-52x5-cx93, GHSA-wvjw-39xc-4jxc,
        // GHSA-268j-6pjg-73vh and GHSA-x6mh-m44j-q5vw
        classpath(platform("com.fasterxml.jackson:jackson-bom:2.23.1"))
        constraints {
            classpath("com.google.guava:guava:33.8.0-jre")
        }
    }
}

rootProject {
    apply<CyclonedxPlugin>()
    allprojects {
        tasks.withType<CyclonedxDirectTask>().configureEach {
            includeConfigs = listOf("runtimeClasspath")
        }
    }
}
