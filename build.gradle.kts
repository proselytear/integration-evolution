plugins {
  id("org.springframework.boot") version "4.0.2"
  id("io.spring.dependency-management") version "1.1.7"
  java
}

group = "com.example"
version = "1.0.0"

java {
  toolchain { languageVersion.set(JavaLanguageVersion.of(21)) }
}

repositories { mavenCentral() }

dependencies {
  implementation("org.springframework.boot:spring-boot-starter-web")
  implementation("org.springframework.boot:spring-boot-starter-actuator")
  implementation("org.springframework.boot:spring-boot-starter-validation")

  // v1: legacy/manual clients
  implementation("com.squareup.okhttp3:okhttp:4.12.0")
  implementation("com.fasterxml.jackson.core:jackson-databind")

  testImplementation("org.springframework.boot:spring-boot-starter-test")
}

tasks.withType<Test>().configureEach {
  useJUnitPlatform()
}
