package com.example.finaltest.domain.model

import com.example.finaltest.core.model.Role

data class AppUser(
    val id: String = "",
    val email: String = "",
    val name: String = "",
    val phone: String = "",
    val avatarUrl: String = "",
    val role: Role = Role.CUSTOMER,
    val restaurantId: String? = null,
    val emailVerified: Boolean = false,
    val status: String = "active",
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L
)
