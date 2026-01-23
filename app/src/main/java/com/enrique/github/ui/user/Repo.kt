package com.enrique.github.ui.user

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

@Serializable
@Entity(tableName = "repos")
data class Repo(
    @PrimaryKey val id: Int,
    val name: String,
    val description: String? = null,
    @Transient val ownerLogin: String = "" // Transient for API, but used in Room
)
