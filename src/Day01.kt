fun main() {
    fun part1(input: List<String>): Long = input
        .map { it.toLong() }
        .groupBy { it }
        .map { (id, v) -> Pair(id, v.count()) }
        .asSequence()
        .sortedByDescending { (_, count) -> count }
        .take(3)
        .map { (id1, _) -> id1 }
        .reduce { id1, id2 -> id1 * id2 }

    fun part2(input: List<String>): Long = input
        .map { it.toLong() }
        .groupBy { it }
        .map { (id, v) -> Pair(id, v.count()) }
        .asSequence()
        .sortedBy { (_, count) -> count }
        .take(3)
        .map { (id1, _) -> id1 }
        .reduce { id1, id2 -> id1 * id2 }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276L)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
