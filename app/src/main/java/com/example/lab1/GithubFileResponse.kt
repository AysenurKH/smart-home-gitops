package com.example.lab1

/*
This class represents what we get back from GitHub gives us when we GET the existing house_config.json.
 */
data class GithubFileResponse(
    val name: String,
    val path: String,
    val sha: String,
    val content: String,
    val encoding: String
)
