package ru.andmar.marshmallow.core.data

import com.google.firebase.auth.EmailAuthProvider
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import ru.andmar.marshmallow.core.data.model.AuthItem

class AuthClient(private val auth: FirebaseAuth) {

    fun getCurrentUser(): FirebaseUser? {
        return auth.currentUser
    }

    /*
    fun getAuthState(): Flow<FlintActions> = callbackFlow {
        trySend(FlintActions.Loading)
        val authState = FirebaseAuth.AuthStateListener {
            trySend(
                if (it.currentUser != null) {
                    FlintActions.Success
                } else FlintActions.Error("Not user")
            )
        }
        auth.addAuthStateListener(authState)
        awaitClose { auth.removeAuthStateListener(authState) }
    }

     */

    suspend fun signInWithEmailAndPassword(authItem: AuthItem) {
        auth.signInWithEmailAndPassword(
            authItem.email,
            authItem.password
        ).await()
    }

    suspend fun createUserWithEmailAndPassword(authItem: AuthItem) {
        auth.createUserWithEmailAndPassword(
            authItem.email,
            authItem.password
        ).await()
    }

    suspend fun updateEmail(email: String, authItem: AuthItem) {
        val user = auth.currentUser

        val credential = EmailAuthProvider.getCredential(authItem.email, authItem.password)
        user?.reauthenticate(credential)?.await()

        user?.verifyBeforeUpdateEmail(email)?.await()
    }

    suspend fun updatePassword(password: String, authItem: AuthItem) {
        val user = auth.currentUser

        val credential = EmailAuthProvider.getCredential(authItem.email, authItem.password)
        user?.reauthenticate(credential)?.await()

        user?.updatePassword(password)?.await()
    }

    suspend fun signOut() {
        auth.signOut()
    }

    suspend fun deleteAccount(authItem: AuthItem) {
        val user = auth.currentUser

        val credential = EmailAuthProvider.getCredential(authItem.email, authItem.password)
        user?.reauthenticate(credential)?.await()

        user?.delete()
    }
}