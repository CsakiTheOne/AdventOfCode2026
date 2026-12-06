package com.csakitheone.days

import com.csakitheone.utils.Puzzle
import kotlin.math.floor
import kotlin.math.pow

fun executeSequence(sequence: List<String>): Int {
    if (sequence.isEmpty() || sequence.first().isEmpty() || !sequence.first()[1].isDigit()) return 0

    var value = 0

    sequence.forEach { button ->
        val numbers = """\d+""".toRegex().findAll(button).map { it.value.toInt() }.toList()
        when (button[1]) {
            '*' -> {
                value *= numbers[0]
                if (value.toString().length > 4) value /= numbers[0]
            }
            '/' -> value = floor(value / numbers[0].toDouble()).toInt()
            'o' -> {
                val temp = value
                value = value.toString(8).toInt()
                if (value.toString().length > 4) value = temp
            }
            'b' -> {
                value = if (value > 9) {
                    value.toString().dropLast(1).toInt()
                } else {
                    0
                }
            }
            'n' -> {}
            else -> {
                if (button.contains("->")) {
                    if (numbers.size < 2) throw Error("Replace button doesn't have enough numbers. button=$button nums=$numbers")
                    value = value.toString().replace(numbers[0].toString(), numbers[1].toString()).toInt()
                }
                else if (value.toString().length < 4) {
                    value = "$value${numbers[0]}".toInt()
                }
            }
        }
    }

    if (value != 0) println("$sequence = $value")

    return value
}

val day05 = Puzzle(
    5,
    {
        val buttons = listOf("[null]") + getInput().trim().split(" ")
        println(buttons + "\n")

        (0..<buttons.size.toDouble().pow(3).toInt()).map { i ->
            val sequenceId = i.toString(buttons.size)
            val sequence = sequenceId.map { buttons[it.digitToInt()] }
            executeSequence(sequence)
        }.toSet().sum()
    },
    {
        val buttons = getInput().trim().split(" ")
        val starterButtons = buttons.filter { it.startsWith("[0->") || (it[1].isDigit() && !it.contains("->")) }
        println(starterButtons)

        val result = starterButtons.map { starterButton ->
            val combinations = buttons.size.toDouble().pow(buttons.size - 1).toInt()
            println("Testing combinations with $starterButton. Combinations: $combinations")
            (0..<combinations).map { i ->
                val sequenceId = i.toString(buttons.size)
                val sequence = listOf(starterButton) + sequenceId.map { buttons[it.digitToInt()] }
                executeSequence(sequence)
            }.toSet().sum()
        }.toSet().sum()

        if (result == 35332647) throw Error("Example value found!")
        else if (result >= 106386808) throw Error("Too high! $result")

        result
    }
)