package ru.andmar.marshmallow.di

import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module
import ru.andmar.marshmallow.core.data.AuthClient
import ru.andmar.marshmallow.core.data.FirestoreClient
import ru.andmar.marshmallow.features.account.data.AccountRepository
import ru.andmar.marshmallow.features.chat.data.ChatRepository
import ru.andmar.marshmallow.features.create.data.CreateChatRepository
import ru.andmar.marshmallow.features.details.data.ChatDetailsRepository
import ru.andmar.marshmallow.features.settings.data.ChatSettingsRepository

val repositoryModule = module {

    single { Firebase.firestore }
    single { Firebase.auth }
    single { FirestoreClient(get(), get()) }
    single { AuthClient(get()) }

    singleOf(::ChatRepository)
    singleOf(::CreateChatRepository)
    singleOf(::ChatDetailsRepository)
    singleOf(::ChatSettingsRepository)

    //singleOf(::SignInViewModel)
    //singleOf(::SignUpViewModel)
    singleOf(::AccountRepository)
}