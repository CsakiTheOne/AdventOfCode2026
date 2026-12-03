package com.csakitheone.days

import com.csakitheone.utils.Puzzle
import kotlin.math.min

const val TREE = '#'
const val GROUND = '.'

val day03 = Puzzle(
    3,
    {
        val map = getInput()
        val mapSize = Pair(map.lines().first().length, map.lines().size)
        val mapFlat = map.replace("""[\n\r]""".toRegex(), "").trim()

        var i = 0
        var squares = 0

        while (i < mapFlat.lastIndex && mapFlat.drop(i).contains(TREE)) {
            val treeIndex = mapFlat.indexOf(TREE, i)
            if (treeIndex == -1) break
            i = treeIndex + 1
            val treeX = treeIndex % mapSize.first
            val treeY = treeIndex / mapSize.second
            val maxSize = min(mapSize.first - treeX - 1, mapSize.second - treeY - 1)
            for (squareSize in 1..maxSize) {
                if (mapFlat[treeIndex + squareSize] == TREE && mapFlat[treeIndex + squareSize * mapSize.first] == TREE && mapFlat[treeIndex + squareSize * (mapSize.second + 1)] == TREE) {
                    println("Square found! i=$treeIndex x=$treeX y=$treeY s=$squareSize")
                    squares++
                }
            }
        }

        squares
    },
)