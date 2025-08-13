plugins {
	java
	id("org.springframework.boot") version "3.4.7"
	id("io.spring.dependency-management") version "1.1.7"
}

group = "cn.xiuxius.embedded"
version = "0.0.1"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

configurations {
	compileOnly {
		extendsFrom(configurations.annotationProcessor.get())
	}
}

repositories {
	mavenCentral()
}

dependencies {
	implementation(project(":core"))
	implementation("org.springframework.boot:spring-boot-starter")
	implementation("org.springframework.boot:spring-boot-starter-validation")
	implementation("info.picocli:picocli-spring-boot-starter:4.7.5")
	compileOnly("org.projectlombok:lombok")
	annotationProcessor("org.projectlombok:lombok")
	implementation("org.apache.commons:commons-text:1.14.0")
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	implementation("info.picocli:picocli-spring-boot-starter:4.7.7")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	implementation("com.fasterxml.jackson.core:jackson-annotations")
	implementation("com.fasterxml.jackson.core:jackson-databind:2.15.2")
	implementation("com.fasterxml.jackson.dataformat:jackson-dataformat-yaml:2.15.2")
    implementation("org.springframework.boot:spring-boot-starter-aop")
//	implementation("ch.qos.logback:logback-classic:1.5.18")
//	implementation("org.apache.logging.log4j:log4j-to-slf4j:2.24.3")
}

tasks.withType<Test> {
	useJUnitPlatform()
}
