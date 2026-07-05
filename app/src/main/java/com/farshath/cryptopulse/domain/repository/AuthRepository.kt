package com.farshath.cryptopulse.domain.repository

import com.farshath.cryptopulse.data.model.User
import com.farshath.cryptopulse.utils.Resource
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun login(email: String, pass: String): Flow<Resource<Boolean>>
    fun register(name: String, email: String, pass: String): Flow<Resource<Boolean>>
    fun forgotPassword(email: String): Flow<Resource<Boolean>>
    fun logout()
    fun getCurrentUser(): User?
    fun isUserLoggedIn(): Boolean
}
