package ru.andmar.marshmallow.features.account.domain.usecase

import ru.andmar.marshmallow.features.account.data.AccountRepository
import ru.andmar.marshmallow.features.account.domain.model.AuthDetails

class SignInUseCase(private val accountRepository: AccountRepository) {

    suspend fun signIn(authDetails: AuthDetails) = runCatching {
        accountRepository.signInWithPassword(authDetails)
    }
}