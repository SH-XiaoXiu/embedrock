plugins {
    java
}

group = "cn.xiuxius.embedded"
version = "1.0.0"

subprojects {
    apply(plugin = "java")
    group = rootProject.group
    version = rootProject.version
    repositories {
        mavenCentral()
    }
    dependencies {
        // lombok
        annotationProcessor("org.projectlombok:lombok:1.18.32")
        compileOnly("org.projectlombok:lombok:1.18.26")
        // 公共依赖
        implementation("commons-io:commons-io:2.19.0")
        implementation(files("${rootProject.projectDir}/libs/project-xml.jar"))
        // JUnit
        testImplementation(platform("org.junit:junit-bom:5.10.0"))
        testImplementation("org.junit.jupiter:junit-jupiter")
        implementation("org.jetbrains:annotations:24.0.1")
    }
    tasks.withType<Test> {
        useJUnitPlatform()
    }
}
