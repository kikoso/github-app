package com.enrique.github.ui.user

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: Int,
    val login: String,
    @SerialName("avatar_url")
    val avatarUrl: String,
    val name: String?,
    val company: String?,
    val location: String?
)
