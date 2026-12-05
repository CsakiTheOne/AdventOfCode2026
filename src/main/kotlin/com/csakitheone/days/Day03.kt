package com.csakitheone.days

import com.csakitheone.utils.Puzzle
import kotlin.math.min

const val TREE = '#'

fun isAllTrees(mapString: String, positions: List<Int>): Boolean {
    if (positions.isEmpty()) return false
    //println("\t\t$positions")
    return positions.all { pos -> pos in mapString.indices && mapString[pos] == TREE }
}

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
                if (isAllTrees(
                        mapFlat,
                        listOf(
                            treeIndex + squareSize,
                            treeIndex + squareSize * mapSize.first,
                            treeIndex + squareSize * (mapSize.first + 1)
                        )
                    )
                ) {
                    println("Square found! i=$treeIndex x=$treeX y=$treeY s=$squareSize")
                    squares++
                }
            }
        }

        squares
    },
    {
        val map = getInput()
        val mapSize = Pair(map.lines().first().length, map.lines().size)
        val mapFlat = map.replace("""[\n\r]""".toRegex(), "").trim()

        val checkedPositions = mutableSetOf<List<Int>>()

        var squares = 0

        for (i in mapFlat.indices) {
            //println("i=$i")
            val treeX = i % mapSize.first
            val treeY = i / mapSize.second
            val maxSize = min(mapSize.first - treeX - 1, mapSize.second - treeY - 1)
            for (squareSize in 1..maxSize) {
                //println("\ts=$squareSize")
                for (rotation in 0..<squareSize) {
                    val positions = listOf(
                        i + rotation, // TOP LEFT
                        i + squareSize + mapSize.first * rotation, // TOP RIGHT
                        i + squareSize * mapSize.first - mapSize.first * rotation, // BOTTOM LEFT
                        i + squareSize * (mapSize.first + 1) - rotation // BOTTOM RIGHT
                    )
                    if (!checkedPositions.contains(positions.sorted()) && isAllTrees(mapFlat, positions)) {
                        println("\t\tSquare found! i=$i s=$squareSize r=$rotation")
                        squares++
                    }
                    checkedPositions += positions
                }
            }
        }

        squares
    }
)