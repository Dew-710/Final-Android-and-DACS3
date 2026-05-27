package com.example.finaltest.domain.usecase.auth

import com.example.finaltest.domain.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke(name: String, email: String, password: String) =
        repository.register(name, email, password)
}
