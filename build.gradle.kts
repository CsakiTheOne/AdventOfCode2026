plugins {
    kotlin("jvm") version "2.4.21"
}

group = "com.csakitheone"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}

tasks.register<JavaExec>("run") {
    mainClass = "com.csakitheone.MainKt"
    classpath = sourceSets["main"].runtimeClasspath
}