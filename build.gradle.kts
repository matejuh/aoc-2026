plugins {
    kotlin("jvm") version "2.4.21"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(25)
}

application {
    // Run one day: ./gradlew run -Pday=01
    val day = providers.gradleProperty("day").getOrElse("01")
    mainClass = "Day${day}Kt"
}

tasks.test {
    useJUnitPlatform()
}
