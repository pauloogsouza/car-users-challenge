plugins {
    id("com.challenge.spring-web-conventions")
}

dependencies {
    implementation("org.springframework.cloud:spring-cloud-starter-gateway")
    implementation("org.springdoc:springdoc-openapi-starter-webflux-ui:${property("springDocVersion")}")
}