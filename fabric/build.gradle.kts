plugins {
    id("net.fabricmc.fabric-loom") version "1.20+"
}

java.toolchain.languageVersion = JavaLanguageVersion.of(25)

tasks.compileJava {
    options.release.set(25)
}

dependencies {
    compileOnly("net.fabricmc:fabric-loader:0.20.1")
    implementation("dev.faststats.metrics:fabric:0.33.1+mc26.4")
    include("dev.faststats.metrics:fabric:0.33.1+mc26.4")
    minecraft("com.mojang:minecraft:26.4")
}
