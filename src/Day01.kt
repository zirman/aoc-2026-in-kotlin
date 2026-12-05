import kotlin.time.measureTimedValue

fun main() {
    fun part1(input: List<String>): Long = input
        .map { it.toLong() }
        .groupingBy { it }
        .eachCount()
        .asSequence()
        .sortedByDescending { (_, count) -> count }
        .take(3)
        .map { (id1, _) -> id1 }
        .reduce { id1, id2 -> id1 * id2 }

    fun part2(input: List<String>): Long = input
        .map { it.toLong() }
        .groupingBy { it }
        .eachCount()
        .asSequence()
        .sortedBy { (_, count) -> count }
        .take(3)
        .map { (id1, _) -> id1 }
        .reduce { id1, id2 -> id1 * id2 }

    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276L)
    val input = readInput("Day01")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}
