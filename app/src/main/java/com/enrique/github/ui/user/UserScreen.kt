package com.enrique.github.ui.user

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage

import androidx.compose.ui.platform.LocalContext
import com.enrique.github.GitHubApplication

@Composable
fun UserScreen() {
    val context = LocalContext.current
    val repository = (context.applicationContext as GitHubApplication).repository
    val viewModel: MainViewModel = viewModel(factory = object : androidx.lifecycle.ViewModelProvider.Factory {
        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(repository) as T
        }
    })
    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (val state = uiState) {
            is UserUiState.Loading -> {
                CircularProgressIndicator()
                viewModel.fetchUser("kikoso")
            }

            is UserUiState.Success -> UserProfile(user = state.user, repos = state.repos)
            is UserUiState.Error -> Text(text = "Error: ${state.message}")
        }
    }
}

@Composable
fun UserProfile(user: User, repos: List<Repo>) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.padding(16.dp)
    ) {
        AsyncImage(
            model = user.avatarUrl,
            contentDescription = "User Avatar",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )
        Text(text = user.name ?: "", modifier = Modifier.padding(top = 8.dp))
        Text(text = user.login)
        Text(text = user.company ?: "")
        Text(text = user.location ?: "")

        LazyColumn {
            items(repos) { repo ->
                RepoItem(repo)
            }
        }
    }
}

@Composable
fun RepoItem(repo: Repo) {
    Column(modifier = Modifier.padding(8.dp)) {
        Text(text = repo.name, fontWeight = FontWeight.Bold)
        Text(text = repo.description ?: "")
    }
}
