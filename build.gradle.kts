plugins {
    kotlin("jvm") version "2.4.20"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("io.mockk:mockk:1.14.12")
}

kotlin {
    jvmToolchain(17)
}

tasks.test {
    useJUnitPlatform()
}