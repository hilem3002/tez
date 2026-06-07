package com.example.tez.util

class MathUtils {

    companion object {

        fun getAverage(numbers: List<Double>): Double {
            val total = numbers.sum()
            val result = total / numbers.size
            return result
        }

    }

}