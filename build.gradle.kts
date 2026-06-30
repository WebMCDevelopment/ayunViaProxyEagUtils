import org.gradle.language.jvm.tasks.ProcessResources




val PLUGIN_NAME = "ayunViaProxyEagUtils"
val PLUGIN_VERS = "1.1"
val PLUGIN_ATHR = "ayunami2000"
val PLUGIN_CODE = "me.$PLUGIN_ATHR.$PLUGIN_NAME"




plugins {
  id("java")
}

java {
  sourceCompatibility = JavaVersion.VERSION_17
  targetCompatibility = JavaVersion.VERSION_17
}

repositories {
  mavenCentral()
  maven("https://repo.viaversion.com")
}

dependencies {
  compileOnly("net.raphimc:ViaProxy:3.4.13-SNAPSHOT")
}

tasks.named<JavaCompile>("compileJava") {
  options.encoding = "UTF-8"
  options.release.set(17)
}

tasks.named<ProcessResources>("processResources") {
  outputs.upToDateWhen { false }
  
  doFirst {
    filesMatching("viaproxy.yml") {
			expand(mapOf(
        "plugin_name" to PLUGIN_NAME,
        "plugin_vers" to PLUGIN_VERS,
        "plugin_athr" to PLUGIN_ATHR,
        "plugin_code" to PLUGIN_CODE
      ))
		}
  }
}

tasks.named<Jar>("jar") {
  doFirst {
    delete(layout.buildDirectory.dir("libs"))
    mkdir(layout.buildDirectory.dir("libs"))
  }
  
  archiveFileName.set("$PLUGIN_NAME-$PLUGIN_VERS.jar")
}

tasks.register("printVars") {
  doLast {
    println("VERS = " + PLUGIN_VERS)
    println("AFCT = " + tasks.named("jar").get().outputs.files.singleFile.name.removeSuffix(".jar"))
  }
}