package ru.andmar.marshmallow.core.data.model

data class MessageItem(
    val id: String = "",
    val chatId: String = "",
    val userId: String = "",
    val answerMessageId: String? = null,
    val message: String = "",
    val fix: Boolean = false,
    val highlight: Boolean = false,
    val favorite: Boolean = false,
    val createTime: Long = 0,
    val updateTime: Long = 0
)
