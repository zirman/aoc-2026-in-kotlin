import java.util.PriorityQueue
import kotlin.math.min
import kotlin.text.contains
import kotlin.time.measureTimedValue

data class Day10State(val steps: Int, val bots: List<Vec2>)

fun main() {
    fun part1(input: List<String>): Long {
        val mazes = input.joinToString("\n") { it }.split("\n\n")
        return mazes.map { it.split("\n") }
            .map { maze: List<String> ->
                operator fun List<String>.get(v: Vec2): Char {
                    return if (v.y in this.indices && v.x in this[v.y].indices) {
                        this[v.y][v.x]
                    } else {
                        '#'
                    }
                }

                val bots = maze.indices.flatMap { row ->
                    maze[row].indices.flatMap { col ->
                        if (maze[row][col] == '@') listOf(Vec2(col, row)) else emptyList()
                    }
                }
                context({ v: Vec2 -> maze[v] in ".S" }) {
                    bots.sumOf { bot ->
                        tailrec fun recur(frontier: Set<Vec2>, visited: Set<Vec2>, steps: Int): Int {
                            return if (frontier.any { maze[it] == 'S' }) {
                                steps
                            } else {
                                val visited = visited + frontier
                                val frontier = frontier
                                    .flatMap { it.step() }
                                    .filter { it !in visited }
                                    .toSet()
                                recur(frontier, visited, steps + 1)
                            }
                        }
                        recur(frontier = setOf(bot), visited = emptySet(), steps = 0)
                    }
                }
            }
            .map { it.toLong() }
            .reduce { a, b -> a * b }
    }

    fun part2(input: List<String>): Long {
        val mazes = input.joinToString("\n") { it }.split("\n\n")
        return mazes.map { it.split("\n") }
            .map { maze: List<String> ->
                operator fun List<String>.get(v: Vec2): Char {
                    return if (v.y in this.indices && v.x in this[v.y].indices) {
                        this[v.y][v.x]
                    } else {
                        '#'
                    }
                }

                val bots = maze.indices.flatMap { row ->
                    maze[row].indices.flatMap { col ->
                        if (maze[row][col] == '@') listOf(Vec2(col, row)) else emptyList()
                    }
                }
                val shelters = maze.indices.flatMap { row ->
                    maze[row].indices.flatMap { col ->
                        if (maze[row][col] == 'S') listOf(Vec2(col, row)) else emptyList()
                    }
                }
                val dists: List<IntArray> = maze.map { IntArray(it.length) }
                operator fun List<IntArray>.get(v: Vec2): Int {
                    return if (v.y in this.indices && v.x in this[v.y].indices) {
                        this[v.y][v.x]
                    } else {
                        0
                    }
                }

                operator fun List<IntArray>.set(v: Vec2, i: Int) {
                    if (v.y in this.indices && v.x in this[v.y].indices) {
                        this[v.y][v.x] = i
                    }
                }
                context({ v: Vec2 -> maze[v] in ".S@" }) {
                    tailrec fun recur(frontier: Set<Vec2>, visited: Set<Vec2>, steps: Int) {
                        frontier.forEach {
                            dists[it] = steps
                        }
                        if (frontier.isNotEmpty()) {
                            val visited = visited + frontier
                            val frontier = frontier
                                .flatMap { it.step() }
                                .filter { maze[it] in ".S@" && it !in visited }
                                .toSet()
                            recur(frontier, visited, steps + 1)
                        }
                    }
                    recur(frontier = shelters.toSet(), visited = emptySet(), steps = 0)
                }
                val q = PriorityQueue(compareBy<Day10State> { it.bots.sumOf { dists[it] } }.thenBy { it.steps })

                q.add(Day10State(steps = 0, bots = bots))
                val visitedSteps = mutableMapOf<List<Vec2>, Int>()
                var bestSolution = Int.MAX_VALUE
                context({ v: Vec2 -> maze[v] in ".S@" }) {
                    tailrec fun recur(): Int {
                        if (q.isEmpty()) return bestSolution
                        val state = q.remove()
                        val bots = state.bots
                        if (bots.sumOf { dists[it] } == 0) {
                            if (state.steps > bestSolution) return bestSolution
                            else {
                                bestSolution = state.steps
                                q.removeAll { it.steps + it.bots.maxOf { dists[it] } >= bestSolution }
                            }
                        }
//                        if (state.steps + bots.maxOf { dists[it] } >= bestSolution) return recur()
                        val steps = state.steps + 1
                        var botsNext = bots.map { it.up() }
                        var wasVisitedSteps = visitedSteps[botsNext]
                        if (steps + botsNext.maxOf { dists[it] } < bestSolution && (wasVisitedSteps == null || wasVisitedSteps > steps)) {
                            q.add(Day10State(steps, botsNext))
                            visitedSteps[botsNext] = steps
                            if (wasVisitedSteps != null) {
                                q.remove(Day10State(wasVisitedSteps, botsNext))
                            }
                        }
                        botsNext = bots.map { it.down() }
                        wasVisitedSteps = visitedSteps[botsNext]
                        if (steps + botsNext.maxOf { dists[it] } < bestSolution && (wasVisitedSteps == null || wasVisitedSteps > steps)) {
                            q.add(Day10State(steps, botsNext))
                            visitedSteps[botsNext] = steps
                            if (wasVisitedSteps != null) {
                                q.remove(Day10State(wasVisitedSteps, botsNext))
                            }
                        }
                        botsNext = bots.map { it.left() }
                        wasVisitedSteps = visitedSteps[botsNext]
                        if (steps + botsNext.maxOf { dists[it] } < bestSolution && (wasVisitedSteps == null || wasVisitedSteps > steps)) {
                            q.add(Day10State(steps, botsNext))
                            visitedSteps[botsNext] = steps
                            if (wasVisitedSteps != null) {
                                q.remove(Day10State(wasVisitedSteps, botsNext))
                            }
                        }
                        botsNext = bots.map { it.right() }
                        wasVisitedSteps = visitedSteps[botsNext]
                        if (steps + botsNext.maxOf { dists[it] } < bestSolution && (wasVisitedSteps == null || wasVisitedSteps > steps)) {
                            q.add(Day10State(steps, botsNext))
                            visitedSteps[botsNext] = steps
                            if (wasVisitedSteps != null) {
                                q.remove(Day10State(wasVisitedSteps, botsNext))
                            }
                        }
                        return recur()
                    }
                    recur()
                }
            }
            .map { it.toLong() }
            .reduce { a, b -> a * b }
    }

    val testInput = readInput("Day10_test")
    check(part1(testInput) == 48384L)
    check(part2(testInput) == 11424L)
    val input = readInput("Day10")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}
