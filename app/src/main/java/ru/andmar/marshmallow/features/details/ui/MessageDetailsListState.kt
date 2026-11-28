package ru.andmar.marshmallow.features.details.ui

import ru.andmar.marshmallow.features.details.domain.model.MessageDetails

data class MessageDetailsListState(val messageDetailsList: List<MessageDetails> = emptyList())