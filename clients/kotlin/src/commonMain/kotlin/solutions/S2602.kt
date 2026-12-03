package solutions

import Solution

class S2602 : Solution {
    private val waypoints = "roygbv"

    override val firstPart = { input: String ->
        input.fold(0) { pos, c -> pos + distanceToNext(pos, c) }
    }

    override val secondPart = { input: String ->
        var pos = 0
        val remaining = input.toMutableList()
        repeat(input.length) {
            val next = remaining.maxBy { distanceToNext(pos, it) }
            pos += distanceToNext(pos, next)
            remaining.remove(next)
        }
        pos
    }

    private fun distanceToNext(pos: Int, flag: Char): Int {
        val index = waypoints.indexOf(flag)
        val relativePosition = pos % waypoints.length
        return if (index > relativePosition) index - relativePosition else waypoints.length - relativePosition + index
    }
}
