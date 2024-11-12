plugins {
    id("com.challenge.spring-web-conventions")
    id("com.challenge.spring-jpa-conventions")
    id("com.challenge.utility-conventions")
}

dependencies {
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:${property("springDocVersion")}")
}