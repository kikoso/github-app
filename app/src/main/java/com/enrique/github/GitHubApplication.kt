package com.enrique.github

import android.app.Application
import com.enrique.github.ui.user.AppDatabase
import com.enrique.github.ui.user.GitHubRepository
import com.enrique.github.ui.user.GitHubService

class GitHubApplication : Application() {
    private val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { 
        GitHubRepository(
            GitHubService.create(),
            database.userDao(),
            database.repoDao()
        ) 
    }
}
