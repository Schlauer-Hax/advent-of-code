package solutions

import Solution

class S2601 : Solution {
    override val firstPart = { input: String -> top3(input, compareByDescending { it.value }) }
    override val secondPart = { input: String -> top3(input, compareBy { it.value }) }

    private fun top3(input: String, comparator: Comparator<Map.Entry<Int, Int>>) =
        input.lines().map(String::toInt).groupingBy { it }.eachCount()
            .entries.sortedWith(comparator).take(3).map { it.key }.reduce(Int::times)
}
