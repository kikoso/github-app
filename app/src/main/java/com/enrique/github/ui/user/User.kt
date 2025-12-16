package com.enrique.github.ui.user

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: Int,
    val login: String,
    @SerialName("avatar_url") val avatarUrl: String,
    val name: String?,
    val company: String?,
    val location: String?
)
