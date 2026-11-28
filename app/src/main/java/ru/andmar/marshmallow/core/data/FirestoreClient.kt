package ru.andmar.marshmallow.core.data

import android.util.Log
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import ru.andmar.marshmallow.core.data.model.ChatItem
import ru.andmar.marshmallow.core.data.model.MessageItem
import ru.andmar.marshmallow.core.data.model.UserItem
import java.util.UUID

private const val USERS_COLLECTION = "USERS"
private const val CHATS_COLLECTION = "CHATS"
private const val MESSAGE_COLLECTION = "MESSAGE"

class FirestoreClient(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {

    //User
    suspend fun setUserItem(userName: String) {
        val uid = auth.uid ?: throw IllegalStateException("User not auth")
        val email = auth.currentUser?.email

        firestore.collection(USERS_COLLECTION)
            .document(uid)
            .set(
                UserItem(
                    uid = uid,
                    name = userName,
                    email = email.toString()
                )
            ).await()
    }

    suspend fun getUserItemOnce(): UserItem {
        val uid = auth.uid ?: throw IllegalStateException("User not auth")

        val snapshot = firestore.collection(USERS_COLLECTION)
            .document(uid)
            .get()
            .await()

        if (!snapshot.exists()) {
            throw NoSuchElementException("Документ не найден")
        }
        return snapshot.toObject(UserItem::class.java)
            ?: throw IllegalArgumentException("Ошибка маппинга полей")
    }

    fun getUserItem(): Flow<UserItem> = callbackFlow {
        val uid = auth.uid ?: throw IllegalStateException("User not auth")

        val request = firestore.collection(USERS_COLLECTION)
            .document(uid)
            .addSnapshotListener { snapshot, exception ->
                if (snapshot != null) {
                    try {
                        val item = snapshot.toObject(UserItem::class.java) ?: UserItem()
                        trySend(item)
                    } catch (e: Exception) {
                        close(e)
                    }
                }
                if (exception != null) {
                    close(exception)
                    return@addSnapshotListener
                }
            }
        awaitClose { request.remove() }
    }

    fun getUserItems(): Flow<List<UserItem>> = callbackFlow {
        val uid = auth.uid ?: throw IllegalStateException("User not auth")

        val request = firestore.collection(USERS_COLLECTION)
            .addSnapshotListener { snapshot, exception ->
                if (snapshot != null) {
                    try {
                        val item = snapshot.toObjects(UserItem::class.java)
                        trySend(item)
                    } catch (e: Exception) {
                        close(e)
                    }
                }
                if (exception != null) {
                    close(exception)
                    return@addSnapshotListener
                }
            }
        awaitClose { request.remove() }
    }


    suspend fun getUserItemsOnceByUserName(userName: String): List<UserItem> {
        val uid = auth.uid ?: throw IllegalStateException("User not auth")

        val snapshot = firestore.collection(USERS_COLLECTION)
            .whereEqualTo("name", userName)
            .get()
            .await()

        return snapshot.toObjects(UserItem::class.java)
    }

    suspend fun getUserItemById(uid: String): UserItem {

        val request = firestore.collection(USERS_COLLECTION)
            .document(uid)
            .get()
            .await()

        if (!request.exists()) {
            throw NoSuchElementException("Документ не найден")
        }

        return request.toObject(UserItem::class.java)
            ?: throw IllegalArgumentException("Ошибка маппинга полей")

    }




    //Chat
    //fun addChatItem() {}
    suspend fun setChatItem(chatItem: ChatItem) {
        val uid = auth.uid ?: throw IllegalStateException("User not auth")

        val chatItem = chatItem.copy(
            id = UUID.randomUUID().toString(),
            adminId = uid,
            usersId = chatItem.usersId + listOf(uid)
        )

        firestore.collection(CHATS_COLLECTION)
            .document(chatItem.id)
            .set(chatItem)
            .await()
    }
    fun getChatItems(): Flow<List<ChatItem>> = callbackFlow {
        val uid = auth.uid ?: throw IllegalStateException("User not auth")

        val request = firestore.collection(CHATS_COLLECTION)
            .whereArrayContains("usersId", uid)
            .addSnapshotListener { snapshot, exception ->
                if (snapshot != null) {
                    try {
                        val item = snapshot.toObjects(ChatItem::class.java)
                        trySend(item)
                    } catch (e: Exception) {
                        close(e)
                    }
                }
                if (exception != null) {
                    close(exception)
                    return@addSnapshotListener
                }
            }
        awaitClose { request.remove() }
    }

    //Message
    //fun addMessageItem() {}

    suspend fun setMessageItem(messageItem: MessageItem) {
        val uid = auth.uid ?: throw IllegalStateException("User not auth")

        firestore.collection(CHATS_COLLECTION)
            .document(messageItem.chatId)
            .collection(MESSAGE_COLLECTION)
            .document(messageItem.id)
            .set(messageItem)
            .await()

    }

    suspend fun getMessageItemById(chatId: String, messageId: String): MessageItem {
        val uid = auth.uid ?: throw IllegalStateException("User not auth")

        Log.i("Id", chatId)

        val request = firestore.collection(CHATS_COLLECTION)
            .document(chatId)
            .collection(MESSAGE_COLLECTION)
            .document(messageId)
            .get()
            .await()

        if (!request.exists()) {
            throw NoSuchElementException("Документ не найден")
        }

        return request.toObject(MessageItem::class.java)
            ?: throw IllegalArgumentException("Ошибка маппинга полей")

    }


    fun getMessageItems(chatId: String): Flow<List<MessageItem>> = callbackFlow {
        val uid = auth.uid ?: throw IllegalStateException("User not auth")

        val request = firestore.collection(CHATS_COLLECTION)
            .document(chatId)
            .collection(MESSAGE_COLLECTION)
            .addSnapshotListener { snapshot, exception ->
                if (snapshot != null) {
                    try {
                        val item = snapshot.toObjects(MessageItem::class.java)
                        trySend(item)
                    } catch (e: Exception) {
                        close(e)
                    }
                }
                if (exception != null) {
                    close(exception)
                    return@addSnapshotListener
                }
            }
        awaitClose { request.remove() }
    }
}