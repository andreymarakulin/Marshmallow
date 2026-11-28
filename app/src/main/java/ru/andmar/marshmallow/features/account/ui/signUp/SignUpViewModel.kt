package ru.andmar.marshmallow.features.account.ui.signUp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.andmar.marshmallow.features.account.domain.model.isAuthAction
import ru.andmar.marshmallow.features.account.domain.usecase.SignUpUseCase

class SignUpViewModel(
    private val signUpUseCase: SignUpUseCase
): ViewModel() {

    private val _signUpUiState = MutableStateFlow(SignUpUiState())
    val signUpUiState: StateFlow<SignUpUiState> = _signUpUiState

    fun onActions(signUpScreenActions: SignUpScreenActions) {
        when(signUpScreenActions) {
            is SignUpScreenActions.UpdateAuthDetails -> {
                _signUpUiState.update {
                    it.copy(
                        authDetails = signUpScreenActions.authDetails,
                        isAction = isAuthAction(signUpScreenActions.authDetails)
                    )
                }
            }
            is SignUpScreenActions.UpdateUserDetails -> {
                _signUpUiState.update {
                    it.copy(
                        userDetails = signUpScreenActions.userDetails
                    )
                }
            }
            is SignUpScreenActions.SignUp -> {
                signUpAction(
                    action = { signUpUseCase.signUp(_signUpUiState.value.authDetails) },
                    action2 = { signUpUseCase.createUser(_signUpUiState.value.userDetails) }
                )
            }
        }
    }

    private fun signUpAction(action: suspend () -> Result<Unit>, action2: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            action().onSuccess {
                action2().onSuccess {

                }
            }
        }
    }
}