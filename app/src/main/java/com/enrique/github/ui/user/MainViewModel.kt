package com.enrique.github.ui.user

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class UserUiState {
    object Loading : UserUiState()
    data class Success(val user: User, val repos: List<Repo>) : UserUiState()
    data class Error(val message: String) : UserUiState()
}

class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<UserUiState>(UserUiState.Loading)
    val uiState: StateFlow<UserUiState> = _uiState

    private val gitHubService = GitHubService.create()

    fun fetchUser(user: String) {
        viewModelScope.launch {
            _uiState.value = UserUiState.Loading
            try {
                coroutineScope {
                    val userDeferred = async { gitHubService.getUser(user) }
                    val reposDeferred = async { gitHubService.getRepos(user) }
                    val fetchedUser = userDeferred.await()
                    val fetchedRepos = reposDeferred.await()
                    _uiState.value = UserUiState.Success(fetchedUser, fetchedRepos)
                }
            } catch (e: Exception) {
                _uiState.value = UserUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}
