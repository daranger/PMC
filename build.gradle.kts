plugins {
    java
    application
    id("org.openjfx.javafxplugin") version "0.1.0"
}

group = "uz.aut.pmc"
version = "1.0"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}


javafx {
    version = "23"
    modules = listOf("javafx.controls", "javafx.fxml", "javafx.graphics", "javafx.media")
}


application {
    mainClass.set("uz.aut.pmc.controller.MainController")
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}