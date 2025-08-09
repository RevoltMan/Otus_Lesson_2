plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}
rootProject.name = "OtusLesson2"

includeBuild("lessons")
includeBuild("projectModule")
