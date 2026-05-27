package com.example.finaltest.domain.usecase.auth

import com.example.finaltest.domain.repository.AuthRepository
import javax.inject.Inject

class GetCurrentUserUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    suspend operator fun invoke() = repository.getCurrentUser()
}
