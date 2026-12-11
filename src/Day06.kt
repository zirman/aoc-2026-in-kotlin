import kotlin.time.measureTimedValue

data class Vec2(val x: Int, val y: Int) {
    operator fun plus(other: Vec2): Vec2 {
        return Vec2(x + other.x, y + other.y)
    }

    operator fun minus(other: Vec2): Vec2 {
        return Vec2(x - other.x, y - other.y)
    }

    operator fun times(other: Int): Vec2 {
        return Vec2(x * other, y * other)
    }

    operator fun div(d: Int): Vec2 {
        check(x % d == 0 && y % d == 0)
        return Vec2(x / d, y / d)
    }

    fun flipX(): Vec2 {
        return Vec2(-x, y)
    }

    fun flipY(): Vec2 {
        return Vec2(x, -y)
    }

    context(isValid: (Vec2) -> Boolean)
    fun up(): Vec2 {
        return Vec2(x, y - 1).takeIf(isValid) ?: this
    }

    context(isValid: (Vec2) -> Boolean)
    fun down(): Vec2 {
        return Vec2(x, y + 1).takeIf(isValid) ?: this
    }

    context(isValid: (Vec2) -> Boolean)
    fun left(): Vec2 {
        return Vec2(x - 1, y).takeIf(isValid) ?: this
    }

    context(isValid: (Vec2) -> Boolean)
    fun right(): Vec2 {
        return Vec2(x + 1, y).takeIf(isValid) ?: this
    }

    context(isValid: (Vec2) -> Boolean)
    fun step(): List<Vec2> {
        return listOf(up(), down(), left(), right())
    }

    override fun toString(): String {
        return "$x,$y"
    }
}

fun main() {
    fun unwrapLightGrid(input: List<String>, c: Int, b: Int): List<List<Long>> {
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
        var id = map.keys.filter { from -> map.getValue(from).size == 2 }[c]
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
                            ids[b]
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
        val lightGrid = unwrapLightGrid(input, 0, 0)
        val centerRow = lightGrid[lightGrid.size / 2]
        return centerRow[centerRow.size / 2]
    }

    fun part2(input: List<String>, positions: Map<Long, Vec2>, id: Long): Long {
        (3 downTo 0).forEach { c ->
            (1 downTo 0).forEach { b ->
                val lightGrid = unwrapLightGrid(input, c, b)
                val k = positions.keys.toList()
                val q = positions.getValue(k[1]) - positions.getValue(k[0])
                val r = positions.getValue(k[2]) - positions.getValue(k[0])
                val z = positions.getValue(k[2]) - positions.getValue(k[1])
                fun getVec(id: Long): Vec2 {
                    val row = lightGrid.indexOfFirst { it.contains(id) }
                    return Vec2(
                        lightGrid[row].indexOfFirst { it == id },
                        row,
                    )
                }

                var qq = getVec(k[1]) - getVec(k[0])
                var rr = getVec(k[2]) - getVec(k[0])
                var zz = getVec(k[2]) - getVec(k[1])
                if (q == qq && r == rr && z == zz) {
                    val x = (positions.getValue(k[0]) - getVec(k[0])) + getVec(id)
                    return (x.x.toString() + x.y.toString()).toLong()
                }
                qq = getVec(k[1]).flipX().flipY() - getVec(k[0]).flipX().flipY()
                rr = getVec(k[2]).flipX().flipY() - getVec(k[0]).flipX().flipY()
                zz = getVec(k[2]).flipX().flipY() - getVec(k[1]).flipX().flipY()
                if (q == qq && r == rr && z == zz) {
                    val x = ((positions.getValue(k[0]) - (getVec(k[0]).flipX().flipY())) + getVec(id).flipX().flipY())
                    return (x.x.toString() + x.y.toString()).toLong()
                }
                qq = getVec(k[1]).flipX() - getVec(k[0]).flipX()
                rr = getVec(k[2]).flipX() - getVec(k[0]).flipX()
                zz = getVec(k[2]).flipX() - getVec(k[1]).flipX()
                if (q == qq && r == rr && z == zz) {
                    val x = ((positions.getValue(k[0]) - getVec(k[0]).flipX()) + getVec(id).flipX())
                    return (x.x.toString() + x.y.toString()).toLong()
                }
                qq = getVec(k[1]).flipY() - getVec(k[0]).flipY()
                rr = getVec(k[2]).flipY() - getVec(k[0]).flipY()
                zz = getVec(k[2]).flipY() - getVec(k[1]).flipY()
                if (q == qq && r == rr && z == zz) {
                    val x = (positions.getValue(k[0]) - (getVec(k[0]).flipY())) + getVec(id).flipY()
                    return (x.x.toString() + x.y.toString()).toLong()
                }
            }
        }
        return 0L
    }

    val testInput = readInput("Day06_test")
    check(part1(testInput) == 6L)
    check(
        part2(
            input = testInput,
            positions = mapOf(
                1L to Vec2(11, 20),
                2L to Vec2(10, 22),
                3L to Vec2(12, 20),
            ),
            id = 7L,
        ) == 1222L,
    )
    val input = readInput("Day06")
    measureTimedValue { part1(input) }.println()
    measureTimedValue {
        part2(
            input = input,
            positions = mapOf(
                1L to Vec2(47, 30),
                2L to Vec2(29, 59),
                3L to Vec2(56, 35),
            ),
            id = 2026L,
        )
    }.println()
}
