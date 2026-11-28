package ru.andmar.marshmallow.di

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import ru.andmar.marshmallow.features.account.ui.signIn.SignInViewModel
import ru.andmar.marshmallow.features.account.ui.signUp.SignUpViewModel
import ru.andmar.marshmallow.features.details.ui.ChatDetailsViewModel
import ru.andmar.marshmallow.features.settings.ChatSettingsViewModel
import ru.andmar.marshmallow.features.chat.ui.ChatViewModel
import ru.andmar.marshmallow.features.create.ui.CreateChatViewModel
import ru.andmar.marshmallow.features.edit.ui.EditChatViewModel

val viewModelModule = module {

    singleOf(::ChatViewModel)
    singleOf(::CreateChatViewModel)
    singleOf(::ChatDetailsViewModel)
    singleOf(::ChatSettingsViewModel)
    singleOf(::EditChatViewModel)

    singleOf(::SignInViewModel)
    singleOf(::SignUpViewModel)
}