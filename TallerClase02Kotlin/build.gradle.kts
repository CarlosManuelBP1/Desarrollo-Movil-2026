plugins { kotlin("jvm") version "2.2.10"; application }
repositories { mavenCentral() }
kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11) } }
java { sourceCompatibility = JavaVersion.VERSION_11; targetCompatibility = JavaVersion.VERSION_11 }
application { mainClass.set("clase02.MainKt") }
dependencies { testImplementation("junit:junit:4.13.2") }
tasks.named<JavaExec>("run") { standardInput = System.`in` }
