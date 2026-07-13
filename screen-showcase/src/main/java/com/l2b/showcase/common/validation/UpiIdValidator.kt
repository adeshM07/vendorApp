package com.l2b.showcase.common.validation

enum class UpiIdValidationState {
    Empty,
    Valid,
    Invalid,
}

object UpiIdValidator {
    private val upiIdPattern = Regex("^[a-zA-Z0-9.\\-_]{2,256}@[a-zA-Z][a-zA-Z0-9.\\-_]{1,63}$")

    fun validationState(upiId: String): UpiIdValidationState {
        val trimmed = upiId.trim()
        if (trimmed.isEmpty()) return UpiIdValidationState.Empty
        return if (isValid(trimmed)) {
            UpiIdValidationState.Valid
        } else {
            UpiIdValidationState.Invalid
        }
    }

    fun isValid(upiId: String): Boolean = upiIdPattern.matches(upiId.trim())
}
