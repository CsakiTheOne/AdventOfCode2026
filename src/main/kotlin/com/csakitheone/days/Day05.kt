package com.csakitheone.days

import com.csakitheone.utils.Puzzle
import kotlin.math.floor
import kotlin.math.pow

fun executeSequence(sequence: List<String>, startingValue: Int = 0): Int {
    if (sequence.isEmpty() || sequence.first().isEmpty()) return 0

    var value = startingValue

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
                } else if (value.toString().length < 4) {
                    value = "$value${numbers[0]}".toInt()
                }
            }
        }
    }

    //if (value != 0) println("$sequence = $value")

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
        println("Starter buttons: $starterButtons")

        data class Node(
            val parentValue: Int,
            val parentButton: String,
            val value: Int,
        ) {
            override fun equals(other: Any?): Boolean {
                if (other !is Node) return false
                return value == other.value
            }

            override fun toString(): String {
                return value.toString()
            }

            override fun hashCode(): Int {
                var result = parentValue
                result = 31 * result + value
                result = 31 * result + parentButton.hashCode()
                return result
            }
        }

        val nodes: MutableSet<Node> = starterButtons.map { button ->
            Node(0, button, executeSequence(listOf(button)))
        }.toMutableSet()

        println("Starting nodes: $nodes")

        var round = 1

        while (true) {
            val newNodes = nodes.flatMap { node ->
                buttons.map { button ->
                    Node(
                        node.value,
                        button,
                        executeSequence(listOf(button), node.value),
                    )
                }
            }
            if (newNodes.all { nodes.contains(it) }) {
                break
            }
            nodes.addAll(newNodes)
            println("Round $round: ${newNodes.size} nodes added")
            round++
        }

        nodes.map { it.value }.toSet().sum()
    }
)