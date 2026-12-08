import jdk.internal.org.jline.utils.Colors.s
import kotlin.also
import kotlin.collections.getOrPut
import kotlin.time.measureTimedValue

sealed interface Rul {
    data class Pos(val pos: Vec2) : Rul
    data class Rel(val relLoc: String, val rel: Vec2) : Rul
    data class Bet(val startLoc: String, val endLoc: String) : Rul
}

sealed interface Rhs {
    data class Pos(val pos: Vec2) : Rhs
    data class Rel(val relLoc: String, val rel: Vec2) : Rhs
    data class Bet(val startLoc: String, val endLoc: String) : Rhs
    data class End(val startLoc: String, val midLoc: String) : Rhs
}

fun main() {
    fun part1(input: List<String>): Vec2 {
        fun parse(input: List<String>): Map<String, Rul> {
            return buildMap {
                input.forEach { line ->
                    """^([A-Z]+) is at (\d+),(\d+)$""".toRegex().matchEntire(line)?.destructured
                        ?.also { [loc, col, row] ->
                            put(loc, Rul.Pos(Vec2(col.toInt(), row.toInt())))
                        } ?: """^([A-Z]+) is ([+-]\d+),([+-]\d+) from ([A-Z]+)$""".toRegex()
                        .matchEntire(line)?.destructured
                        ?.also { [loc, col, row, from] ->
                            put(loc, Rul.Rel(from, Vec2(col.toInt(), row.toInt())))
                        } ?: """^([A-Z]+) is between ([A-Z]+) and ([A-Z]+)$""".toRegex().matchEntire(line)?.destructured
                        ?.also { [loc, betLoc1, betLoc2] ->
                            put(loc, Rul.Bet(betLoc1, betLoc2))
                        }
                }
            }
        }

        val locs: Map<String, Rul> = parse(input)

        fun find(loc: String): Vec2 {
            return when (val rul = locs.getValue(loc)) {
                is Rul.Pos -> {
                    rul.pos
                }

                is Rul.Rel -> {
                    find(rul.relLoc) + rul.rel
                }

                is Rul.Bet -> {
                    val p = find(rul.startLoc) + find(rul.endLoc)
                    Vec2(p.x / 2, p.y / 2)
                }
            }
        }
        return find("SHOVEL")
    }

    fun part2(input: List<String>): Vec2 {
        fun parse(input: List<String>): Map<String, List<Rhs>> {
            return buildMap {
                input.forEach { line ->
                    """^([A-Z]+) is at (\d+),(\d+)$"""
                        .toRegex().matchEntire(line)?.destructured
                        ?.also { [loc, col, row] ->
                            getOrPut(loc) { mutableListOf() }
                                .add(Rhs.Pos(Vec2(col.toInt(), row.toInt())))
                        } ?: """^([A-Z]+) is ([+-]\d+),([+-]\d+) from ([A-Z]+)$"""
                        .toRegex().matchEntire(line)?.destructured
                        ?.also { [loc, col, row, from] ->
                            getOrPut(loc) { mutableListOf() }
                                .add(Rhs.Rel(from, Vec2(col.toInt(), row.toInt())))
                            getOrPut(from) { mutableListOf() }
                                .add(Rhs.Rel(loc, Vec2(col.toInt(), row.toInt()).inv()))
                        } ?: """^([A-Z]+) is between ([A-Z]+) and ([A-Z]+)$"""
                        .toRegex().matchEntire(line)?.destructured
                        ?.also { [loc, startLoc, endLoc] ->
                            getOrPut(loc) { mutableListOf() }
                                .add(Rhs.Bet(startLoc, endLoc))
                            getOrPut(startLoc) { mutableListOf() }
                                .add(Rhs.End(endLoc, loc))
                            getOrPut(endLoc) { mutableListOf() }
                                .add(Rhs.End(startLoc, loc))
                        }
                }
            }.toMutableMap()
        }

        val eqs = parse(input).also { println(it) }
        val cache = mutableMapOf<String, Vec2>()
        fun find(loc: String): Vec2 {
            var locs = setOf(loc)
            while (true) {
                var updatedCache = false
                cache[loc]?.run { return this }
                val t = buildSet {
                    locs.forEach { loc ->
                        if (loc in cache) return@forEach
                        eqs.getValue(loc).forEach { rhs ->
                            when (rhs) {
                                is Rhs.Pos -> {
                                    updatedCache = true
                                    cache[loc] = rhs.pos
                                }

                                is Rhs.Rel -> {
                                    if (rhs.relLoc in cache) {
                                        updatedCache = true
                                        cache[loc] = cache.getValue(rhs.relLoc) + rhs.rel
                                    } else {
                                        add(loc)
                                        add(rhs.relLoc)
                                    }
                                }

                                is Rhs.Bet -> {
                                    if (rhs.startLoc in cache && rhs.endLoc in cache) {
                                        updatedCache = true
                                        cache[loc] = (cache.getValue(rhs.startLoc) + cache.getValue(rhs.endLoc))
                                            .let { [x, y] -> Vec2(x / 2, y / 2) }
                                    } else {
                                        add(loc)
                                        if (rhs.startLoc !in cache) {
                                            add(rhs.startLoc)
                                        }
                                        if (rhs.endLoc !in cache) {
                                            add(rhs.endLoc)
                                        }
                                    }
                                }

                                is Rhs.End -> {
                                    if (rhs.startLoc in cache && rhs.midLoc in cache) {
                                        updatedCache = true
                                        cache[loc] = cache.getValue(rhs.midLoc) +
                                                (cache.getValue(rhs.midLoc) - cache.getValue(rhs.startLoc))
                                    } else {
                                        add(loc)
                                        if (rhs.startLoc !in cache) {
                                            add(rhs.startLoc)
                                        }
                                        if (rhs.midLoc !in cache) {
                                            add(rhs.midLoc)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (!updatedCache && locs == t) {
                    println("Infinite Loop")
                    return Vec2(0, 0)
                }
                locs = t
            }
        }
        return find("X")
    }

    val testInput = readInput("Day07_test")
    check(part1(testInput) == Vec2(10185, 13797))
    val input = readInput("Day07")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}
