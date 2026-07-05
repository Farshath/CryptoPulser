package com.farshath.cryptopulse.data.repository

import com.farshath.cryptopulse.data.model.User
import com.farshath.cryptopulse.domain.repository.AuthRepository
import com.farshath.cryptopulse.utils.Resource
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth?
) : AuthRepository {

    override fun login(email: String, pass: String): Flow<Resource<Boolean>> = callbackFlow {
        trySend(Resource.Loading())
        if (firebaseAuth == null) {
            trySend(Resource.Error("Firebase not initialized. Add google-services.json"))
            close()
            return@callbackFlow
        }
        firebaseAuth.signInWithEmailAndPassword(email, pass)
            .addOnSuccessListener {
                trySend(Resource.Success(true))
            }
            .addOnFailureListener {
                trySend(Resource.Error(it.message ?: "Login failed"))
            }
        awaitClose()
    }

    override fun register(name: String, email: String, pass: String): Flow<Resource<Boolean>> = callbackFlow {
        trySend(Resource.Loading())
        if (firebaseAuth == null) {
            trySend(Resource.Error("Firebase not initialized. Add google-services.json"))
            close()
            return@callbackFlow
        }
        firebaseAuth.createUserWithEmailAndPassword(email, pass)
            .addOnSuccessListener { result ->
                val profileUpdates = UserProfileChangeRequest.Builder()
                    .setDisplayName(name)
                    .build()
                result.user?.updateProfile(profileUpdates)
                    ?.addOnCompleteListener {
                        trySend(Resource.Success(true))
                    }
            }
            .addOnFailureListener {
                trySend(Resource.Error(it.message ?: "Registration failed"))
            }
        awaitClose()
    }

    override fun forgotPassword(email: String): Flow<Resource<Boolean>> = callbackFlow {
        trySend(Resource.Loading())
        if (firebaseAuth == null) {
            trySend(Resource.Error("Firebase not initialized. Add google-services.json"))
            close()
            return@callbackFlow
        }
        firebaseAuth.sendPasswordResetEmail(email)
            .addOnSuccessListener {
                trySend(Resource.Success(true))
            }
            .addOnFailureListener {
                trySend(Resource.Error(it.message ?: "Failed to send reset email"))
            }
        awaitClose()
    }

    override fun logout() {
        firebaseAuth?.signOut()
    }

    override fun getCurrentUser(): User? {
        return firebaseAuth?.currentUser?.let {
            User(
                uid = it.uid,
                name = it.displayName ?: "",
                email = it.email ?: ""
            )
        }
    }

    override fun isUserLoggedIn(): Boolean {
        return firebaseAuth?.currentUser != null
    }
}
