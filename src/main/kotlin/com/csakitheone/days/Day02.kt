package com.csakitheone.days

import com.csakitheone.utils.Puzzle

fun String.removeFirstChar(character: Char) = this.toMutableList()
    .apply { removeAt(this.indexOf(character)) }
    .joinToString("")

val day02 = Puzzle(
    2,
    {
        val waypointOrder = "roygbvroygbv"
        val program = getInput()
        var currentWaypoint = 'r'
        program.sumOf { command ->
            val currentPos = waypointOrder.substringAfter(currentWaypoint)
            val nextPos = currentPos.substringAfter(command)
            currentWaypoint = command
            currentPos.length - nextPos.length
        }
    },
    {
        val waypointOrder = "roygbvroygbv"
        var program = getInput()
        var currentWaypoint = 'r'
        var distanceTravelled = 0
        while (program.isNotEmpty()) {
            val availableCommands = program.toSet()
            val bestCommand = availableCommands.maxBy { command ->
                val currentPos = waypointOrder.substringAfter(currentWaypoint)
                val nextPos = currentPos.substringAfter(command)
                currentPos.length - nextPos.length
            }
            val currentPos = waypointOrder.substringAfter(currentWaypoint)
            val nextPos = currentPos.substringAfter(bestCommand)
            currentWaypoint = bestCommand
            distanceTravelled += currentPos.length - nextPos.length
            program = program.removeFirstChar(bestCommand)
        }
        distanceTravelled
    },
)