import kotlin.time.measureTimedValue

fun main() {
    val roygbv = sequence {
        while (true) {
            yieldAll("roygbv".toList())
        }
    }

    fun part1(input: List<String>): Long {
        val s = roygbv.iterator()
        val _ = s.next()
        var distance = 0L
        input.first().forEach { c2 ->
            for (c in s) {
                distance++
                if (c == c2) {
                    break
                }
            }
        }
        return distance
    }

    fun part2(input: List<String>): Long {
        val s = roygbv.iterator()
        val _ = s.next()
        var distance = 0L
        input.first()
            .toList()
            .sortedBy { "rvbgyo".indexOf(it) }
            .forEach { c2 ->
                for (c in s) {
                    distance++
                    if (c == c2) {
                        break
                    }
                }
            }
        return distance
    }
    check(part1(listOf("roygbv")) == 11L)
    check(part1(listOf("vbgyor")) == 30L)
    check(part1(listOf("vvvvvv")) == 35L)
    check(part2(listOf("vrvbvg")) == 33L)
    check(part2(listOf("groovyyoyo")) == 55L)
    check(part2(listOf("roygbvroygbvroygbv")) == 103L)
    val input = readInput("Day02")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}
