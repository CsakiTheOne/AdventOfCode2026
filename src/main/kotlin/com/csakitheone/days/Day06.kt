package com.csakitheone.days

import com.csakitheone.utils.Puzzle
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

val day06 = Puzzle(
    6,
    {
        val instructions = getInput().lines()

        val lights = mutableMapOf<Int, Set<Int>>()

        instructions.forEach { instruction ->
            val id = instruction.substringBefore("-").toInt()
            val connections = instruction.substringAfter("-").split(",").map { it.toInt() }

            lights[id] = lights.getOrDefault(id, emptySet()) + connections
            connections.forEach { c ->
                lights[c] = lights.getOrDefault(c, emptySet()) + id
            }
        }

        fun removeOutline(): Pair<Int, Int> {
            val corners = lights.entries.filter { it.value.size == 2 }
            if (corners.size != 4) throw Exception("Data has ${corners.size} corners")
            val randomCorner = corners.random().key

            var prevId = randomCorner
            var currentId = lights[randomCorner]!!.first()
            val sideLengths = mutableListOf(2)

            val outlineIds = mutableSetOf(randomCorner, currentId)

            while (currentId != randomCorner) {
                val nextLight = lights[currentId]!!.first { potentialNext ->
                    prevId != potentialNext && lights[potentialNext]!!.size != 4
                }
                if (lights[nextLight]!!.size == 2) sideLengths.add(0)
                sideLengths[sideLengths.lastIndex]++

                outlineIds.add(nextLight)
                prevId = currentId
                currentId = nextLight
            }

            val newSize = sideLengths.first() - 2

            outlineIds.forEach { id ->
                lights.forEach { entry ->
                    lights[entry.key] = lights[entry.key]!!.minus(id)
                }
                lights.remove(id)
            }

            return Pair(newSize, lights.entries.first().key)
        }

        var removeOutlineResult: Pair<Int, Int>
        do {
            removeOutlineResult = removeOutline()
        } while (removeOutlineResult.first > 1)

        removeOutlineResult.second
    },
    {
        val instructions = getInput().lines()

        val lights = mutableMapOf<Int, Set<Int>>()

        instructions.forEach { instruction ->
            val id = instruction.substringBefore("-").toInt()
            val connections = instruction.substringAfter("-").split(",").map { it.toInt() }

            lights[id] = lights.getOrDefault(id, emptySet()) + connections
            connections.forEach { c ->
                lights[c] = lights.getOrDefault(c, emptySet()) + id
            }
        }

        fun Int.connections() = lights[this] ?: emptySet()

        data class Coords(
            val x: Int,
            val y: Int,
        ) {
            fun distanceTo(other: Coords) = abs(x - other.x) + abs(y - other.y)
            operator fun plus(other: Coords) = Coords(x + other.x, y + other.y)
            operator fun minus(other: Coords) = Coords(x - other.x, y - other.y)
            override fun equals(other: Any?) = other is Coords && other.x == this.x && other.y == this.y
            override fun toString() = "$x,$y"
        }

        val grid = mutableListOf<MutableList<Int>>()

        fun renderGrid() {
            (30..59).reversed().forEach { y ->
                (29..56).forEach { x ->
                    print("${grid.getOrNull(x)?.getOrNull(y) ?: '.'} ")
                }
                println()
            }
        }

        fun set(coords: Coords, id: Int) {
            while (coords.x >= grid.size) grid.add(mutableListOf())
            while (coords.y >= grid[coords.x].size) grid[coords.x].add(0)
            grid[coords.x][coords.y] = id
        }

        val triCoords = mapOf(
            1 to Coords(47, 30),
            2 to Coords(29, 59),
            3 to Coords(56, 35),
        )

        triCoords.forEach { (i, coords) -> set(coords, i) }
        renderGrid()

        val target = 2026
        val distances = mutableMapOf<Int, Int>() // id, steps
        var steps = 0
        val visitedLights = mutableSetOf<Int>()
        val currentStepLights = mutableSetOf(target)

        while (distances.size < triCoords.size && steps < 200) {
            steps++
            val newConnections = currentStepLights.flatMap { it.connections() }.toSet() - visitedLights
            visitedLights.addAll(currentStepLights)
            currentStepLights.clear()
            currentStepLights.addAll(newConnections)
            println("Step $steps: $newConnections")
            if (triCoords.keys.any { newConnections.contains(it) }) {
                println("Found triangulator(s)!")
                triCoords.forEach { (key, coords) ->
                    if (newConnections.contains(key)) distances[key] = steps
                }
            }
        }

        println("Distances: $distances")

        0
    }
)