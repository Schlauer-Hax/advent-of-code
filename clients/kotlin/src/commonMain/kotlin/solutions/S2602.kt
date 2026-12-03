package solutions

import Solution

class S2602 : Solution {

    val waypoints = "roygbv"
    override val firstPart = { input: String ->
        input.fold(0) { pos, c -> pos + distanceToNext(pos, c) }
    }

    val distanceToNext = { pos: Int, flag: Char ->
        val index = waypoints.indexOf(flag)
        val relativePosition = pos % waypoints.length
        if (index > relativePosition) {
            index - relativePosition
        } else {
            (waypoints.length - relativePosition) + index
        }
    }

    override val secondPart = { input: String ->
        var pos = 0
        var editinput = input.toCharArray().toMutableList()
        repeat(input.length) {
            val mostindex = editinput.associateWith { distanceToNext(pos, it) }.map {it.key to it.value}.sortedByDescending { it.second }
            pos += mostindex[0].second
            editinput.remove(mostindex[0].first)
        }
        pos
    }
}