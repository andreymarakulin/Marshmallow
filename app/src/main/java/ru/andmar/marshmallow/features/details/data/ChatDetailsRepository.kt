package ru.andmar.marshmallow.features.details.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import ru.andmar.marshmallow.core.data.AuthClient
import ru.andmar.marshmallow.core.data.FirestoreClient
import ru.andmar.marshmallow.features.account.data.toUserDetails
import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.chat.data.toAnswerMessageDetails
import ru.andmar.marshmallow.features.chat.data.toMessageDetails
import ru.andmar.marshmallow.features.details.domain.model.AnswerMessageDetails
import ru.andmar.marshmallow.features.details.domain.model.MessageDetails

class ChatDetailsRepository(
    private val authClient: AuthClient,
    private val firestoreClient: FirestoreClient
) {

    fun getMessageDetailsList(chatId: String): Flow<List<MessageDetails>> =
        firestoreClient.getMessageItems(chatId).map { messageItems ->
            messageItems.map { messageItem ->
                messageItem.toMessageDetails(
                    uid = authClient.getCurrentUser()!!.uid,
                    getUserDetails = { uid ->
                        firestoreClient.getUserItemById(uid).toUserDetails()
                    },
                    getMessageDetails = { chatId, messageId ->
                        messageId?.let { id ->
                            firestoreClient.getMessageItemById(chatId, id)
                                .toAnswerMessageDetails { uid ->
                                    firestoreClient.getUserItemById(uid).toUserDetails()
                                }
                        }
                    }
                )
            }
        }
}