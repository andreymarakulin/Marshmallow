package ru.andmar.marshmallow.features.create.data

import ru.andmar.marshmallow.core.data.FirestoreClient
import ru.andmar.marshmallow.features.account.data.toUserDetails
import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.chat.data.toChatItem
import ru.andmar.marshmallow.features.chat.domain.model.ChatDetails

class CreateChatRepository(private val firestoreClient: FirestoreClient) {

    suspend fun getUserDetailsListByUserName(userName: String): List<UserDetails> =
        firestoreClient.getUserItemsOnceByUserName(userName).map { userItem ->
        userItem.toUserDetails()
    }

    suspend fun setChat(chatDetails: ChatDetails) = firestoreClient.setChatItem(chatDetails.toChatItem())
}