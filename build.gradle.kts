plugins { kotlin("jvm") version "2.0.21"; application }
repositories { mavenCentral() }
application { mainClass.set("DunningServiceKt") }
tasks.test { useJUnitPlatform() }
dependencies { testImplementation(kotlin("test")) }
