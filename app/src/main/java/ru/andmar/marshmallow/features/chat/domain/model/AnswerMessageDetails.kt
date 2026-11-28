package ru.andmar.marshmallow.features.details.domain.model

import ru.andmar.marshmallow.features.account.domain.model.UserDetails

data class AnswerMessageDetails(
    val id: String = "",
    val userDetails: UserDetails = UserDetails(),
    val message: String = "",
    val fix: Boolean = false,
    val highlight: Boolean = false,
    val favorite: Boolean = false,
    val createTime: Long = 0,
    val updateTime: Long = 0,
)