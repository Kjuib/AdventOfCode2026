package day02

import java.io.File

fun main() {
    val file = File("src/day02/input.txt")
    val content = file.readText().trim()
//    val content = "rybryb"

    val map = "roygbv"

    var currentNode = 'r'

    val nodesCounts = content.toCharArray().toTypedArray().groupingBy { it }.eachCount().toMutableMap()
    println(nodesCounts)

    var distance = 0
    while (nodesCounts.any()) {
        val distanceCheck = nodesCounts.mapValues { (key) ->
            val currentIndex = map.indexOf(currentNode)
            val index = map.indexOf(key)

            val steps = if (index > currentIndex) index - currentIndex else index - currentIndex + map.length

            steps
        }
//        println("distanceCheck = '${distanceCheck}'")

        val nodeMax = distanceCheck.maxBy { it.value }.key
        val nodeCount = nodesCounts[nodeMax]!!

        val currentIndex = map.indexOf(currentNode)
        val index = map.indexOf(nodeMax)
        val steps = if (index > currentIndex) index - currentIndex else index - currentIndex + map.length

        distance += steps + ((nodeCount - 1) * map.length)

        nodesCounts.remove(nodeMax)
        currentNode = nodeMax
//        println("distanceRun = '${distance}'")
    }

    println("distance = '${distance}'")
}