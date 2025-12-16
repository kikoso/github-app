package com.enrique.github.ui.user

import kotlinx.serialization.Serializable

@Serializable
data class Repo(
    val name: String,
    val description: String? = null
)
