package com.l2b.showcase.screens.onboarding.domain.model

enum class AppLanguage(
    val code: String,
    val displayName: String,
    val isDefault: Boolean = false,
) {
    ENGLISH("en", "English", isDefault = true),
    HINDI("hi", "हिंदी"),
    TELUGU("te", "తెలుగు"),
    KANNADA("kn", "ಕನ್ನಡ"),
    ;

    companion object {
        fun fromCode(code: String?): AppLanguage? =
            entries.firstOrNull { it.code == code }

        val default: AppLanguage = ENGLISH
    }
}
