package com.example.lab1.data

/*
    Represents what github returns us when asked about the houseconfig file in the repository.
    "sha" is used to confirm the file's version.
 */
data class GitHubFileResponse(
    val name: String,
    val path: String,
    val sha: String,
    val content: String,
    val encoding: String
)