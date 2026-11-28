package ru.andmar.marshmallow.features.account.domain.usecase

import ru.andmar.marshmallow.features.account.data.AccountRepository
import ru.andmar.marshmallow.features.account.domain.model.AuthDetails
import ru.andmar.marshmallow.features.account.domain.model.UserDetails

class SignUpUseCase(private val accountRepository: AccountRepository) {

    suspend fun signUp(authDetails: AuthDetails) = runCatching {
        accountRepository.createUserWithEmailAndPassword(authDetails)
    }

    suspend fun createUser(userDetails: UserDetails) = runCatching {
        accountRepository.setUser(userDetails)
    }
}