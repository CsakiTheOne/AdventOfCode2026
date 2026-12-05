package com.csakitheone.utils

class Puzzle(
    val day: Int,
    val part1: Puzzle.() -> Int = { 0 },
    val part2: Puzzle.() -> Int = { 0 },
) {
    fun getInput(): String {
        return javaClass.classLoader.getResource("day${day.toString().padStart(2, '0')}.txt")?.readText() ?: ""
    }

    fun run() {
        println("Running day $day")
        val result1 = part1(this)
        if (result1 > 0) {
            println("Day $day part 1:\n$result1\n\n")
        }
        val result2 = part2(this)
        if (result2 > 0) {
            println("Day $day part 2:\n$result2\n\n")
        }
    }
}