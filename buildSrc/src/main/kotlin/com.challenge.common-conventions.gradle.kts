import org.apache.tools.ant.filters.ReplaceTokens

plugins {
    java
}

group = "com.challenge"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}

tasks.withType<JavaCompile> {
    options.compilerArgs.addAll(listOf("-Xlint:deprecation", "-Xlint:unchecked"))
}

tasks.processResources {
    filter<ReplaceTokens>("tokens" to mapOf(
        "version" to project.version,
        "gradle_version" to gradle.gradleVersion
    ))
}