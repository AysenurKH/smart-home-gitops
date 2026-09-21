package com.example.lab1

data class StateOfTheSystem(
    val isSafe : Boolean = true,
    val suspiciousnessScore : Int = 0,
    val textFromComment : String = ""
)
