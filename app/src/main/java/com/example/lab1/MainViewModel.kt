package com.example.lab1

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.lab1.GithubRepository;
import kotlinx.coroutines.launch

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
    private val _isSafe = MutableStateFlow(true);

    val isSafe : StateFlow<Boolean> = _isSafe;

    fun toggleState() {
        _isSafe.value = !_isSafe.value
    }

    // ???????????????
    fun checkForOpenPullRequests(){
        viewModelScope.launch {
            val pullRequests = repository.getOpenPRs("AysenurKH", "smart-home-gitops")
            println("Open PRS: $pullRequests")
        }
    }

}