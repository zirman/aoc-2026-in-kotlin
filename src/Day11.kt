import jdk.internal.util.random.RandomSupport.AbstractSpliteratorGenerator.ints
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

        tailrec fun recur(i: Int, accs: Set<Long>): Set<Long> {
            println("$i ${accs.size}")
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
                                    val acc1 = acc - inst.num
                                    when (inst.cmp) {
                                        is Cmp.Gt -> {
                                            if (acc1 > inst.cmp.num) {
                                                add(acc1)
                                            }
                                            if (acc <= inst.cmp.num) {
                                                add(acc)
                                            }
                                        }

                                        is Cmp.Lt -> {
                                            if (acc1 < inst.cmp.num) {
                                                add(acc1)
                                            }
                                            if (acc >= inst.cmp.num) {
                                                add(acc)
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
                                    val acc1 = inst.num - acc
                                    when (inst.cmp) {
                                        is Cmp.Gt -> {
                                            if (acc1 > inst.cmp.num) {
                                                add(acc1)
                                            }
                                            if (acc <= inst.cmp.num) {
                                                add(acc)
                                            }
                                        }

                                        is Cmp.Lt -> {
                                            if (acc1 < inst.cmp.num) {
                                                add(acc1)
                                            }
                                            if (acc >= inst.cmp.num) {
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
                    }.toSet(),
                )
            }
        }
        return recur(insts.indices.last, setOf(2026)).size.toLong()
    }

    val testInput = readInput("Day11_test")
    check(part1(testInput) == 3545L)
    check(part2(testInput) == 40L)
    val input = readInput("Day11")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}
