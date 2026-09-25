package com.example.lab1.data

/*
    Represends what we send to github with PUT request
 */
data class UpdateFileRequest(
    val message: String,
    val content: String,
    val sha: String,
    val branch: String
)