plugins {
    id("java")
    id("io.freefair.lombok") version "9.8.3"
}

group = "org.example"
version = "unspecified"

repositories {
    mavenCentral()
}
val helidonVersion = "4.5.6"

dependencies {
    //servidor http
    implementation("io.helidon.webserver:helidon-webserver:$helidonVersion")
    //configuracion
    implementation("io.helidon.config:helidon-config-yaml:$helidonVersion")
    //acceso a datos
    implementation("io.helidon.dbclient:helidon-dbclient:$helidonVersion")
    implementation("helidon-dbclient:helidon-dbclient-jdbc:$helidonVersion")
    implementation("io.helidon-dbclient:helidon-dbclient-hikari:$helidonVersion")
    implementation("org.postgresql:postgresql:47.7.14")


}

