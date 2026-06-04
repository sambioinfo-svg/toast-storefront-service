plugins {
    kotlin("jvm") version "1.9.23"
    kotlin("kapt") version "1.9.23"
    id("com.github.johnrengelman.shadow") version "8.1.1"
    application
}

group = "com.toast.storefront"
version = "1.0.0"

application {
    mainClass.set("com.toast.storefront.StorefrontApplicationKt")
}

repositories {
    mavenCentral()
}

val dropwizardVersion = "4.0.7"
val guiceVersion = "7.0.0"
val jdbiVersion = "3.45.1"

dependencies {
    implementation(kotlin("stdlib"))

    // Dropwizard
    implementation("io.dropwizard:dropwizard-core:$dropwizardVersion")
    implementation("io.dropwizard:dropwizard-jdbi3:$dropwizardVersion")
    implementation("io.dropwizard:dropwizard-migrations:$dropwizardVersion")
    implementation("io.dropwizard:dropwizard-auth:$dropwizardVersion")

    // Guice
    implementation("com.google.inject:guice:$guiceVersion")
    implementation("dev.misfitlabs.kotlinguice4:kotlin-guice:1.6.0")

    // JDBI
    implementation("org.jdbi:jdbi3-core:$jdbiVersion")
    implementation("org.jdbi:jdbi3-kotlin:$jdbiVersion")
    implementation("org.jdbi:jdbi3-kotlin-sqlobject:$jdbiVersion")
    implementation("org.jdbi:jdbi3-postgres:$jdbiVersion")

    // PostgreSQL
    implementation("org.postgresql:postgresql:42.7.3")

    // Jackson Kotlin
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.17.1")

    // Logging
    implementation("ch.qos.logback:logback-classic:1.5.6")

    // Test
    testImplementation("io.dropwizard:dropwizard-testing:$dropwizardVersion")
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
    testImplementation("org.mockito.kotlin:mockito-kotlin:5.3.1")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

tasks.shadowJar {
    mergeServiceFiles()
    manifest {
        attributes["Main-Class"] = "com.toast.storefront.StorefrontApplicationKt"
    }
}
