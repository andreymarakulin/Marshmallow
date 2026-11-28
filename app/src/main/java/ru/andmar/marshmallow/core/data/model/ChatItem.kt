package ru.andmar.marshmallow.core.data.model

data class ChatItem(
    val id: String = "",
    val title: String = "",
    val adminId: String = "",
    val lastMessageId: String? = null,
    val usersId: List<String> = emptyList(),
    val createTime: Long = 0
)
