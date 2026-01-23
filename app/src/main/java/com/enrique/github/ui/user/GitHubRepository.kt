package com.enrique.github.ui.user

class GitHubRepository(
    private val api: GitHubService,
    private val userDao: UserDao,
    private val repoDao: RepoDao
) {
    suspend fun getUser(username: String): User {
        return try {
            val networkUser = api.getUser(username)
            userDao.insertUser(networkUser)
            networkUser
        } catch (e: Exception) {
            userDao.getUserByLogin(username) ?: throw e
        }
    }

    suspend fun getRepos(username: String): List<Repo> {
        return try {
            val networkRepos = api.getRepos(username).map { it.copy(ownerLogin = username) }
            repoDao.updateReposForUser(username, networkRepos)
            networkRepos
        } catch (e: Exception) {
            val cachedRepos = repoDao.getReposForUser(username)
            cachedRepos.ifEmpty { throw e }
        }
    }
}
