package com.example.lab1

import retrofit2.http.GET

interface GithubAPI {

    /*
        suspend keyword allows asynchronous logic. In this case, it is going to allow us to make an API call.
     */
    @GET("repos/{owner}/{repository}/pulls")
    suspend fun getOpenPullRequests()

}