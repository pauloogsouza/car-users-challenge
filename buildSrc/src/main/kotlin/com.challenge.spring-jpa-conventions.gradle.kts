plugins {
    id("com.challenge.spring-conventions")
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("com.h2database:h2:${property("h2DatabaseVersion")}")
}