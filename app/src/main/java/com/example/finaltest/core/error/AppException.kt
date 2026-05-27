package com.example.finaltest.core.error

sealed class AppException(
    override val message: String,
    override val cause: Throwable? = null
) : Exception(message, cause) {

    class Auth(
        message: String,
        cause: Throwable? = null
    ) : AppException(message, cause)

    class Network(
        message: String = "No internet connection",
        cause: Throwable? = null
    ) : AppException(message, cause)

    class PermissionDenied(
        message: String = "You do not have permission to perform this action",
        cause: Throwable? = null
    ) : AppException(message, cause)

    class Validation(
        message: String,
        cause: Throwable? = null
    ) : AppException(message, cause)

    class NotFound(
        message: String,
        cause: Throwable? = null
    ) : AppException(message, cause)

    class Payment(
        message: String,
        cause: Throwable? = null
    ) : AppException(message, cause)

    class Sync(
        message: String,
        cause: Throwable? = null
    ) : AppException(message, cause)

    class Unknown(
        message: String = "Something went wrong",
        cause: Throwable? = null
    ) : AppException(message, cause)
}
