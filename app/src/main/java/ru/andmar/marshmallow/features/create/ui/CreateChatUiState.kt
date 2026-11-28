package ru.andmar.marshmallow.features.create.ui

import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.chat.domain.model.ChatDetails

data class CreateChatUiState(
    val userName: String = "",
    val chatDetails: ChatDetails = ChatDetails(),
    val userDetails: UserDetails = UserDetails(),
    val userDetailsList: List<UserDetails> = emptyList(),
    val isAction: Boolean = false
)