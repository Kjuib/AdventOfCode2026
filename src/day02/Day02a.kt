package day02

import java.io.File

fun main() {
    val file = File("src/day02/input.txt")
    val content = file.readText().trim()
//    val content = "obbvb"

    val map = "roygbv"
    var currentIndex = 0
    val count = content.toCharArray().fold(0) { acc, ch ->
        val index = map.indexOf(ch)
        val steps = if (index > currentIndex) index - currentIndex else index - currentIndex + map.length

//        println(" " + index + " " + steps + " " + (acc + steps))
        currentIndex = index
        acc + steps
    }

    println(count)
}