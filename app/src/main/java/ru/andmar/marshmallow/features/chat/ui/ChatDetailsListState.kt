package ru.andmar.marshmallow.features.chat.ui

import ru.andmar.marshmallow.features.chat.domain.model.ChatDetails

data class ChatDetailsListState(val chatDetailsList: List<ChatDetails> = emptyList())