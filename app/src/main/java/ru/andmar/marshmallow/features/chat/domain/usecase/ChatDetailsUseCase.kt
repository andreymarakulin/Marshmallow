package ru.andmar.marshmallow.features.details.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.andmar.marshmallow.features.details.data.ChatDetailsRepository
import ru.andmar.marshmallow.features.details.domain.model.MessageDetails

class ChatDetailsUseCase(private val chatDetailsRepository: ChatDetailsRepository) {

    fun getMessageDetailsList(chatId: String): Flow<List<MessageDetails>> = chatDetailsRepository.getMessageDetailsList(chatId)
}