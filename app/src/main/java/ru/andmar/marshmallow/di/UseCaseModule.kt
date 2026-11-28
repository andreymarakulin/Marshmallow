package ru.andmar.marshmallow.di

import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import ru.andmar.marshmallow.features.account.domain.usecase.SignInUseCase
import ru.andmar.marshmallow.features.account.domain.usecase.SignUpUseCase
import ru.andmar.marshmallow.features.chat.domain.usecase.ChatUseCase
import ru.andmar.marshmallow.features.create.domain.usecases.CreateChatUseCase
import ru.andmar.marshmallow.features.details.domain.usecase.ChatDetailsUseCase
import ru.andmar.marshmallow.features.settings.domain.usecase.ChatSettingsUseCase

val useCaseModule = module {

    singleOf(::ChatUseCase)
    singleOf(::CreateChatUseCase)
    singleOf(::ChatDetailsUseCase)
    singleOf(::ChatSettingsUseCase)

    singleOf(::SignInUseCase)
    singleOf(::SignUpUseCase)
}