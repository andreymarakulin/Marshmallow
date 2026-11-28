package ru.andmar.marshmallow.features.account.data

import ru.andmar.marshmallow.core.data.AuthClient
import ru.andmar.marshmallow.core.data.FirestoreClient
import ru.andmar.marshmallow.features.account.domain.model.AuthDetails
import ru.andmar.marshmallow.features.account.domain.model.UserDetails
import ru.andmar.marshmallow.features.account.domain.model.toAuthItem

class AccountRepository(
    private val authClient: AuthClient,
    private val firestoreClient: FirestoreClient
) {

    //SignIn
    suspend fun signInWithPassword(authDetails: AuthDetails) {
        authClient.signInWithEmailAndPassword(authDetails.toAuthItem())
    }

    //SignUp
    suspend fun createUserWithEmailAndPassword(authDetails: AuthDetails) {
        authClient.createUserWithEmailAndPassword(authDetails.toAuthItem())
    }


    //User

    suspend fun setUser(userDetails: UserDetails) = firestoreClient.setUserItem(userDetails.name)
}