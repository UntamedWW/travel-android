package com.travel.travelapp.data.repositorystub

import com.travel.travelapp.data.local.DataStoreManager
import com.travel.travelapp.data.remote.AuthApi
import com.travel.travelapp.data.remote.dto.AuthRequest
import com.travel.travelapp.data.remote.dto.UserRequest
import com.travel.travelapp.domain.model.User
import com.travel.travelapp.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryStub @Inject constructor(
    private val dataStoreManager: DataStoreManager
) : AuthRepository {

    private var currentId = 1L
    private val registeredUsers = mutableMapOf<String, User>()

    override suspend fun login(email: String, password: String): Result<User> {
        val user = registeredUsers[email] ?: User(id = 1L, email = email)
        dataStoreManager.saveAuthToken("fake_user")
        return Result.success(user)
    }

    override suspend fun register(email: String, password: String): Result<User> {
        val newId = currentId++
        val newUser = User(id = newId, email = email)
        registeredUsers[email] = newUser
        dataStoreManager.saveAuthToken("fake_user")
        return Result.success(newUser)
    }

    override suspend fun logout() {
        dataStoreManager.clearAuthToken()
    }

    override val isUserLoggedIn: Flow<Boolean> = dataStoreManager.authToken.map { token ->
        !token.isNullOrBlank()
    }
}