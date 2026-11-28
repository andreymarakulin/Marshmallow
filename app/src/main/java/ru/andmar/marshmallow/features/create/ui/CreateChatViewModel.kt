package ru.andmar.marshmallow.features.create.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.andmar.marshmallow.features.chat.domain.model.isCreateChatAction
import ru.andmar.marshmallow.features.create.domain.usecases.CreateChatUseCase

class CreateChatViewModel(
    private val createChatUseCase: CreateChatUseCase
): ViewModel() {

    private val _createChatUiState = MutableStateFlow(CreateChatUiState())
    val createChatUiState: StateFlow<CreateChatUiState> = _createChatUiState

    fun onActions(createChatScreenActions: CreateChatScreenActions) {
        when(createChatScreenActions) {
            is CreateChatScreenActions.UpdateChatDetails -> {
                _createChatUiState.update {
                    it.copy(
                        chatDetails = createChatScreenActions.chatDetails,
                        isAction = isCreateChatAction(createChatScreenActions.chatDetails)
                    )
                }
            }
            is CreateChatScreenActions.UpdateUserName -> {
                _createChatUiState.update {
                    it.copy(userName = createChatScreenActions.userName)
                }
            }
            is CreateChatScreenActions.UpdateUserDetailsList -> {
                _createChatUiState.update {
                    it.copy(userDetailsList = listOf(createChatScreenActions.userDetails))
                }
            }
            is CreateChatScreenActions.FindUserDetails -> {
                viewModelScope.launch {
                    _createChatUiState.update {
                        it.copy(
                            userDetailsList = createChatUseCase
                                .getUserDetailsListByUserName(_createChatUiState.value.userName)
                        )
                    }
                }
            }
            is CreateChatScreenActions.CreateChat -> {
                action {
                    createChatUseCase.createChat(_createChatUiState.value.chatDetails)
                }
            }
        }
    }

    fun action(action: suspend () -> Result<Unit>) {
        viewModelScope.launch {
            action()
        }
    }
}