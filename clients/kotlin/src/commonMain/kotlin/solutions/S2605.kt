package solutions

import Solution

class S2605 : Solution {
    override val firstPart = { input: String ->
        val commands = input.split(" ").map { it.replace("[", "").replace("]", "") }
        val firsts = commands.filter { it.toIntOrNull() != null || it.startsWith("0->") }
        val numbers = mutableSetOf<Int>()
        for (first in firsts) {
            for (second in commands) {
                for (third in commands) {
                    numbers.add(runCommand(listOf(first, second, third)))
                }
            }
        }
        numbers.sum()
    }

    private fun runCommand(cmds: List<String>): Int {
        var value = 0
        for (cmd in cmds) {
            val old = value
            if (cmd.toIntOrNull() != null) {
                value = (value.toString() + cmd).toInt()
            } else if (cmd.startsWith("/")) {
                value /= cmd.substring(1).toInt()
            } else if (cmd.startsWith("*")) {
                value *= cmd.substring(1).toInt()
            } else if (cmd.contains("->")) {
                val (src, tar) = cmd.split("->")
                value = value.toString().replace(src, tar).toInt()
            } else if (cmd == "oct") {
                value = value.toString(8).toInt()
            } else if (cmd == "bksp") {
                value = value.toString().substring(0, value.toString().length - 1).toIntOrNull() ?: 0
            }
            if (value > 9999) {
                value = old
            }
        }
        return value
    }

    override val secondPart = { input: String ->
        val commands = input.split(" ").map { it.replace("[", "").replace("]", "") }
        var evals = setOf("0")
        val seen = mutableSetOf<String>()
        while (evals.isNotEmpty()) {
            evals = evals.flatMap { e -> commands.map { runCommand(listOf(e, it)).toString() } }.filter { !seen.contains(it) }.toSet()
            seen.addAll(evals)
        }
        seen.sumOf { it.toInt() }
    }
}