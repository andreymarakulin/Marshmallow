package ru.andmar.marshmallow.features.chat.domain.model

import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.details.domain.model.MessageDetails

data class ChatDetails(
    val id: String = "",
    val title: String = "",
    val adminUserDetails: UserDetails = UserDetails(),
    val lastMessageDetails: MessageDetails? = null,
    val userDetailsList: List<UserDetails> = emptyList(),
    val createTime: Long = 0
)

fun isCreateChatAction(chatDetails: ChatDetails): Boolean {
    return with(chatDetails) {
        title.isNotBlank()
    }
}
