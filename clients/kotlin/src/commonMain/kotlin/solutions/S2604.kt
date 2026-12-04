package solutions

import Solution

class S2604 : Solution {

    override val firstPart = { input: String -> input.lines().sumOf { line -> smallest(line) } }

    override val secondPart = secondPart@{ input: String -> smallest(input.lines().joinToString("")) }

    private val smallest = { line: String ->
        (1..line.length).first { j ->
            (0 until j).all { r ->
                line.slice(r until line.length step j)
                    .filter { it != '?' }
                    .toSet().size <= 1
            }
        }
    }
}