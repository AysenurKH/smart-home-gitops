package com.example.lab1.data

/*
    Represents what we send to github with our PUT request body.
    "sha" is used to confirm the file's version.
 */
data class UpdateFileRequest(
    val name: String,
    val path: String,
    val sha: String,
    val content: String,
    val encoding: String
)