package com.example.finaltest.data.mapper

import com.example.finaltest.core.model.Role
import com.example.finaltest.data.dto.UserDto
import com.example.finaltest.domain.model.AppUser

fun UserDto.toDomain(): AppUser = AppUser(
    id = id,
    email = email,
    name = name,
    phone = phone,
    avatarUrl = avatarUrl,
    role = Role.fromCode(role),
    restaurantId = restaurantId,
    emailVerified = emailVerified,
    status = status,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun AppUser.toDto(): UserDto = UserDto(
    id = id,
    email = email,
    name = name,
    phone = phone,
    avatarUrl = avatarUrl,
    role = role.code,
    restaurantId = restaurantId,
    emailVerified = emailVerified,
    status = status,
    createdAt = createdAt,
    updatedAt = updatedAt
)
