import kotlin.time.measureTimedValue

data class Vec2(val x: Int, val y: Int)

operator fun Vec2.plus(other: Vec2): Vec2 {
    return Vec2(x + other.x, y + other.y)
}

operator fun Vec2.minus(other: Vec2): Vec2 {
    return Vec2(x - other.x, y - other.y)
}

fun Vec2.flipX(): Vec2 {
    return Vec2(-x, y)
}

fun Vec2.flipY(): Vec2 {
    return Vec2(x, -y)
}

fun main() {
    fun unwrapLightGrid(input: List<String>): List<List<Long>> {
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
        var id = map.keys.filter { from -> map.getValue(from).size == 2 }[0]
        val visited = mutableSetOf<Long>()
        val lightGrid = mutableListOf<List<Long>>()
        outer@ while (true) {
            val row = mutableListOf<Long>()
            val q = map.getValue(id).filter { it !in visited }
            while (true) {
                val ids = map.getValue(id).filter { it !in visited }
                row.add(id)
                if (ids.isEmpty()) {
                    lightGrid.add(row)
                    break@outer
                } else if (ids.size == 1) {
                    if (lightGrid.isEmpty() || row.size == lightGrid[0].size) {
                        visited.add(id)
                        lightGrid.add(row)
                        val x = q.firstOrNull { it !in visited }
                        if (x == null) {
                            break@outer
                        } else {
                            id = x
                        }
                        continue@outer
                    } else {
                        // last row has only one id
                        visited.add(id)
                        id = ids[0]
                    }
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
                            ids[1]
                        } else {
                            // keep to the edge
                            ids.first { map.getValue(it).size <= 3 }
                        }
                    }
                }
            }
        }
        return lightGrid
    }

    fun part1(input: List<String>): Long {
        val lightGrid = unwrapLightGrid(input)
        val centerRow = lightGrid[lightGrid.size / 2]
        return centerRow[centerRow.size / 2]
    }

    fun part2(input: List<String>, positions: Map<Long, Vec2>, id: Long): Long {
        val lightGrid = unwrapLightGrid(input)
        val k = positions.keys.toList()
        val q = positions.getValue(k[1]) - positions.getValue(k[0])
        val r = positions.getValue(k[2]) - positions.getValue(k[0])
        fun getVec(id: Long): Vec2 {
            val row = lightGrid.indexOfFirst { it.contains(id) }
            return Vec2(
                lightGrid[row].indexOfFirst { it == id },
                row,
            )
        }

//        val asdf = getVec(k[1])
//        val asdf2 = getVec(k[0])
        val qq = getVec(k[1]) - getVec(k[0])
        val rr = getVec(k[2]) - getVec(k[0])
        if (q == qq) {
            if (r == rr) {

            } else {

            }
        } else {
            if (r == rr) {

            } else {

            }
        }
        return 0L
    }

    val testInput = readInput("Day06_test")
    check(part1(testInput) == 6L)
//    check(
//        part2(
//            input = testInput,
//            positions = mapOf(
//                1L to Vec2(11, 20),
//                2L to Vec2(10, 22),
//                3L to Vec2(12, 20),
//            ),
//            id = 7L,
//        ) == 1222L,
//    )
    val input = readInput("Day06")
    measureTimedValue { part1(input) }.println()
    measureTimedValue {
        part2(
            input = input,
            positions = mapOf(
                1L to Vec2(11, 20),
                2L to Vec2(29, 59),
                3L to Vec2(56, 35),
            ),
            id = 2026L,
        )
    }.println()
}
