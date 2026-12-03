plugins {
    kotlin("multiplatform") version "2.4.21"
}

repositories { mavenCentral() }

kotlin {
    jvmToolchain(21)
    jvm {
        @OptIn(org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi::class)
        mainRun { mainClass = "MainKt" }
    }
    listOf(macosArm64(), linuxX64(), linuxArm64()).forEach {
        it.binaries.executable { entryPoint = "main"; baseName = "aoc-kotlin" }
    }
    sourceSets {
        commonMain.dependencies { implementation("io.ktor:ktor-client-cio:3.6.1") }
        commonTest.dependencies { implementation(kotlin("test")) }
    }
}

val generateSolutions = tasks.register("generateSolutions") {
    description = "generate solutions"
    val dir = layout.projectDirectory.dir("src/commonMain/kotlin/solutions")
    val out = layout.buildDirectory.dir("generated/solutions")
    inputs.dir(dir)
    outputs.dir(out)
    doLast {
        val names = dir.asFile.list()!!.map { it.removeSuffix(".kt") }.filter { it.matches(Regex("S\\d+")) }.sorted()
        out.get().file("Solutions.kt").asFile.writeText(
            names.joinToString("") { "import solutions.$it\n" } +
                "val solutions: Map<String, Solution> = mapOf(${names.joinToString { "\"$it\" to $it()" }})\n"
        )
    }
}
kotlin.sourceSets.getByName("commonMain").kotlin.srcDir(generateSolutions)