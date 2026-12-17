plugins {
    id("net.neoforged.moddev") version "2.0.150"
}

neoForge {
    version = "26.4.0.34-beta"
}

configurations.configureEach {
    resolutionStrategy.force("com.google.code.gson:gson:2.15.0")
}

dependencies {
    implementation("dev.faststats.metrics:neoforge:0.33.1+mc26.4")
    jarJar("dev.faststats.metrics:neoforge:0.33.1+mc26.4")
}
