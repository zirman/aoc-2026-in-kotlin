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

        fun canLinkUp(row: Int, col: Int): Boolean {
            val row = row + 1
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '.', '|', 'J', 'L' -> true
                '#', '-', '7', 'F' -> false
                else -> TODO()
            }
        }

        fun canLinkDown(row: Int, col: Int): Boolean {
            val row = row - 1
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '.', '|', '7', 'F' -> true
                '#', '-', 'J', 'L' -> false
                else -> TODO()
            }
        }

        fun canLinkLeft(row: Int, col: Int): Boolean {
            val col = col + 1
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '.', '-', '7', 'J' -> true
                '#', '|', 'F', 'L' -> false
                else -> TODO()
            }
        }

        fun canLinkRight(row: Int, col: Int): Boolean {
            val col = col - 1
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '.', '-', 'F', 'L' -> true
                '#', '|', '7', 'J' -> false
                else -> TODO()
            }
        }

        fun mustLinkUp(row: Int, col: Int): Boolean {
            val row = row + 1
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '|', 'J', 'L' -> true
                '.', '#', '-', '7', 'F' -> false
                else -> TODO()
            }
        }

        fun mustLinkDown(row: Int, col: Int): Boolean {
            val row = row - 1
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '|', '7', 'F' -> true
                '.', '#', '-', 'J', 'L' -> false
                else -> TODO()
            }
        }

        fun mustLinkLeft(row: Int, col: Int): Boolean {
            val col = col + 1
            return row in x.indices && col in x[row].indices && when (x[row][col]) {
                '-', '7', 'J' -> true
                '.', '#', '|', 'F', 'L' -> false
                else -> TODO()
            }
        }

        fun mustLinkRight(row: Int, col: Int): Boolean {
            val col = col - 1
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
                        mustLinkDown(row, col).toInt() +
                        mustLinkUp(row, col).toInt() +
                        mustLinkRight(row, col).toInt() +
                        mustLinkLeft(row, col).toInt() == 2
                    ) {
                        x[row][col] = if (mustLinkDown(row, col)) {
                            if (mustLinkUp(row, col)) {
                                '|'
                            } else if (mustLinkRight(row, col)) {
                                'J'
                            } else if (mustLinkLeft(row, col)) {
                                'L'
                            } else {
                                TODO()
                            }
                        } else if (mustLinkUp(row, col)) {
                            if (mustLinkRight(row, col)) {
                                '7'
                            } else if (mustLinkLeft(row, col)) {
                                'F'
                            } else {
                                TODO()
                            }
                        } else if (mustLinkRight(row, col)) {
                            if (mustLinkLeft(row, col)) {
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
                        canLinkDown(row, col).toInt() +
                        canLinkUp(row, col).toInt() +
                        canLinkRight(row, col).toInt() +
                        canLinkLeft(row, col).toInt() == 2
                    ) {
                        x[row][col] = if (canLinkDown(row, col)) {
                            if (canLinkUp(row, col)) {
                                '|'
                            } else if (canLinkRight(row, col)) {
                                'J'
                            } else if (canLinkLeft(row, col)) {
                                'L'
                            } else {
                                TODO()
                            }
                        } else if (canLinkUp(row, col)) {
                            if (canLinkRight(row, col)) {
                                '7'
                            } else if (canLinkLeft(row, col)) {
                                'F'
                            } else {
                                TODO()
                            }
                        } else if (canLinkRight(row, col)) {
                            if (canLinkLeft(row, col)) {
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
//        x.joinToString("\n") { it.joinToString("") { "$it" } }.also { println(it) }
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

        val foo = Foo(input.map { it.toMutableList() })
        foo.groups.joinToString("\n") { it.joinToString("") { "${chars[it % chars.length]}" } }
            .also { println(it) }
        return foo.x.printTime()
    }

    val testInput1 = readInput("Day09_test1")
    check(part1(testInput1) == 50104L)
    val testInput2 = readInput("Day09_test2")
    check(part1(testInput2) == 290521L)
    val testInput3 = readInput("Day09_test3")
    check(part1(testInput3) == 1853455L)
//    check(part2(testInput2) == 662985L)
//    check(part2(testInput3) == 2663193L)
    val input = readInput("Day09")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}


class Foo(val x: List<MutableList<Char>>) {
    val groups: List<IntArray> = x.map { row -> IntArray(row.size) }
    fun fillCircuitDown(row: Int, col: Int, id: Int) {
        groups[row][col] = id
        val row = row + 1
        if (row in x.indices && col in x[row].indices && groups[row][col] == 0 && x[row][col] in "|LJ") {
            when (x[row][col]) {
                '|' -> {
                    fillCircuitDown(row, col, id)
                }

                'L' -> {
                    fillCircuitRight(row, col, id)
                }

                'J' -> {
                    fillCircuitLeft(row, col, id)
                }
            }
        }
    }

    fun fillCircuitRight(row: Int, col: Int, id: Int) {
        groups[row][col] = id
        val col = col + 1
        if (row in x.indices && col in x[row].indices && groups[row][col] == 0 && x[row][col] in "-J7") {
            when (x[row][col]) {
                '7' -> {
                    fillCircuitDown(row, col, id)
                }

                '-' -> {
                    fillCircuitRight(row, col, id)
                }

                'J' -> {
                    fillCircuitUp(row, col, id)
                }
            }
        }
    }

    fun fillCircuitLeft(row: Int, col: Int, id: Int) {
        groups[row][col] = id
        val col = col - 1
        if (row in x.indices && col in x[row].indices && groups[row][col] == 0 && x[row][col] in "-LF") {
            when (x[row][col]) {
                '-' -> {
                    fillCircuitLeft(row, col, id)
                }

                'L' -> {
                    fillCircuitUp(row, col, id)
                }

                'F' -> {
                    fillCircuitDown(row, col, id)
                }
            }
        }
    }

    fun fillCircuitUp(row: Int, col: Int, id: Int) {
        groups[row][col] = id
        val row = row - 1
        if (row in x.indices && col in x[row].indices && groups[row][col] == 0 && x[row][col] in "|7F") {
            when (x[row][col]) {
                '|' -> {
                    fillCircuitUp(row, col, id)
                }

                '7' -> {
                    fillCircuitLeft(row, col, id)
                }

                'F' -> {
                    fillCircuitRight(row, col, id)
                }
            }
        }
    }

    fun canLinkUp(row: Int, col: Int): Boolean {
        val row = row + 1
        return row in x.indices && col in x[row].indices && when (x[row][col]) {
            '.', '|', 'J', 'L' -> true
            '#', '-', '7', 'F' -> false
            else -> TODO()
        }
    }

    fun canLinkDown(row: Int, col: Int): Boolean {
        val row = row - 1
        return row in x.indices && col in x[row].indices && when (x[row][col]) {
            '.', '|', '7', 'F' -> true
            '#', '-', 'J', 'L' -> false
            else -> TODO()
        }
    }

    fun canLinkLeft(row: Int, col: Int): Boolean {
        val col = col + 1
        return row in x.indices && col in x[row].indices && when (x[row][col]) {
            '.', '-', '7', 'J' -> true
            '#', '|', 'F', 'L' -> false
            else -> TODO()
        }
    }

    fun canLinkRight(row: Int, col: Int): Boolean {
        val col = col - 1
        return row in x.indices && col in x[row].indices && when (x[row][col]) {
            '.', '-', 'F', 'L' -> true
            '#', '|', '7', 'J' -> false
            else -> TODO()
        }
    }

    fun mustLinkUp(row: Int, col: Int): Boolean {
        val row = row + 1
        return row in x.indices && col in x[row].indices && when (x[row][col]) {
            '|', 'J', 'L' -> true
            '.', '#', '-', '7', 'F' -> false
            else -> TODO()
        }
    }

    fun mustLinkDown(row: Int, col: Int): Boolean {
        val row = row - 1
        return row in x.indices && col in x[row].indices && when (x[row][col]) {
            '|', '7', 'F' -> true
            '.', '#', '-', 'J', 'L' -> false
            else -> TODO()
        }
    }

    fun mustLinkLeft(row: Int, col: Int): Boolean {
        val col = col + 1
        return row in x.indices && col in x[row].indices && when (x[row][col]) {
            '-', '7', 'J' -> true
            '.', '#', '|', 'F', 'L' -> false
            else -> TODO()
        }
    }

    fun mustLinkRight(row: Int, col: Int): Boolean {
        val col = col - 1
        return row in x.indices && col in x[row].indices && when (x[row][col]) {
            '-', 'F', 'L' -> true
            '.', '#', '|', '7', 'J' -> false
            else -> TODO()
        }
    }

    val unknownToCircuit = mutableMapOf<Int, MutableSet<Int>>()
    val circuitToUnknown = mutableMapOf<Int, MutableSet<Int>>()
    val paths: Map<Int, MutableSet<Int>>

    init {
        fun Boolean.toInt(): Int = if (this) 1 else 0

        var updated = true
        while (updated) {
            updated = false
            x.indices.forEach { row ->
                x[row].indices.forEach { col ->
                    if (x[row][col] == '.' &&
                        mustLinkDown(row, col).toInt() +
                        mustLinkUp(row, col).toInt() +
                        mustLinkRight(row, col).toInt() +
                        mustLinkLeft(row, col).toInt() == 2
                    ) {
                        x[row][col] = if (mustLinkDown(row, col)) {
                            if (mustLinkUp(row, col)) {
                                '|'
                            } else if (mustLinkRight(row, col)) {
                                'J'
                            } else if (mustLinkLeft(row, col)) {
                                'L'
                            } else {
                                TODO()
                            }
                        } else if (mustLinkUp(row, col)) {
                            if (mustLinkRight(row, col)) {
                                '7'
                            } else if (mustLinkLeft(row, col)) {
                                'F'
                            } else {
                                TODO()
                            }
                        } else if (mustLinkRight(row, col)) {
                            if (mustLinkLeft(row, col)) {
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
                        canLinkDown(row, col).toInt() +
                        canLinkUp(row, col).toInt() +
                        canLinkRight(row, col).toInt() +
                        canLinkLeft(row, col).toInt() == 2
                    ) {
                        x[row][col] = if (canLinkDown(row, col)) {
                            if (canLinkUp(row, col)) {
                                '|'
                            } else if (canLinkRight(row, col)) {
                                'J'
                            } else if (canLinkLeft(row, col)) {
                                'L'
                            } else {
                                TODO()
                            }
                        } else if (canLinkUp(row, col)) {
                            if (canLinkRight(row, col)) {
                                '7'
                            } else if (canLinkLeft(row, col)) {
                                'F'
                            } else {
                                TODO()
                            }
                        } else if (canLinkRight(row, col)) {
                            if (canLinkLeft(row, col)) {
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

        var g = 1
        x.indices.forEach { row ->
            x[row].indices.forEach { col ->
                if (groups[row][col] == 0) {
                    when (x[row][col]) {
                        '-' -> {
                            fillCircuitLeft(row, col, g)
                            fillCircuitRight(row, col, g)
                            g++
                        }

                        '|' -> {
                            fillCircuitUp(row, col, g)
                            fillCircuitDown(row, col, g)
                            g++
                        }

                        'J' -> {
                            fillCircuitLeft(row, col, g)
                            fillCircuitUp(row, col, g)
                            g++
                        }

                        '7' -> {
                            fillCircuitLeft(row, col, g)
                            fillCircuitDown(row, col, g)
                            g++
                        }

                        'L' -> {
                            fillCircuitUp(row, col, g)
                            fillCircuitRight(row, col, g)
                            g++
                        }

                        'F' -> {
                            fillCircuitRight(row, col, g)
                            fillCircuitDown(row, col, g)
                            g++
                        }

                        '.', '#' -> {
                        }

                        else -> TODO()
                    }
                }
            }
        }
        x.indices.forEach { row ->
            x[row].indices.forEach { col ->
                if (x[row][col] == '.') {
                    fillUnknown(row, col, g)
                    g++
                }
            }
        }
        val (start, end) = circuitToUnknown.getValue(circuitToUnknown.keys.first()).toList().let {
            if (it.size == 1) {
                Pair(it[0], it[0])
            } else if (it.size == 2) {
                Pair(it[0], it[1])
            } else {
                TODO()
            }
        }

        paths = unknownToCircuit + circuitToUnknown
        val allCircuits = paths.keys
        fun path(visited: List<Int>, id: Int): List<List<Int>> {
//            println(visited)
            if (id == end && allCircuits.all { it in visited || it == end }) {
                return listOf(visited + id)
            }
            if (id in visited && id in circuitToUnknown) {
                return emptyList()
            }
            val v = visited + id
            return paths.getValue(id).flatMap {
                path(v, it)
            }
        }
        path(listOf(groups[0][0]), start).also { println(it) }
    }

    fun fillUnknown(row: Int, col: Int, id: Int) {
        if (groups[row][col] == 0) {// row in x.indices && col in x[row].indices &&  && x[row][col] == '.'
            groups[row][col] = id
            fillUnknownUp(row, col, id)
            fillUnknownDown(row, col, id)
            fillUnknownLeft(row, col, id)
            fillUnknownRight(row, col, id)
        }
    }

    fun fillUnknownUp(row: Int, col: Int, id: Int) {
        val row = row - 1
        if (row in x.indices && col in x[row].indices) {
            when (x[row][col]) {
                '|', '7', 'F' -> {
                    unknownToCircuit.getOrPut(id) { mutableSetOf() }
                        .add(groups[row][col])
                    circuitToUnknown.getOrPut(groups[row][col]) { mutableSetOf() }
                        .add(id)
                }

                '.' -> {
                    fillUnknown(row, col, id)
                }
            }
        }
    }

    fun fillUnknownDown(row: Int, col: Int, id: Int) {
        val row = row + 1
        if (row in x.indices && col in x[row].indices) {
            when (x[row][col]) {
                '|', 'L', 'J' -> {
                    unknownToCircuit.getOrPut(id) { mutableSetOf() }
                        .add(groups[row][col])
                    circuitToUnknown.getOrPut(groups[row][col]) { mutableSetOf() }
                        .add(id)
                }

                '.' -> {
                    fillUnknown(row, col, id)
                }
            }
        }
    }

    fun fillUnknownLeft(row: Int, col: Int, id: Int) {
        val col = col - 1
        if (row in x.indices && col in x[row].indices) {
            when (x[row][col]) {
                '-', 'F', 'L' -> {
                    unknownToCircuit.getOrPut(id) { mutableSetOf() }
                        .add(groups[row][col])
                    circuitToUnknown.getOrPut(groups[row][col]) { mutableSetOf() }
                        .add(id)
                }

                '.' -> {
                    fillUnknown(row, col, id)
                }
            }
        }
    }

    fun fillUnknownRight(row: Int, col: Int, id: Int) {
        val col = col + 1
        if (row in x.indices && col in x[row].indices) {
            when (x[row][col]) {
                '-', '7', 'J' -> {
                    unknownToCircuit.getOrPut(id) { mutableSetOf() }
                        .add(groups[row][col])
                    circuitToUnknown.getOrPut(groups[row][col]) { mutableSetOf() }
                        .add(id)
                }

                '.' -> {
                    fillUnknown(row, col, id)
                }
            }
        }
    }
}

val chars = "#ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxyz@$%&"
