package ru.andmar.marshmallow.features.chat.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import ru.andmar.marshmallow.features.chat.domain.usecase.ChatUseCase

class ChatViewModel(
    private val chatUseCase: ChatUseCase
): ViewModel() {


    val chatDetailsListState: StateFlow<ChatDetailsListState> =
        chatUseCase.getChatDetailsList().map { chatDetails ->
            ChatDetailsListState(chatDetails)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ChatDetailsListState()
        )

}