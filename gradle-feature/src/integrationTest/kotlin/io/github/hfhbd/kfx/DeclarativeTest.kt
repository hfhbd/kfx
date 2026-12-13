package io.github.hfhbd.kfx

import org.gradle.testkit.runner.*
import java.io.File
import kotlin.test.*

class DeclarativeTest {

    @Test
    fun simpleDeclarativeWorks() {
        val projectDir = File("src/testFixtures/resources/simple")
        build(projectDir, ":build")
    }

    @Test
    fun useBuildModelWorks() {
        val projectDir = File("src/testFixtures/resources/use-buildmodel")
        build(projectDir, ":build")
    }

    private fun build(projectDir: File, vararg tasks: String): BuildResult {
        return GradleRunner.create()
            .withProjectDir(projectDir)
            .forwardOutput()
            .withArguments(
                "clean",
                *tasks,
                "--configuration-cache",
                "--stacktrace",
            )
            .build()
    }
}
