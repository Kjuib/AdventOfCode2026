package day01

import java.io.File

fun main() {
//    val file = File("src/day01/test.txt")
    val file = File("src/day01/input.txt")
    val content = file.readText().trim()
    val lines = content.split("\n")

    val counts = lines.fold(mutableMapOf<String, Int>()) { acc, line ->
        acc[line] = (acc[line] ?: 0) + 1
        acc
    }

    val sorted = counts.toList().sortedByDescending { (_, count) -> count }

    val top3 = sorted.subList(0, 3)

    val total = top3.fold(1) { acc, value -> acc * value.first.toInt() }

    println(total)
}