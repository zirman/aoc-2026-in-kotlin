import kotlin.time.measureTimedValue

fun main() {
    fun part1(input: List<String>): Long {
        fun List<List<Char>>.printTime(): Long {
            return indices.sumOf { row ->
                this[row].indices.sumOf { col ->
                    (1L + (1000 * col) + row) * when (this[row][col]) {
                        '|' -> 2
                        '-' -> 3
                        'F' -> 5
                        '7' -> 7
                        'L' -> 11
                        'J' -> 13
                        '#', '.' -> 0
                        else -> TODO()
                    }
                }
            }
        }

        val x = input.map { it.toMutableList() }

        fun isConnectedUp(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '.', '|', 'J', 'L' -> true
                '#', '-', '7', 'F' -> false
                else -> TODO()
            }
        }

        fun canLinkDown(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '.', '|', '7', 'F' -> true
                '#', '-', 'J', 'L' -> false
                else -> TODO()
            }
        }

        fun canLinkLeft(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '.', '-', '7', 'J' -> true
                '#', '|', 'F', 'L' -> false
                else -> TODO()
            }
        }

        fun canLinkRight(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '.', '-', 'F', 'L' -> true
                '#', '|', '7', 'J' -> false
                else -> TODO()
            }
        }

        fun mustLinkUp(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '|', 'J', 'L' -> true
                '.', '#', '-', '7', 'F' -> false
                else -> TODO()
            }
        }

        fun mustLinkDown(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '|', '7', 'F' -> true
                '.', '#', '-', 'J', 'L' -> false
                else -> TODO()
            }
        }

        fun mustLinkLeft(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '-', '7', 'J' -> true
                '.', '#', '|', 'F', 'L' -> false
                else -> TODO()
            }
        }

        fun mustLinkRight(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '-', 'F', 'L' -> true
                '.', '#', '|', '7', 'J' -> false
                else -> TODO()
            }
        }

        fun Boolean.toInt(): Int = if (this) 1 else 0

        var updated = true
        while (updated) {
            updated = false
            x.indices.forEach { row ->
                x[row].indices.forEach { col ->
                    if (x[row][col] == '.' &&
                        mustLinkDown(row - 1, col).toInt() +
                        mustLinkUp(row + 1, col).toInt() +
                        mustLinkRight(row, col - 1).toInt() +
                        mustLinkLeft(row, col + 1).toInt() == 2
                    ) {
                        x[row][col] = if (mustLinkDown(row - 1, col)) {
                            if (mustLinkUp(row + 1, col)) {
                                '|'
                            } else if (mustLinkRight(row, col - 1)) {
                                'J'
                            } else if (mustLinkLeft(row, col + 1)) {
                                'L'
                            } else {
                                TODO()
                            }
                        } else if (mustLinkUp(row + 1, col)) {
                            if (mustLinkRight(row, col - 1)) {
                                '7'
                            } else if (mustLinkLeft(row, col + 1)) {
                                'F'
                            } else {
                                TODO()
                            }
                        } else if (mustLinkRight(row, col - 1)) {
                            if (mustLinkLeft(row, col + 1)) {
                                '-'
                            } else {
                                TODO()
                            }
                        } else {
                            TODO()
                        }
                        updated = true
                    }
                }
            }
            x.indices.forEach { row ->
                x[row].indices.forEach { col ->
                    if (x[row][col] == '.' &&
                        canLinkDown(row - 1, col).toInt() +
                        isConnectedUp(row + 1, col).toInt() +
                        canLinkRight(row, col - 1).toInt() +
                        canLinkLeft(row, col + 1).toInt() == 2
                    ) {
                        x[row][col] = if (canLinkDown(row - 1, col)) {
                            if (isConnectedUp(row + 1, col)) {
                                '|'
                            } else if (canLinkRight(row, col - 1)) {
                                'J'
                            } else if (canLinkLeft(row, col + 1)) {
                                'L'
                            } else {
                                TODO()
                            }
                        } else if (isConnectedUp(row + 1, col)) {
                            if (canLinkRight(row, col - 1)) {
                                '7'
                            } else if (canLinkLeft(row, col + 1)) {
                                'F'
                            } else {
                                TODO()
                            }
                        } else if (canLinkRight(row, col - 1)) {
                            if (canLinkLeft(row, col + 1)) {
                                '-'
                            } else {
                                TODO()
                            }
                        } else {
                            TODO()
                        }
                        updated = true
                    }
                }
            }
        }
        x.joinToString("\n") { it.joinToString("") { "$it" } }.also { println(it) }
        return x.printTime()
    }

    fun part2(input: List<String>): Long {
        fun List<List<Char>>.printTime(): Long {
            return indices.sumOf { row ->
                this[row].indices.sumOf { col ->
                    (1L + (1000 * col) + row) * when (this[row][col]) {
                        '|' -> 2
                        '-' -> 3
                        'F' -> 5
                        '7' -> 7
                        'L' -> 11
                        'J' -> 13
                        '#', '.' -> 0
                        else -> TODO()
                    }
                }
            }
        }

        val x = input.map { it.toMutableList() }

        fun isConnectedUp(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '.', '|', 'J', 'L' -> true
                '#', '-', '7', 'F' -> false
                else -> TODO()
            }
        }

        fun canLinkDown(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '.', '|', '7', 'F' -> true
                '#', '-', 'J', 'L' -> false
                else -> TODO()
            }
        }

        fun canLinkLeft(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '.', '-', '7', 'J' -> true
                '#', '|', 'F', 'L' -> false
                else -> TODO()
            }
        }

        fun canLinkRight(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '.', '-', 'F', 'L' -> true
                '#', '|', '7', 'J' -> false
                else -> TODO()
            }
        }

        fun mustLinkUp(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '|', 'J', 'L' -> true
                '.', '#', '-', '7', 'F' -> false
                else -> TODO()
            }
        }

        fun mustLinkDown(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '|', '7', 'F' -> true
                '.', '#', '-', 'J', 'L' -> false
                else -> TODO()
            }
        }

        fun mustLinkLeft(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '-', '7', 'J' -> true
                '.', '#', '|', 'F', 'L' -> false
                else -> TODO()
            }
        }

        fun mustLinkRight(row: Int, col: Int): Boolean {
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '-', 'F', 'L' -> true
                '.', '#', '|', '7', 'J' -> false
                else -> TODO()
            }
        }

        fun Boolean.toInt(): Int = if (this) 1 else 0

        var updated = true
        while (updated) {
            updated = false
            x.indices.forEach { row ->
                x[row].indices.forEach { col ->
                    if (x[row][col] == '.' &&
                        mustLinkDown(row - 1, col).toInt() +
                        mustLinkUp(row + 1, col).toInt() +
                        mustLinkRight(row, col - 1).toInt() +
                        mustLinkLeft(row, col + 1).toInt() == 2
                    ) {
                        x[row][col] = if (mustLinkDown(row - 1, col)) {
                            if (mustLinkUp(row + 1, col)) {
                                '|'
                            } else if (mustLinkRight(row, col - 1)) {
                                'J'
                            } else if (mustLinkLeft(row, col + 1)) {
                                'L'
                            } else {
                                TODO()
                            }
                        } else if (mustLinkUp(row + 1, col)) {
                            if (mustLinkRight(row, col - 1)) {
                                '7'
                            } else if (mustLinkLeft(row, col + 1)) {
                                'F'
                            } else {
                                TODO()
                            }
                        } else if (mustLinkRight(row, col - 1)) {
                            if (mustLinkLeft(row, col + 1)) {
                                '-'
                            } else {
                                TODO()
                            }
                        } else {
                            TODO()
                        }
                        updated = true
                    }
                }
            }
            x.indices.forEach { row ->
                x[row].indices.forEach { col ->
                    if (x[row][col] == '.' &&
                        canLinkDown(row - 1, col).toInt() +
                        isConnectedUp(row + 1, col).toInt() +
                        canLinkRight(row, col - 1).toInt() +
                        canLinkLeft(row, col + 1).toInt() == 2
                    ) {
                        x[row][col] = if (canLinkDown(row - 1, col)) {
                            if (isConnectedUp(row + 1, col)) {
                                '|'
                            } else if (canLinkRight(row, col - 1)) {
                                'J'
                            } else if (canLinkLeft(row, col + 1)) {
                                'L'
                            } else {
                                TODO()
                            }
                        } else if (isConnectedUp(row + 1, col)) {
                            if (canLinkRight(row, col - 1)) {
                                '7'
                            } else if (canLinkLeft(row, col + 1)) {
                                'F'
                            } else {
                                TODO()
                            }
                        } else if (canLinkRight(row, col - 1)) {
                            if (canLinkLeft(row, col + 1)) {
                                '-'
                            } else {
                                TODO()
                            }
                        } else {
                            TODO()
                        }
                        updated = true
                    }
                }
            }
        }
        x.joinToString("\n") { it.joinToString("") { "$it" } }.also { println(it) }
        return x.printTime()
    }

    val testInput1 = readInput("Day09_test1")
    check(part1(testInput1) == 50104L)
    val testInput2 = readInput("Day09_test2")
    check(part1(testInput2) == 290521L)
    val testInput3 = readInput("Day09_test3")
    check(part1(testInput3) == 1853455L)
    check(part2(testInput2) == 662985L)
    check(part2(testInput3) == 2663193L)
    val input = readInput("Day09")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}
