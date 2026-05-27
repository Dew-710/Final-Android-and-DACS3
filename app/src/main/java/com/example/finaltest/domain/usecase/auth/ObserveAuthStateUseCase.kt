package com.example.finaltest.domain.usecase.auth

import com.example.finaltest.domain.repository.AuthRepository
import javax.inject.Inject

class ObserveAuthStateUseCase @Inject constructor(
    repository: AuthRepository
) {
    val flow = repository.currentUser
}
