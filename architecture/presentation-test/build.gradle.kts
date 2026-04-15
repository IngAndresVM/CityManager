plugins {
    id("project-java-library")
    alias(libs.plugins.kotlin.jvm)
}

dependencies {
    implementation(projects.architecture.presentation)
    implementation(projects.architecture.domain)

    implementation(libs.kotlinx.coroutines.core)

    implementation(libs.test.junit)
    implementation(libs.test.kotlinx.coroutines)
    implementation(libs.test.mockito.core)
    implementation(libs.test.mockito.kotlin)
    implementation(projects.coroutine)
}
