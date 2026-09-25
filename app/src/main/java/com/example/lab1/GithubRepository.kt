package com.example.lab1
import com.example.lab1.data.UpdateFileRequest
import com.example.lab1.data.UpdateFileResponse

/*
    The whole ppoint of adding this class is to ensure MVVC design...
    We add this to make sure ViewModelClass does not do API calls.
    We separate the logic: ViewModel -> Repository -> GithubAPI
 */
class GithubRepository {

    /*
        by doing service.api; we access the api variable in the service and put it here in this file.
        a way to "move" that variable here.
     */
    private val githubAPI = GithubAPIService.api;

    /*
        This method also needs the "suspend" keyword because the method it calls is async.
     */
    suspend fun getOpenPRs (owner: String, repository : String) : List<PullRequest> {
        return githubAPI.getOpenPullRequests(owner,repository);
    }

    suspend fun getIssueComments(owner:String, repository: String, issueNr: Int) : List<IssueComment> {
        return githubAPI.getIssueComments(owner,repository,issueNr);
    }

    suspend fun closePullRequest(owner: String, repository: String, pullRequestNumber: Int) : PullRequest {
        return githubAPI.closePullRequest(owner, repository, pullRequestNumber, ClosePROutgoingRequest(state = "closed"))
    }

    suspend fun getHouseConfig(owner: String,repository: String): GithubFileResponse {
        return githubAPI.getHouseConfig(owner,repository,"house_config.json");
    }

    suspend fun updateHouseConfig(owner: String,repository: String,request: UpdateFileRequest): UpdateFileResponse {
        return githubAPI.updateHouseConfig(owner,repository,"house_config.json",request);
    }

}