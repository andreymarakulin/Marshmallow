package ru.andmar.marshmallow.features.create.domain.usecases

import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.chat.domain.model.ChatDetails
import ru.andmar.marshmallow.features.create.data.CreateChatRepository

class CreateChatUseCase(private val createChatRepository: CreateChatRepository) {

    suspend fun getUserDetailsListByUserName(userName: String): List<UserDetails> {
        return createChatRepository.getUserDetailsListByUserName(userName)
    }

    suspend fun createChat(chatDetails: ChatDetails) = runCatching {
        createChatRepository.setChat(chatDetails)
    }
}