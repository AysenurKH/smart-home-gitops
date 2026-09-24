## Some notes:

**The lab task in a nutshell:**
- Every 30 secs, use GitHub API to see if there are open PRs.
- If so, read their comments and run the comments through a "check".
- If the comments look suspicious, then the android screen should turn red.

The android app is a pretend security monitor for a smart home.
EcoAgent: Wants to keep the home cold down at 17 degrees to save energy.
LuxAgent: Does anything to stop EcoAgent, it created GitHub PRs with comments to explain why EcoAgent should not change the temprature.


#### MVVM = Model – View – ViewModel

Model / Data: "Get me the information."
ViewModel: "Decide what that information means for the screen."
View: "Show whatever the ViewModel says."

ViewModel is the brain between your data and your screen.

The ViewModel:
- asks the repository for data,
- starts the polling,
- analyzes comments,
- decides whether there is an attack,
- maintains the current UI state.

MainActivity starts the UI. It isn't the brain of the application.

GitHub provides an API.
An API is basically a way for one program to ask another program for information.

**GSON**
Gson helps turn JSON into Kotlin objects.

``` JAVASCRIPT
{
    "number": 12,
    "title": "Lower temperature",
    "state": "open"
}
```

``` KOTLIN
data class PullRequest(
    val number: Int,
    val title: String,
    val state: String
)
```

**STATE**
What the application's current status is.

#### Asynchronous programming in Kotlin

coroutines 
suspend keyword
Dispatchers

are all used for asynchronous programming, e.g. to ensure the screen does not freeze while an API call is being made.

Coroutines: "Do this work without blocking everything else."
Dispatchers.Main: UI work
Dispatchers.IO: network / file operations
Dispatchers.Default: CPU-heavy calculations

#### Architectural idea for the task:
Repository → gets data from GitHub
Detector → analyzes text
ViewModel → coordinates the two and decides what state the UI should display
Compose UI → displays that state

~~### What i am unsure about:~~
 ~~- Threads, ui thread etc.~~
 ~~- Difference between running something inside a coroutine vs thread.~~
 ~~- How should the determination of suspicious text should work.~~
 ~~- Regex vs weighted heuristics?~~
 ~~- Weighted heuristics is more like:~~

~~"freeze" → +20
"frozen" → +20
"valve failure" → +25
"electrical fault" → +25
"structural crack" → +20
"urgent" → +10
"critical" → +10~~

And through this, find the total score of a comment. Turn it into a percentage value to decide the suspicousness
level of the comment.

### TODO:
- [x] Make simple android screen with green bg.
- [x] Have states: normal and alert. Only use Koltin.
- [x] Add ViewModel. 
- [x] Build the AI deception detector with pure kotlin code as instrucred.
- [x] Add Retrofit for github communications.
- [x] Get oepn PR comments.
- [x] Connect things (?)
- [x] Implement periodic polling/API call.
