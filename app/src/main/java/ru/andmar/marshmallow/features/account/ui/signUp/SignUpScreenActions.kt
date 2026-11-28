package ru.andmar.marshmallow.features.account.ui.signUp

import ru.andmar.marshmallow.features.account.domain.model.AuthDetails
import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.account.ui.signIn.SignInScreenActions

sealed interface SignUpScreenActions {
    data class UpdateAuthDetails(val authDetails: AuthDetails): SignUpScreenActions
    data class UpdateUserDetails(val userDetails: UserDetails): SignUpScreenActions
    object SignUp: SignUpScreenActions
}