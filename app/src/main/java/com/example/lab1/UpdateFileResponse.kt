package com.example.lab1.data

/*
    This class represents the response body we get back after sending a PUT request to github for changing
    the house_config file. Github response shows what was changed.
    The response we get back looks something like this:
    {
    "content": {
        "name": "house_config.json",
        "path": "house_config.json",
        "sha": "abc123"
    },
    "commit": {
        "sha": "7f82a",
        "message": "Update house configuration"
    }
}

so we try to represent that in a kotlin class.
 */
data class UpdateFileResponse(
    //this is about house_config file
    val content: UpdatedFileContent?,
    //when we use github api to update a file github automatically creates a commit with those updates, this represents that
    val commit: UpdatedCommit?)

data class UpdatedFileContent(
    val name: String,
    val path: String,
    val sha: String)

data class UpdatedCommit(
    val sha: String,
    val message: String)