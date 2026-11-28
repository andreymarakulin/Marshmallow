package ru.andmar.marshmallow.features.account.domain.model

data class UserDetails(
    val uid: String = "",
    val name: String = "Anonimus",
    val email: String = ""
)
