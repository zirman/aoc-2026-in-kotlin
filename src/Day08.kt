import com.sun.org.apache.xml.internal.security.keys.keyresolver.KeyResolver.length
import jdk.internal.org.jline.utils.Colors.s
import kotlin.time.measureTimedValue

fun main() {
    fun part1(input: List<String>): String {
        var seed = """^Seed: ([a-z]+)$""".toRegex().matchEntire(input[0])!!.destructured
            .let { [seed] -> seed }
        val passwordStart = """^Password start: (\d+)$""".toRegex().matchEntire(input[1])!!.destructured
            .let { [passwordStart] -> passwordStart.toInt() - 1 }
        val passwordLength = """^Password length: (\d+)$""".toRegex().matchEntire(input[2])!!.destructured
            .let { [passwordLength] -> passwordLength.toInt() }
        var n = 0
        while (seed.length < passwordStart + passwordLength) {
            seed += seed.substring(n..n + n).reversed()
            n++
        }
        return seed.substring(passwordStart..<passwordStart + passwordLength)
    }

    fun part2(input: List<String>): String {
        var seed = """^Seed: ([a-z]+)$""".toRegex().matchEntire(input[0])!!.destructured
            .let { [seed] -> seed }
        val passwordStart: Long = """^Password start: (\d+)$""".toRegex().matchEntire(input[1])!!.destructured
            .let { [passwordStart] -> passwordStart.toInt() - 1 } + 100_000_000_000_000L
        val passwordLength = """^Password length: (\d+)$""".toRegex().matchEntire(input[2])!!.destructured
            .let { [passwordLength] -> passwordLength.toInt() }
        val passwordRange = passwordStart..<passwordStart + passwordLength
        var from = 0L..0L
        var to = seed.length.toLong()..seed.length.toLong()
        while (true) {
            if (passwordRange.last <= to.last) {
                break
            }
            from = from.first + 1..from.last - from.first + from.first + 2
            to = to.last + 1..(to.last - to.first) + to.last + 2
        }
        var n = 0
        while (seed.length < from.last.toInt()) {
            seed += seed.substring(n..n + n).reversed()
            n++
        }
        return passwordRange
            .map { seed[(from.last - (it - to.first)).toInt()] }
            .joinToString("") { "$it" }
    }

    val testInput = readInput("Day08_test")
    check(part1(testInput) == "dceacbed")
    check(part2(testInput) == "edebcaac")
    val input = readInput("Day08")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}
