plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ksp)
    alias(libs.plugins.shadow)
    application
}

group = "org.ellisjones"
version = "1.0-SNAPSHOT"

kotlin {
    jvmToolchain(25)
}

application {
    mainClass = "org.ellisjones.moneycrew.discord.MainKt"
}

dependencies {
    implementation(libs.jda) {
        exclude(module = "opus-java")
        exclude(module = "tink")
    }
    implementation(libs.dagger)
    ksp(libs.dagger.compiler)
    implementation(libs.kotlin.logging)
    runtimeOnly(libs.logback.classic)

    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.junit.jupiter.params)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks.test {
    useJUnitPlatform()
}

tasks.shadowJar {
    archiveBaseName = "moneycrew-discord"
    duplicatesStrategy = DuplicatesStrategy.INCLUDE
    mergeServiceFiles()
}
