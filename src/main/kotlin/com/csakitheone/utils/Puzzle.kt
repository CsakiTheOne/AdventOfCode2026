package com.csakitheone.utils

import kotlin.system.measureTimeMillis

class Puzzle(
    val day: Int,
    val part1: Puzzle.() -> Int = { 0 },
    val part2: Puzzle.() -> Int = { 0 },
) {
    fun getInput(): String {
        return javaClass.classLoader.getResource("day${day.toString().padStart(2, '0')}.txt")?.readText() ?: ""
    }

    fun run(
        runPart1: Boolean = true,
        runPart2: Boolean = true,
    ) {
        println("Running day $day")
        if (runPart1) {
            var result1 = 0
            val time1 = measureTimeMillis {
                result1 = part1(this)
            }
            if (result1 > 0) {
                println("Day $day part 1 finished in ${time1}ms:\n$result1\n")
            }
        }
        if (runPart2) {
            var result2 = 0
            val time2 = measureTimeMillis {
                result2 = part2(this)
            }
            if (result2 > 0) {
                println("Day $day part 2 finished in ${time2}ms:\n$result2\n")
            }
        }
    }
}