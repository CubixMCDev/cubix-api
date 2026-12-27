plugins {
    `kotlin-dsl`
}

dependencies {
    implementation(libs.gradle.foojay)
    implementation(libs.gradle.errorprone)
    implementation(libs.gradle.spotless)
}
