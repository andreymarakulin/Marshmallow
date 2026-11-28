package ru.andmar.marshmallow.features.edit.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow

class EditChatViewModel: ViewModel() {

    val chatDetailsState = MutableStateFlow(ChatDetailsState())


}