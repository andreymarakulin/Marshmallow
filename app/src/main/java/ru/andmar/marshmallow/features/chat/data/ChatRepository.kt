package ru.andmar.marshmallow.features.chat.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.andmar.marshmallow.core.data.AuthClient
import ru.andmar.marshmallow.core.data.FirestoreClient
import ru.andmar.marshmallow.features.account.data.toUserDetails
import ru.andmar.marshmallow.features.chat.domain.model.ChatDetails

class ChatRepository(
    private val authClient: AuthClient,
    private val firestoreClient: FirestoreClient
) {
    fun getChatDetailsList(): Flow<List<ChatDetails>> =
        firestoreClient.getChatItems().map { chatItems ->
            chatItems.map { chatItem ->
                chatItem.toChatDetails(
                    getUserDetails = { uid ->
                        firestoreClient.getUserItemById(uid).toUserDetails()
                    },
                    getMessageDetails = { chatId, messageId ->
                        if (chatId.isBlank()) {
                            null
                        } else {
                            messageId?.let { id ->
                                firestoreClient.getMessageItemById(chatId, id).toMessageDetails(
                                    uid = authClient.getCurrentUser()!!.uid,
                                    getUserDetails = { uid ->
                                        firestoreClient.getUserItemById(uid).toUserDetails()
                                    },
                                    getMessageDetails = { chatId, messageId ->
                                        messageId?.let { id ->
                                            firestoreClient.getMessageItemById(chatId, id).toAnswerMessageDetails { uid ->
                                                firestoreClient.getUserItemById(uid).toUserDetails()
                                            }
                                        }
                                    }
                                )
                            }
                        }
                    },
                    getUserDetailsList = { usersId ->
                        usersId.map { uid ->
                            firestoreClient.getUserItemById(uid).toUserDetails()
                        }
                    }
                )
            }
        }
}