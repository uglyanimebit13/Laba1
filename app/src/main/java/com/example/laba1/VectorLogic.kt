package com.example.laba1

import kotlin.random.Random
class VectorLogic {
    fun generateVector(size: Int): List<Int> {
        return List(size) { Random.nextInt(1, 11) }
    }
    fun calculateDotProduct(vectorA: List<Int>, vectorB: List<Int>): Int {
        return vectorA.zip(vectorB).sumOf { (a, b) -> a * b }
    }
}