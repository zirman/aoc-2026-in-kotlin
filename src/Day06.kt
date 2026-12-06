import kotlin.time.measureTimedValue

fun main() {
    fun Map<Long, List<Long>>.dist(from: Long, d: Int): List<Long> {
        return if (d == 1) {
            getValue(from)
        } else {
            getValue(from).flatMap { tos ->
                dist(tos, d - 1)
            }
        }
    }

    fun Map<Long, List<Long>>.corner(): Long {
        return keys.first { from -> getValue(from).size == 2 }
    }

    fun Map<Long, List<Long>>.walkRow(id: Long, visited: Set<Long>): List<Long> {
        return getValue(id).filter { it !in visited }
    }

    fun part1(input: List<String>): Long {
        val map = buildMap {
            input.forEach { line ->
                val [from, connections] = line.split('-')
                connections.split(',').forEach { to ->
                    getOrPut(from.toLong()) { mutableListOf() }.add(to.toLong())
                    getOrPut(to.toLong()) { mutableListOf() }.add(from.toLong())
                }
            }
        }
        // pick a starting corner
        var id = map.corner()
        val visited = mutableSetOf<Long>()
        val grid = mutableListOf<List<Long>>()
        outer@ while (true) {
            val row = mutableListOf<Long>()
            val q = map.walkRow(id, visited)
            while (true) {
                val ids = map.walkRow(id, visited)
                row.add(id)
                if (ids.isEmpty()) {
                    visited.add(id)
                    grid.add(row)
                    val x = q.firstOrNull { it !in visited }
                    if (x == null) {
                        break@outer
                    } else {
                        id = x
                    }
                    continue@outer
                } else if (ids.size == 1) {
                    // last row has only one id
                    visited.add(id)
                    id = ids[0]
                } else if (ids.size == 2) {
                    // choose id in direction that is touching visited ids
                    id = if (map.getValue(ids[0]).any { it in visited }) {
                        check(map.getValue(ids[1]).any { it in visited }.not())
                        visited.add(id)
                        ids[0]
                    } else if (map.getValue(ids[1]).any { it in visited }) {
                        check(map.getValue(ids[0]).any { it in visited }.not())
                        visited.add(id)
                        ids[1]
                    } else {
                        visited.add(id)
                        // this is the first row
                        if (visited.isEmpty()) {
                            // this is the first corner so we just pick the first
                            ids[0]
                        } else {
                            // keep to the edge
                            ids.first { map.getValue(it).size <= 3 }
                        }
                    }
                }
            }
        }
        val q = grid[(grid.size - 1) / 2]
        return q[(q.size - 1) / 2]
    }

    fun part2(input: List<String>): Long {
        return 0L
    }

    val testInput = readInput("Day06_test")
    check(part1(testInput) == 6L)
    val input = readInput("Day06")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}
