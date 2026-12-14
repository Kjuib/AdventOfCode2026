package day03

import java.io.File

fun main() {
//    val file = File("src/day03/test.txt")
    val file = File("src/day03/input.txt")
    val content = file.readText().trim()
    val grid = content.split('\n').map { it.toCharArray().toList() }

    var count = 0
    for ((y, row) in grid.withIndex()) {
        for ((x, ch) in row.withIndex()) {
            if (ch == '#') {
                val left = (row.size - x) - 1

                for (i in 1..left) {
                    if (row[x + i] == '#'
                        && grid.getOrNull(y + i)?.getOrNull(x) == '#'
                        && grid.getOrNull(y + i)?.getOrNull(x + i) == '#') {
//                        println("FOUND!!! x=$x, y=$y")
                        count++
                    }
                }
            }
        }
    }

    println("count = '${count}'")
}