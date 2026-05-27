package com.example.finaltest.data.dto

data class UserDto(
    val id: String = "",
    val email: String = "",
    val name: String = "",
    val phone: String = "",
    val avatarUrl: String = "",
    val role: String = "customer",
    val restaurantId: String? = null,
    val emailVerified: Boolean = false,
    val status: String = "active",
    val createdAt: Long = 0L,
    val updatedAt: Long = 0L
)
