package com.enrique.github.ui.user

import androidx.room.*

@Dao
interface RepoDao {
    @Query("SELECT * FROM repos WHERE ownerLogin = :ownerLogin")
    suspend fun getReposForUser(ownerLogin: String): List<Repo>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRepos(repos: List<Repo>)

    @Query("DELETE FROM repos WHERE ownerLogin = :ownerLogin")
    suspend fun deleteReposForUser(ownerLogin: String)

    @Transaction
    suspend fun updateReposForUser(ownerLogin: String, repos: List<Repo>) {
        deleteReposForUser(ownerLogin)
        insertRepos(repos)
    }
}
