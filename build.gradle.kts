plugins {
    id("java")
    kotlin("jvm")
}

group = "com.dandelion.demoqa"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit)
    testImplementation(libs.selenide)
    testImplementation(libs.slf4j.bom)
    testImplementation(libs.slf4j)
    testRuntimeOnly(libs.junit.platform)
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
    environment(
        mapOf(
            "browser" to "chrome",
            "environment" to "dev",
        )
    )
}
kotlin {
    jvmToolchain(25)
}