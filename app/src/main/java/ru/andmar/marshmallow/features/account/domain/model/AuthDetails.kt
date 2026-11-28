package ru.andmar.marshmallow.features.account.domain.model

data class AuthDetails(
    val email: String = "",
    val password: String = ""
)

fun isAuthAction(authDetails: AuthDetails): Boolean {
    return with(authDetails) {
        email.isNotBlank() && password.isNotBlank()
    }
}