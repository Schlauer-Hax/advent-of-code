package solutions

import Solution

class S2601 : Solution {
    override val firstPart = { input: String ->
        input.split("\n")
            .map(String::toInt).groupBy { it }.map {it.key to it.value.size}
            .sortedByDescending { it.second }.take(3).map{it.first}.reduce(Int::times)
    }

    override val secondPart = { input: String ->
        input.split("\n")
            .map(String::toInt).groupBy { it }.map {it.key to it.value.size}
            .sortedBy { it.second }.take(3).map{it.first}.reduce(Int::times)
    }
}
