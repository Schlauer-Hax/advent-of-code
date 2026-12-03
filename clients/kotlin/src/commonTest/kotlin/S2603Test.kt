import solutions.S2603
import kotlin.test.Test
import kotlin.test.assertEquals

class S2603Test {

    private fun assertSquares(expected: Int, part: (String) -> Any?, grids: List<String>) {
        for (grid in grids.map { it.trimIndent() }) assertEquals(expected, part(grid), grid)
    }

    @Test
    fun oneSquare() = assertSquares(
        1, S2603().firstPart, listOf(
            """
            #...#
            .....
            .....
            .....
            #...#
            """,
            """
            .#..#
            .....
            .....
            .#..#
            .....
            """,
            """
            .....
            .....
            .##..
            .##..
            .....
            """,
            """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """
        )
    )

    @Test
    fun twoSquares() = assertSquares(
        2, S2603().firstPart, listOf(
            """
            #..#
            .##.
            .##.
            #..#
            """,
            """
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """,
            """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """,
            """
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """
        )
    )

    @Test
    fun fiveSquares() = assertSquares(
        5, S2603().firstPart, listOf(
            """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """
        )
    )

    @Test
    fun thirtySquares() = assertSquares(
        30, S2603().firstPart, listOf(
            """
            #####
            #####
            #####
            #####
            #####
            """
        )
    )

    @Test
    fun oneRotatedSquare() = assertSquares(
        1, S2603().secondPart, listOf(
            """
            #...#
            .....
            .....
            .....
            #...#
            """,
            """
            .#...
            ....#
            .....
            #....
            ...#.
            """,
            """
            ..#..
            .....
            #...#
            .....
            ..#..
            """,
            """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
            """
        )
    )

    @Test
    fun sixRotatedSquares() = assertSquares(
        6, S2603().secondPart, listOf(
            """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
            """,
            """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
            """
        )
    )

    @Test
    fun fiveRotatedSquares() = assertSquares(
        5, S2603().secondPart, listOf(
            """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """
        )
    )

    @Test
    fun oneNinetySixRotatedSquares() = assertSquares(
        196, S2603().secondPart, listOf(
            """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
            """
        )
    )
}
