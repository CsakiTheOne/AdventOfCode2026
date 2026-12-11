package com.csakitheone.days

import com.csakitheone.utils.Puzzle
import kotlin.math.abs
import kotlin.math.max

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

        // Untangle lights from outside towards the middle
        fun untangle(): MutableMap<Int, Coords> {
            val untangledLights = mutableMapOf<Int, Coords>()

            val randomCorner = lights.entries.filter { it.value.size == 2 }.random().key
            untangledLights[randomCorner] = Coords(0, 0)
            untangledLights[lights[randomCorner]!!.first()] = Coords(1, 0)
            untangledLights[lights[randomCorner]!!.last()] = Coords(0, 1)
            var currentLights = lights[randomCorner] ?: emptySet()
            var limit = 0

            while (untangledLights.size < lights.size && limit < 80) {
                val nextLights = mutableSetOf<Int>()
                currentLights.forEach { a ->
                    val ac = untangledLights[a]!!
                    currentLights.forEach { b ->
                        val bc = untangledLights[b]!!
                        val commonConnections = lights[a]!!.filter { lights[b]!!.contains(it) }.toSet()
                        if (commonConnections.size == 2) {
                            val foundLight = commonConnections.first { untangledLights.keys.contains(it) }
                            val tangledLight = buildSet {
                                addAll(commonConnections)
                                removeAll(untangledLights.keys)
                                remove(foundLight)
                            }.firstOrNull()

                            if (tangledLight != null) {
                                untangledLights[tangledLight] = Coords(max(ac.x, bc.x), max(ac.y, bc.y))
                                nextLights.add(tangledLight)
                            }

                            val leftoverA = buildSet {
                                addAll(lights[a]!!)
                                removeAll(commonConnections)
                                removeAll(untangledLights.keys)
                            }.firstOrNull()
                            if (leftoverA != null) {
                                untangledLights[leftoverA] =
                                    if (ac.x > bc.x) Coords(ac.x + 1, ac.y) else Coords(ac.x, ac.y + 1)
                                nextLights.add(leftoverA)
                            }
                            val leftoverB = buildSet {
                                addAll(lights[b]!!)
                                removeAll(commonConnections)
                                removeAll(untangledLights.keys)
                            }.firstOrNull()
                            if (leftoverB != null) {
                                untangledLights[leftoverB] =
                                    if (bc.x > ac.x) Coords(bc.x + 1, bc.y) else Coords(bc.x, bc.y + 1)
                                nextLights.add(leftoverB)
                            }
                        }
                    }
                }

                currentLights = buildSet {
                    clear()
                    addAll(nextLights)
                }
                limit++
            }

            return untangledLights
        }

        val grid = untangle()
        val w = grid.maxOf { it.value.x } + 1
        val h = grid.maxOf { it.value.y } + 1
        println("Grid size: $w,$h")

        val guideCoords = mapOf(
            1 to Coords(47, 30),
            2 to Coords(29, 59),
            3 to Coords(56, 35),
        )

        println(grid.filter { guideCoords.containsKey(it.key) })

        val guideDistance12 = guideCoords[1]!! - guideCoords[2]!!
        val guideDistance13 = guideCoords[1]!! - guideCoords[3]!!
        val guideDistance23 = guideCoords[2]!! - guideCoords[3]!!
        val gridDistance12 = grid[1]!! - grid[2]!!
        val gridDistance13 = grid[1]!! - grid[3]!!
        val gridDistance23 = grid[2]!! - grid[3]!!

        println("GUIDE:\n1-2: $guideDistance12\n1-3: $guideDistance13\n2-3: $guideDistance23\nGRID:\n1-2: $gridDistance12\n1-3: $gridDistance13\n2-3: $gridDistance23")
        if (guideDistance12 != gridDistance12) {
            println("ERROR: Distances don't match, scaling needed")
            run(runPart1 = false)
            return@Puzzle 0
        }

        val offset1 = guideCoords[1]!! - grid[1]!!
        val offset2 = guideCoords[2]!! - grid[2]!!

        println("Offset1: $offset1 Offset2: $offset2")

        if (offset1 != offset2) {
            println("ERROR: Offsets don't match, rotation needed")
            run(runPart1 = false)
            return@Puzzle 0
        }

        val finalAnswer = grid[2026]!! + offset1
        println("Coords of 2026: $finalAnswer")

        finalAnswer.toString().replace(",", "000").toInt()
    }
)