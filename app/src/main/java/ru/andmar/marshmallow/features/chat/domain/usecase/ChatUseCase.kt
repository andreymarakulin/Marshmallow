package ru.andmar.marshmallow.features.chat.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.andmar.marshmallow.features.chat.data.ChatRepository
import ru.andmar.marshmallow.features.chat.domain.model.ChatDetails

class ChatUseCase(private val chatRepository: ChatRepository) {

    fun getChatDetailsList(): Flow<List<ChatDetails>> = chatRepository.getChatDetailsList()
}