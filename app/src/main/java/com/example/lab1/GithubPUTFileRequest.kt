package com.example.lab1

data class GithubPUTFileRequest(
    val message: String,
    val content: String,
    val sha: String,
    val branch: String
)
