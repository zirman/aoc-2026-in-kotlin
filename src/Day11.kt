import kotlin.math.max
import kotlin.time.measureTimedValue

sealed interface Cmp {
    data class Gt(val num: Long) : Cmp
    data class Lt(val num: Long) : Cmp
    data object True : Cmp
}

sealed interface Day11 {
    data class Add(val num: Long, val cmp: Cmp) : Day11
    data class Sub(val num: Long, val cmp: Cmp) : Day11
}

fun main() {
    fun part1(input: List<String>): Long {
        var acc = 2026L
        input.forEach { line ->
            """^acc = acc \+ (-?\d+)(?: if acc ([<>]) (-?\d+))?$""".toRegex().matchEntire(line)?.destructured
                ?.also { [num, cmp, cmpNum] ->
                    if (cmp == "" ||
                        (cmp == ">" && acc > cmpNum.toLong()) ||
                        (cmp == "<" && acc < cmpNum.toLong())
                    ) {
                        acc += num.toLong()
                    }
                } ?: """^acc = (-?\d+) - acc(?: if acc ([<>]) (-?\d+))?$""".toRegex().matchEntire(line)!!.destructured
                .also { [num, cmp, cmpNum] ->
                    if (cmp == "" ||
                        (cmp == ">" && acc > cmpNum.toLong()) ||
                        (cmp == "<" && acc < cmpNum.toLong())
                    ) {
                        acc = num.toLong() - acc
                    }
                }
        }
        return acc
    }

    fun part2(input: List<String>): Long {
        val insts = input.map { line ->
            """^acc = acc \+ (-?\d+)(?: if acc ([<>]) (-?\d+))?$""".toRegex().matchEntire(line)?.destructured
                ?.let { [num, cmp, cmpNum] ->
                    Day11.Add(
                        num.toLong(),
                        when (cmp) {
                            "" -> Cmp.True
                            "<" -> Cmp.Lt(cmpNum.toLong())
                            ">" -> Cmp.Gt(cmpNum.toLong())
                            else -> TODO()
                        }
                    )
                } ?: """^acc = (-?\d+) - acc(?: if acc ([<>]) (-?\d+))?$""".toRegex().matchEntire(line)!!.destructured
                .let { [num, cmp, cmpNum] ->
                    Day11.Sub(
                        num.toLong(),
                        when (cmp) {
                            "" -> Cmp.True
                            "<" -> Cmp.Lt(cmpNum.toLong())
                            ">" -> Cmp.Gt(cmpNum.toLong())
                            else -> TODO()
                        }
                    )
                }
        }

        tailrec fun recur(i: Int, accs: List<LongRange>): List<LongRange> {
            return if (i == -1) {
                accs
            } else {
                recur(
                    i - 1,
                    accs.flatMap { acc ->
                        buildList {
                            when (val inst = insts[i]) {
                                is Day11.Add -> {
                                    // acc = acc1 + num
                                    // acc1 = acc - num
                                    val acc1 = acc.first - inst.num..acc.last - inst.num
                                    when (inst.cmp) {
                                        is Cmp.Gt -> {
                                            acc1.greaterThan(inst.cmp.num)?.also {
                                                add(it)
                                            }
                                            acc.lessThanOrEqual(inst.cmp.num)?.also {
                                                add(it)
                                            }
                                        }

                                        is Cmp.Lt -> {
                                            acc1.lessThan(inst.cmp.num)?.also {
                                                add(it)
                                            }
                                            acc.greaterThanOrEqual(inst.cmp.num)?.also {
                                                add(it)
                                            }
                                        }

                                        is Cmp.True -> {
                                            add(acc1)
                                        }
                                    }
                                }

                                is Day11.Sub -> {
                                    // acc = num - acc1
                                    // acc1 = num - acc
                                    val acc1 = inst.num - acc.last..inst.num - acc.first
                                    when (inst.cmp) {
                                        is Cmp.Gt -> {
                                            acc1.greaterThan(inst.cmp.num)?.also {
                                                add(acc1)
                                            }
                                            acc.lessThanOrEqual(inst.cmp.num)?.also {
                                                add(acc)
                                            }
                                        }

                                        is Cmp.Lt -> {
                                            acc1.lessThan(inst.cmp.num)?.also {
                                                add(acc1)
                                            }
                                            acc.greaterThanOrEqual(inst.cmp.num)?.also {
                                                add(acc)
                                            }
                                        }

                                        is Cmp.True -> {
                                            add(acc1)
                                        }
                                    }
                                }
                            }
                        }
                    }.merge(),
                )
            }
        }
        return recur(insts.indices.last, listOf(2026L..2026)).sumOf { it.last - it.first + 1 }
    }

    val testInput = readInput("Day11_test")
    check(part1(testInput) == 3545L)
    check(part2(testInput) == 40L)
    val input = readInput("Day11")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}

fun LongRange.lessThan(max: Long): LongRange? {
    return if (last < max) {
        this
    } else if (first < max) {
        first..<max
    } else {
        null
    }
}

fun LongRange.lessThanOrEqual(max: Long): LongRange? {
    return if (last <= max) {
        this
    } else if (first <= max) {
        first..max
    } else {
        null
    }
}

fun LongRange.greaterThan(min: Long): LongRange? {
    return if (first > min) {
        this
    } else if (last > min) {
        min + 1..last
    } else {
        null
    }
}

fun LongRange.greaterThanOrEqual(min: Long): LongRange? {
    return if (first >= min) {
        this
    } else if (last >= min) {
        min..last
    } else {
        null
    }
}

fun List<LongRange>.merge(): List<LongRange> {
    return if (isEmpty()) {
        emptyList()
    } else {
        buildList {
            this@merge.sortedBy { it.first }.let { sorted ->
                var mergedRange = sorted.first()
                sorted.drop(1).forEach { range ->
                    if (range.first > mergedRange.last + 1) {
                        add(mergedRange)
                        mergedRange = range
                    } else {
                        mergedRange = mergedRange.first..max(mergedRange.last, range.last)
                    }
                }
                add(mergedRange)
            }
        }
    }
}
