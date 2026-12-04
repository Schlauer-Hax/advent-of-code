package solutions

import Solution
import kotlin.math.pow

class S2604 : Solution {

    private val colors = "roygbv"
    override val firstPart = { input: String ->
        input.lines().sumOf { line ->
            val unknowns = line.count { it == '?' }
            val res = (0 until colors.length.toDouble().pow(unknowns).toInt()).minOf { i ->
                var changed = 0
                val possiblecopy = line.map { ch ->
                    if (ch == '?') {
                        changed += 1
                        colors[(i / colors.length.toDouble().pow(changed - 1).toInt()) % colors.length]
                    } else {
                        ch
                    }
                }.joinToString("")
                for (j in 1 until possiblecopy.length) {
                    val testBuilder = StringBuilder()
                    while (testBuilder.length < line.length) {
                        testBuilder.append(possiblecopy.substring(0, j))
                    }
                    if (testBuilder.toString().substring(0, line.length) == possiblecopy) {
                        return@minOf j
                    }
                }
                line.length
            }
            res
        }
    }

    override val secondPart = secondPart@{ input: String -> smallest(input.lines().joinToString("")) }

    private val smallest = smallest@{ line: String ->
        for (j in 1 until line.length) {
            val testBuilder = StringBuilder()
            while (testBuilder.length < line.length) {
                testBuilder.append(line.substring(0, j))
            }
            val test = testBuilder.toString()
            if (line.indices.all { test[it] == '?' || test[it] == line[it] || line[it] == '?' }) {
                return@smallest j
            }
        }
        line.length
    }
}