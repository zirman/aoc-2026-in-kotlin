import kotlin.time.measureTimedValue

fun main() {
    fun part1(input: List<String>): Long {
        val width = input.first().length
        val height = input.size
        var squares = 0L
        for (row in 0..<height - 1) {
            for (col in 0..<width - 1) {
                if (input[row][col] == '#') {
                    for (size in 1..<minOf(width - col, height - row)) {
                        if (input[row][col + size] == '#' &&
                            input[row + size][col] == '#' &&
                            input[row + size][col + size] == '#'
                        ) {
                            squares++
                        }
                    }
                }
            }
        }
        return squares
    }

    fun part2(input: List<String>): Long {
        val width = input.first().length
        val height = input.size
        var squares = 0L
        for (row in 0..<height - 1) {
            for (col in 0..<width - 1) {
                if (input[row][col] == '#') {
                    for (size in 1..<minOf(width - col, height - row)) {
                        if (input[row][col + size] == '#' &&
                            input[row + size][col] == '#' &&
                            input[row + size][col + size] == '#'
                        ) {
                            squares++
                        }
                    }
                }
            }
        }
        for (row in 0..<height - 1) {
            for (col in 0..<width - 1) {
                if (input[row][col] == '#') {
                    for (row2 in row + 1..<height) {
                        for (col2 in col + 1..<width) {
                            if (input[row2][col2] == '#' &&
                                row + (col2 - col) in 0..<height &&
                                col - (row2 - row) in 0..<width &&
                                input[row + (col2 - col)][col - (row2 - row)] == '#' &&
                                (row + (col2 - col)) + (row2 - row) in 0..<height &&
                                (col - (row2 - row)) + (col2 - col) in 0..<width &&
                                input[(row + (col2 - col)) + (row2 - row)][(col - (row2 - row)) + (col2 - col)] == '#'
                            ) {
                                squares++
                            }
                        }
                    }
                }
            }
        }
        return squares
    }

    check(
        part1(
            """
            #...#
            .....
            .....
            .....
            #...#
            """
                .trimIndent()
                .split('\n')
        ) == 1L
    )
    check(
        part1(
            """
            .#..#
            .....
            .....
            .#..#
            .....
            """
                .trimIndent()
                .split('\n')
        ) == 1L
    )
    check(
        part1(
            """
            .....
            .....
            .##..
            .##..
            .....
            """
                .trimIndent()
                .split('\n')
        ) == 1L
    )
    check(
        part1(
            """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """
                .trimIndent()
                .split('\n')
        ) == 1L
    )
    check(
        part1(
            """
            #..#
            .##.
            .##.
            #..#
            """
                .trimIndent()
                .split('\n')
        ) == 2L
    )
    check(
        part1(
            """
            #...#
            .....
            ..#.#
            .....
            #.#.#
            """
                .trimIndent()
                .split('\n')
        ) == 2L
    )
    check(
        part1(
            """
            #...#..
            .......
            ..#...#
            .......
            #...#..
            .......
            ..#...#
            """
                .trimIndent()
                .split('\n')
        ) == 2L
    )
    check(
        part1(
            """
            .##..
            .##.#
            .....
            #.##.
            ..##.
            """
                .trimIndent()
                .split('\n')
        ) == 2L
    )
    check(
        part1(
            """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
            """
                .trimIndent()
                .split('\n')
        ) == 5L
    )
    check(
        part1(
            """
            #####
            #####
            #####
            #####
            #####
            """
                .trimIndent()
                .split('\n')
        ) == 30L
    )
    check(
        part2(
            """
            #...#
            .....
            .....
            .....
            #...#
            """
                .trimIndent()
                .split('\n')
        ) == 1L
    )
    check(
        part2(
            """
            .#...
            ....#
            .....
            #....
            ...#.
            """
                .trimIndent()
                .split('\n')
        ) == 1L
    )
    check(
        part2(
            """
            ..#..
            .....
            #...#
            .....
            ..#..
            """
                .trimIndent()
                .split('\n')
        ) == 1L
    )
    check(
        part2(
            """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
            """
                .trimIndent()
                .split('\n')
        ) == 1L
    )
    check(
        part2(
            """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
            """
                .trimIndent()
                .split('\n')
        ) == 6L
    )
    check(
        part2(
            """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
            """
                .trimIndent()
                .split('\n')
        ) == 6L
    )
    check(
        part2(
            """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """
                .trimIndent()
                .split('\n')
        ) == 5L
    )
    check(
        part2(
            """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
            """
                .trimIndent()
                .split('\n')
        ) == 196L
    )
    val input = readInput("Day03")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}
