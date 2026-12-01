package com.csakitheone.days

import com.csakitheone.utils.Puzzle

val day01 = Puzzle(
    1,
    {
        val ids = getInput().lines().map { it.toInt() }
        val occurrences = mutableMapOf<Int, Int>()
        ids.forEach { id ->
            occurrences[id] = occurrences.getOrDefault(id, 0) + 1
        }
        val sorted = occurrences.toList().sortedByDescending { (_, value) -> value }
        sorted[0].first * sorted[1].first * sorted[2].first
    },
    {
        val ids = getInput().lines().map { it.toInt() }
        val occurrences = mutableMapOf<Int, Int>()
        ids.forEach { id ->
            occurrences[id] = occurrences.getOrDefault(id, 0) + 1
        }
        val sorted = occurrences.toList().sortedBy { (_, value) -> value }
        sorted[0].first * sorted[1].first * sorted[2].first
    }
)