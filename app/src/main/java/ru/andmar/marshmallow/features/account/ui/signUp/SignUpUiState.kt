package ru.andmar.marshmallow.features.account.ui.signUp

import ru.andmar.marshmallow.features.account.domain.model.AuthDetails
import ru.andmar.marshmallow.features.account.domain.model.UserDetails

data class SignUpUiState(
    val authDetails: AuthDetails = AuthDetails(),
    val userDetails: UserDetails = UserDetails(),
    val isAction: Boolean = false
)