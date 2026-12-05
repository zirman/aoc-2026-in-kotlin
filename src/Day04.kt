@file:OptIn(ExperimentalStdlibApi::class)

import kotlin.time.measureTimedValue


fun main() {
    fun reprintSize(s: String): Long {
        return (1..s.length)
            .first { width ->
                val chunks = s.chunked(width)
                chunks.first().indices.all { col ->
                    chunks
                        .mapNotNull { letter ->
                            letter
                                .getOrNull(col)
                                .takeIf { it != '?' }
                        }
                        .allEqual()
                }
            }
            .toLong()
    }

    fun part1(input: List<String>): Long {
        return input.sumOf { reprintSize(it) }
    }

    fun part2(input: List<String>): Long {
        return reprintSize(input.joinToString("") { it })
    }
    check(reprintSize("o??v???y") == 5L)
    check(reprintSize("??bg?v??") == 4L)
    check(reprintSize("??b?????") == 1L)
    check(reprintSize("???") == 1L)
    check(part1(readInput("Day04_test")) == 16L)
    check(part2(readInput("Day04_test2")) == 16L)
    val input = readInput("Day04")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}
