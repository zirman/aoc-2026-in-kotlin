@file:OptIn(ExperimentalStdlibApi::class)

import jdk.internal.org.jline.utils.InfoCmp
import kotlin.time.measureTimedValue

sealed interface Button {
    data class Add(val x: Long) : Button
    data class Mul(val x: Long) : Button
    data class Div(val x: Long) : Button
    data class Rep(val x: Char, val y: Char) : Button
    data object Oct : Button
    data object Bksp : Button
}

fun main() {
    val buttonRegex = """\s*\[([^]]+)]""".toRegex()
    fun Long.toOctal(): Long {
        var x = 1_073_741_824L * 8 * 8 * 8
        var s = this
        var q = 0L

        while (x != 0L) {
            q = (q * 10) + s / x
            s -= ((s / x) * x)
            x /= 8
        }
        return q
    }

    fun Long.press(button: Button): Long {
        return when (button) {
            is Button.Add -> this * 10 + button.x
            is Button.Bksp -> this / 10
            is Button.Div -> this / button.x
            is Button.Mul -> this * button.x
            is Button.Oct -> this.toOctal()
            is Button.Rep -> toString().map { if (it == button.x) button.y else it }.joinToString("") { "$it" }.toLong()
        }
    }

    fun buildButtons(input: List<String>): List<Button> {
        val x = input.first()
        var i = 0
        return buildList {
            while (true) {
                val r = buttonRegex.matchAt(x, i) ?: break
                i = r.range.last + 1
                val (button) = r.destructured
                """(\d+)""".toRegex().matchEntire(button)?.destructured?.also { (a) ->
                    add(Button.Add(a.toLong()))
                }
                    ?: """\*(\d+)""".toRegex().matchEntire(button)?.destructured?.also { (a) ->
                        add(Button.Mul(a.toLong()))
                    }
                    ?: """/(\d+)""".toRegex().matchEntire(button)?.destructured?.also { (a) ->
                        add(Button.Div(a.toLong()))
                    }
                    ?: """(\d+)->(\d+)""".toRegex().matchEntire(button)?.destructured?.also { (a, b) ->
                        add(Button.Rep(a[0], b[0]))
                    }
                    ?: """oct""".toRegex().matchEntire(button)?.also {
                        add(Button.Oct)
                    }
                    ?: """bksp""".toRegex().matchEntire(button)?.also {
                        add(Button.Bksp)
                    }
            }
        }
    }

    fun part1(input: List<String>): Long {
        val buttons = buildButtons(input)
        return buildSet {
            fun recur(i: Int, x: Long) {
                if (i == 4) return
                add(x)
                buttons.forEach {
                    recur(i + 1, x.press(it))
                }
            }
            recur(0, 0)
        }.sum()
    }

    fun part2(input: List<String>): Long {
        val buttons = buildButtons(input)
        return buildSet {
            fun bar(x: Long) {
                if (x in this) return
                add(x)
                buttons.forEach { a ->
                    bar(x.press(a).takeIf { it < 10000 } ?: x)
                }
            }
            bar(0)
        }.sum()
    }

    check(123L.toOctal() == 173L)
    check(part1(readInput("Day05_test")) == 4268L)
    check(part2(readInput("Day05_test")).also { println(it) } == 35_332_647L)
    val input = readInput("Day05")
    measureTimedValue { part1(input) }.println()
    measureTimedValue { part2(input) }.println()
}
