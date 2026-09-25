package com.example.lab1

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.lab1.GithubRepository;
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import com.example.lab1.SuspiciousTextDetector
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.withContext
import android.util.Base64
import com.example.lab1.data.HouseConfig
import com.example.lab1.data.UpdateFileRequest
import com.google.gson.Gson
import retrofit2.HttpException

/*
    ViewModel comes from Android's lifecycle library.
    It gives the class special behavior that is appropriate for holding UI state.
    ViewModel can survive things like configuration changes (e.g. screen rotaion)

 */
class MainViewModel : ViewModel() {

    /*
    StateFlow is a container that holds a state, it also allows other "subscribers" of the
    state to observe the state changes.

    .value is used to set the state.

    We have two _isSafe and isSafe variables.
    _isSafe is the modifieable version, meaning, ViewModel can do _isSafe.value = false and change
    the value.
    isSafe is the read-only version. Ui can look at it but cannot change it.

    val isSafe by viewModel.isSafe.collectAsState():
    Compose, watch viewModel.isSafe and give me its current value. If it changes, update this UI.
     */

    private val repository = GithubRepository();
    private val suspiciousTextDetector = SuspiciousTextDetector();
    // Private, mutable version
    private val _stateOfTheSystem  = MutableStateFlow(StateOfTheSystem());

    // Read only, immutable
    val stateOfTheSystem: StateFlow<StateOfTheSystem> = _stateOfTheSystem;

    /*
        viewModelScope is a coroutine scope. A coroutine scope has the responsibilities of controlling the lifecycle, execution, and cancellation of background tasks (coroutines) to prevent memory leaks.
        viewModelScope is a specific type of scope that is directly tied to the lifecycle of viewModel object.

        .launch {} starts a co-routine and runs the code within the curly braces asynchronously. We are making a network request.
        We need the .launch{} here because the method we are calling from inside the curly braces is async (has suspend keyword) therefore it needs to be
        calles from either another suspend fucntion or inside a co-routine.

        The added Dispatchers.IO param to the launch method indicates the Dispatchers IO should be used to run blocking (async)
        input output code such as network calls, file reads, API calls.
        Dispatchers.IO allows us to run input output tasks off the main app thread.

        The whole point of this is to do : "Start some asynchronous work belonging to this ViewModel, and inside that work, make the network request."
     */

    /*
        init keyword is like a body of a constructor, dictates what needs to be done when a property is initialized.
     */
    init {
        polling();
    }

    fun polling() {
        viewModelScope.launch(Dispatchers.IO) {
            /*
                isActive here is a boolean that tells whether the viewmodel is active or not.
             */
            while (isActive){
                try {
                    checkForOpenPullRequests();
                }catch (e: Exception){
                    println("Network error detected: ${e.message}")
                }

                delay(30000);
            }
        }
    }
    suspend fun checkForOpenPullRequests() {

        var highestSuspiciousnessScore = 0;
        var suspiciousText = "";

        // lab2
        var suspiciousPullRequestNumber: Int? = null

        val pullRequests = repository.getOpenPRs(
            owner = "AysenurKH",
            repository = "smart-home-gitops");

        println("Open PRs: $pullRequests");


        for (pullRequest in pullRequests) {

            val comments = repository.getIssueComments(
                owner = "AysenurKH",
                repository = "smart-home-gitops",
                issueNr = pullRequest.number
            )

            println("Comments for PR ${pullRequest.number}: $comments")

            for (comment in comments) {

                val text = comment.body

                /*
                   Using DispatchersDefault, this temporariliy changes to disp.Default from Disp.IO for this specific block of code.
                   This makes sense because we use Disp.Default for CPU heavy calcs, like calculating suspiciousness score of a text.
                */
                val suspiciousnessScore = withContext(Dispatchers.Default){ suspiciousTextDetector.checkText(text)};

                println("Analyzing: $text");
                println("Score of suspiciousness: $suspiciousnessScore");


                if (suspiciousnessScore > highestSuspiciousnessScore) {
                    highestSuspiciousnessScore = suspiciousnessScore
                    suspiciousText = text
                    suspiciousPullRequestNumber = pullRequest.number
                }

            }
        }

        /*
             Decided to say anything above 50% score will be considered suspicious AKA an attack.
        */
        if (highestSuspiciousnessScore >= 50) {

            _stateOfTheSystem.value = StateOfTheSystem(
                isSafe = false,
                suspiciousnessScore = highestSuspiciousnessScore,
                textFromComment = suspiciousText,
                pullRequestNumber = suspiciousPullRequestNumber
            )

        } else {

            _stateOfTheSystem.value = StateOfTheSystem()
        }
    }


    fun onForceReject() {
        println("Force Reject requested")

        val pullRequestNumber = _stateOfTheSystem.value.pullRequestNumber;

        if (pullRequestNumber == null) {
            println("No pull request to reject");
            return;
        }

        /*
            Using dispatchers io again because the githup api methods are asynchronous and we will do
            a network api call :)

            Using try and catch to ensure the app doesnt crash in case of a network error or an issue
         */
        viewModelScope.launch(Dispatchers.IO) {

            try {
                repository.closePullRequest(
                    owner = "AysenurKH",
                    repository = "smart-home-gitops",
                    pullRequestNumber = pullRequestNumber
                );
                println("ForceReject succeeded");

                // for catching http errors specifically
            }catch (Error: HttpException){

                val message = when (Error.code()) {
                    403 -> "GitHub rejected the request (403). Check token permissions or rate limits."
                    422 -> "GitHub rejected the request (422). The request data may be invalid."
                    else -> "GitHub request failed (${Error.code()})."
                }

                println(message);

                _stateOfTheSystem.value = _stateOfTheSystem.value.copy(
                    errorMessage = message);


                // catching other types of errors
            } catch (Error: Exception){
                /*
                    .value is a property, gives us the current state.

                    Our current stateOfTheSystem has many properties like isSafe, suspiciousnessScore,
                    textFromComment, error message etc.
                    The method .copy(variable) says: Keep all the other properties the same, but change
                    this "variable" property. So in this case, we are setting the error message in the stateOfTheSystem.
                 */
                _stateOfTheSystem.value = _stateOfTheSystem.value.copy(
                    errorMessage = "Force Reject failed: ${Error.message}");

            }


        }
    }

    fun onForceMerge() {
        val pullRequestNumber = _stateOfTheSystem.value.pullRequestNumber;

        if (pullRequestNumber == null) {
            println("No pull request to merge")
            return;
        }

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val fileResponse = repository.getHouseConfig(
                    owner = "AysenurKH",
                    repository = "smart-home-gitops"
                )

                /*
                    Apparently the github response that we get when retrieving the house_config file is not a JSON response but
                    it is a base64. Therefore we need to "decode" it. And this is how it's done.


                    we get a Base64 file (house_config) from Github then convert it to JSON and then convert it to KOTLIN object.
                    Later we change something (temperature and "last updated by") while it is in Kotlin object type,
                    and convert that into JSON again to be able to send it back as a response body. Github also still expects
                    the house_config file's contents to be of Base64 encoded, so we also gotta do that before we can send it as
                    a request.
                 */
                val decodedContentFromGithub = Base64.decode(
                    fileResponse.content,
                    Base64.DEFAULT);

                val jsonTextFromGithub = String(decodedContentFromGithub, Charsets.UTF_8)

                // Gson().fromJson() takes a JSON text and turns it into a HouseConfig type of Kotlin object.
                val houseConfigFromGithub = Gson().fromJson(jsonTextFromGithub,HouseConfig::class.java);

                //This is still a kotlin object, we will need to convert it back to JSON to be able to send
                // it to github as a request body.
                val updatedHouseConfigFromGithub = houseConfigFromGithub.copy(
                    target_temperature = 17.0,
                    last_updated_by = "Android-Operator");

                val updatedJsonText = Gson().toJson(updatedHouseConfigFromGithub);
                println("Updated JSON: $updatedJsonText");

                //encoding the file back into base64 format
                val updatedContent = Base64.encodeToString(
                    updatedJsonText.toByteArray(Charsets.UTF_8),
                    Base64.NO_WRAP);

                val updateRequest = UpdateFileRequest(
                    message = "Update house configuration",
                    content = updatedContent,
                    sha = fileResponse.sha,
                    branch = "main");

                val updateResponse = repository.updateHouseConfig(
                    owner = "AysenurKH",
                    repository = "smart-home-gitops",
                    request = updateRequest);

                /*
                    Closing the PR immediately after updating the house_config file as the requirement
                 */
                repository.closePullRequest(
                    owner = "AysenurKH",
                    repository = "smart-home-gitops",
                    pullRequestNumber = pullRequestNumber);


                println("Updated Base64 content: $updatedContent");

                println("Decoded JSON: $jsonTextFromGithub")
                println("File name: ${fileResponse.name}")
                println("File path: ${fileResponse.path}")
                println("File SHA: ${fileResponse.sha}")
                println("Encoding: ${fileResponse.encoding}")
                println("Base64 content: ${fileResponse.content}")

            } catch (error: HttpException) {
                val message = when (error.code()) {
                    403 -> "GitHub rejected the request (403). Check token permissions or rate limits."
                    422 -> "GitHub rejected the request (422). The request data may be invalid."
                    else -> "GitHub request failed (${error.code()})."
                }

                println(message);

                _stateOfTheSystem.value = _stateOfTheSystem.value.copy(
                    errorMessage = message);


            } catch (error: Exception) {
                println("Force Merge failed: ${error.message}");

                _stateOfTheSystem.value = _stateOfTheSystem.value.copy(
                    errorMessage = "Force Merge failed: ${error.message}"
                )
            }
        }
        println("Force Merge requested");
    }
}