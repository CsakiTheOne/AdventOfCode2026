package com.csakitheone.days

import com.csakitheone.utils.Puzzle
import kotlin.math.pow

const val colors = "roygbv"

fun isValidPattern(barcode: String, pattern: String): Boolean {
    if (pattern.isEmpty()) return false
    return (0..pattern.length).any { offset ->
        barcode.indices.all { i ->
            barcode[i] == '?' || barcode[i] == pattern[(i + offset) % pattern.length]
        }
    }
}

val day04 = Puzzle(
    4,
    {
        val barcodes = getInput().lines()
        val result = barcodes.sumOf { barcode ->
            val chars = barcode.toCharArray().toSet().filter { it in colors }
            if (chars.size < 2) return@sumOf 1
            println("b=$barcode")
            var patternLength = 1
            repeat(chars.size.toDouble().pow(barcode.length).toInt()) {
                val patternId = it.toString(chars.size)
                val pattern = patternId.reversed().map { n -> chars[n.digitToInt()] }.joinToString("")
                if (pattern.length != patternLength) {
                    patternLength = pattern.length
                    println()
                }
                print("$pattern\t")
                if (isValidPattern(barcode, pattern)) {
                    println("Pattern found!")
                    return@sumOf pattern.length
                }
            }
            println("Pattern not found!")
            barcode.length
        }
        if (result != 8119) throw Error("Part 1 broken!")
        result
    },
    {
        val barcode = getInput().replace("""[\n\r]""".toRegex(), "")
        val barcodeRepeating = barcode + barcode
        println("Barcode length: ${barcode.length}")

        barcode.indices.forEach { patternLengthMinusOne ->
            val patternLength = patternLengthMinusOne + 1
            var pattern = ""
            repeat(patternLength) {
                var charOffset = 0
                while (it + charOffset < barcode.length && barcodeRepeating[it + charOffset] == '?') {
                    charOffset += patternLength
                }
                pattern += barcodeRepeating[it + charOffset]
            }
            if (isValidPattern(barcode, pattern)) {
                println("Pattern found!")
                return@Puzzle pattern.length
            }
            if (patternLengthMinusOne % 10_000 == 0) println("Tested $patternLengthMinusOne patterns")
        }

        println("Pattern not found!")
        barcode.length
    }
)