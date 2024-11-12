plugins {
    id("com.challenge.common-conventions")
    id("io.freefair.lombok")
}

dependencies {
    implementation("org.mapstruct:mapstruct:${property("mapstructVersion")}")
    annotationProcessor("org.mapstruct:mapstruct-processor:${property("mapstructVersion")}")
}