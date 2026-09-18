package com.example.lab1

data class IssueComment(

    /*
        Called "body" because the github API will return a JSON with "body" field.
     */
    val body:String
)
