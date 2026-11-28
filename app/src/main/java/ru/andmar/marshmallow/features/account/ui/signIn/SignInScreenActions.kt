package ru.andmar.marshmallow.features.account.ui.signIn

import ru.andmar.marshmallow.features.account.domain.model.AuthDetails

sealed interface SignInScreenActions {
    data class UpdateAuthDetails(val authDetails: AuthDetails): SignInScreenActions
    object SignIn: SignInScreenActions
}