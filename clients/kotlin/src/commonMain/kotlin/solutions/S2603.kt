package solutions

import Solution

class S2603 : Solution {
    override val firstPart = { input: String ->
        val lines = input.split("\n")
        var count = 0
        for (size in 1 until lines.size) {
            for (x in 0 until lines.size - size) {
                for (y in 0 until lines.size - size) {
                    if (listOf(lines[y][x], lines[y + size][x], lines[y][x + size], lines[y + size][x + size]).all { it == '#' }) {
                        count++
                    }
                }
            }
        }
        count
    }
    override val secondPart = { input: String ->
        val lines = input.split("\n")
        var count = 0
        for (size in 1 until lines.size) {
            for (rotation in 0 until size) {
                for (x in 0 until lines.size - size) {
                    for (y in rotation until lines.size - size + rotation) {
                        if (listOf(
                                lines[y][x],                                  // links oben
                                lines[y + size - rotation][x + rotation],     // links unten
                                lines[y - rotation][x + size - rotation],     // rechts oben
                                lines[y + size - 2 * rotation][x + size],     // rechts unten
                            ).all { it == '#' }) count++
                    }
                }
            }
        }
        count
    }
}