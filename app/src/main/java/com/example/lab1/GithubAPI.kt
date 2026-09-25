package com.example.lab1

import com.example.lab1.data.UpdateFileRequest
import com.example.lab1.data.UpdateFileResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.PUT

interface GithubAPI {

    /*
        suspend keyword allows asynchronous logic. In this case, it is going to allow us to make an API call.

        @Path annotation helps us place custom variables in the placeholders within curly brackets:
            "Take the value of owner and put it where {owner} appears."

        @Query annotation helps us create query parameters. @Query("state") = "open" means: ...?state=open.
            "open" here is used as default value when a explicit value is not provided.

     */

    @GET("repos/{owner}/{repository}/pulls")
    suspend fun getOpenPullRequests(@Path("owner") owner:String, @Path("repository") repository:String, @Query("state") state:String = "open") : List<PullRequest>


    @GET("repos/{owner}/{repository}/issues/{issue_number}/comments")
    suspend fun getIssueComments(@Path("owner") owner:String, @Path("repository")repository: String, @Path("issue_number") issueNumber: Int) : List<IssueComment>

    @PATCH("repos/{owner}/{repository}/pulls/{pull_number}")
    suspend fun closePullRequest(@Path("owner") owner: String, @Path("repository") repository: String,@Path("pull_number") pullNumber: Int, @Body request: ClosePROutgoingRequest): PullRequest

    @GET("repos/{owner}/{repository}/contents/{path}")
    suspend fun getHouseConfig(@Path("owner") owner: String,@Path("repository") repository: String,@Path("path") path: String): GithubFileResponse

    @PUT("repos/{owner}/{repository}/contents/{path}")
    suspend fun updateHouseConfig(@Path("owner") owner: String,@Path("repository") repository: String,@Path("path") path: String, @Body request: UpdateFileRequest): UpdateFileResponse

}