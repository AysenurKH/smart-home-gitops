package com.example.lab1

/*
    Documentation on data classes:
        We frequently create a class to do nothing but hold data.
        In such a class some standard functionality is often mechanically derivable from the data.
        In Kotlin, this is called a data class and is marked as data.

        It has boilerplate code automatically built in, it is used specificly for holding data (reminds me a bit of records in Java).
        It has built-in methods like .toString(), .hashCode(), and .equals()
 */
data class PullRequest(

    val number : Int
)
