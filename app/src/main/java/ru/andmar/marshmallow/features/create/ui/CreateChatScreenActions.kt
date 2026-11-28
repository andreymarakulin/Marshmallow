package ru.andmar.marshmallow.features.create.ui

import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.chat.domain.model.ChatDetails

sealed interface CreateChatScreenActions {
    data class UpdateChatDetails(val chatDetails: ChatDetails): CreateChatScreenActions
    data class UpdateUserDetailsList(val userDetails: UserDetails): CreateChatScreenActions
    data class UpdateUserName(val userName: String): CreateChatScreenActions
    object FindUserDetails: CreateChatScreenActions
    object CreateChat: CreateChatScreenActions
}