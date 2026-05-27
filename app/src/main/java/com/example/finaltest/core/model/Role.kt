package com.example.finaltest.core.model

enum class Role(val code: String) {
    ADMIN("admin"),
    MANAGER("manager"),
    WAITER("waiter"),
    CASHIER("cashier"),
    KITCHEN_STAFF("kitchen_staff"),
    CUSTOMER("customer");

    companion object {
        fun fromCode(code: String?): Role {
            return entries.firstOrNull { it.code == code } ?: CUSTOMER
        }
    }
}
