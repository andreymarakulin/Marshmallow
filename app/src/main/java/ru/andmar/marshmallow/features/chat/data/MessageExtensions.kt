package ru.andmar.marshmallow.features.chat.data

import ru.andmar.marshmallow.core.data.model.MessageItem
import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.details.domain.model.AnswerMessageDetails
import ru.andmar.marshmallow.features.details.domain.model.MessageDetails

suspend fun MessageItem.toMessageDetails(
    uid: String,
    getUserDetails: suspend (String) -> UserDetails,
    getMessageDetails: suspend (String, String?) -> AnswerMessageDetails?
): MessageDetails = MessageDetails(
    id = id,
    userDetails = getUserDetails(userId),
    answerMessage = getMessageDetails(chatId, answerMessageId),
    message = message,
    fix = fix,
    highlight = highlight,
    favorite = favorite,
    createTime = createTime,
    updateTime = updateTime,
    isMyMessage = uid == userId
)

suspend fun MessageItem.toAnswerMessageDetails(
    getUserDetails: suspend (String) -> UserDetails,
): AnswerMessageDetails = AnswerMessageDetails(
    id = id,
    userDetails = getUserDetails(userId),
    message = message,
    fix = fix,
    highlight = highlight,
    favorite = favorite,
    createTime = createTime,
    updateTime = updateTime
)