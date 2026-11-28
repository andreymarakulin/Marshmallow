package ru.andmar.marshmallow.features.account.ui.signIn

import ru.andmar.marshmallow.features.account.domain.model.AuthDetails

data class SignInUiState(
    val authDetails: AuthDetails = AuthDetails(),
    val isAction: Boolean = false
)