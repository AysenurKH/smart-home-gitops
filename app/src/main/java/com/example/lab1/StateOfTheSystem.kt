package com.example.lab1

data class StateOfTheSystem(
    val isSafe : Boolean = true,
    val suspiciousnessScore : Int = 0,
    val textFromComment : String = "",
    // Int? allows the value to be null. like when we don't have an open PR
    val pullRequestNumber: Int?= null,
    //To be able to implement the snackbar,the pop up message in the app about possible errors.
    val errorMessage: String? = null
)
