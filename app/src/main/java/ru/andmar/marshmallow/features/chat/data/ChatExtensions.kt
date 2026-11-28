package ru.andmar.marshmallow.features.chat.data

import ru.andmar.marshmallow.core.data.model.ChatItem
import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.chat.domain.model.ChatDetails
import ru.andmar.marshmallow.features.details.domain.model.MessageDetails

suspend fun ChatItem.toChatDetails(
    getUserDetails: suspend (String) -> UserDetails,
    getMessageDetails: suspend (String, String?) -> MessageDetails?,
    getUserDetailsList: suspend (List<String>) -> List<UserDetails>
): ChatDetails = ChatDetails(
    id = id,
    title = title,
    adminUserDetails = getUserDetails(adminId),
    lastMessageDetails = getMessageDetails(id, lastMessageId),
    userDetailsList = getUserDetailsList(usersId),
    createTime = createTime
)

fun ChatDetails.toChatItem(): ChatItem = ChatItem(
    id = id,
    title = title,
    adminId = adminUserDetails.uid,
    lastMessageId = lastMessageDetails?.id,
    usersId = userDetailsList.map { userDetails -> userDetails.uid },
    createTime = createTime
)