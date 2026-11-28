package ru.andmar.marshmallow.features.account.ui.signIn

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.andmar.marshmallow.features.account.domain.model.isAuthAction
import ru.andmar.marshmallow.features.account.domain.usecase.SignInUseCase

class SignInViewModel(
    private val signInUseCase: SignInUseCase
): ViewModel() {

    private val _signInUiState = MutableStateFlow(SignInUiState())
    val signInUiState: StateFlow<SignInUiState> = _signInUiState

    fun onActions(signInScreenActions: SignInScreenActions) {
        when (signInScreenActions) {
            is SignInScreenActions.UpdateAuthDetails -> {
                _signInUiState.update {
                    it.copy(
                        authDetails = signInScreenActions.authDetails,
                        isAction = isAuthAction(signInScreenActions.authDetails)
                    )
                }
            }

            is SignInScreenActions.SignIn -> {
                action { signInUseCase.signIn(_signInUiState.value.authDetails) }
            }
        }
    }

    private fun action(action: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            action()
        }
    }
}