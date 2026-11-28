package ru.andmar.marshmallow.features.details.ui

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import ru.andmar.marshmallow.features.details.domain.usecase.ChatDetailsUseCase
import ru.andmar.marshmallow.navigation.NavigationRoutes

class ChatDetailsViewModel(
    private val chatDetailsUseCase: ChatDetailsUseCase,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    val chatId: String = savedStateHandle.toRoute<NavigationRoutes.ChatDetailsScreenRoute>().chatId
    val messageDetailsListState: StateFlow<MessageDetailsListState> =
        chatDetailsUseCase.getMessageDetailsList(chatId).map { messageDetails ->
            MessageDetailsListState(messageDetails)
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = MessageDetailsListState()
        )
}