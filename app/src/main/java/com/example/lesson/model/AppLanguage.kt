package com.example.lesson.model

enum class AppLanguage(val code: String, val displayName: String, val nativeName: String) {
    HINDI("hi", "Hindi", "हिन्दी"),
    ENGLISH("en", "English", "English"),
    GUJARATI("gu", "Gujarati", "ગુજરાતી");

    companion object {
        fun fromCode(code: String): AppLanguage {
            return entries.find { it.code.equals(code, ignoreCase = true) } ?: ENGLISH
        }
    }
}

data class LocalizedText(
    val en: String,
    val hi: String,
    val gu: String
) {
    fun get(lang: AppLanguage): String = when (lang) {
        AppLanguage.HINDI -> hi
        AppLanguage.GUJARATI -> gu
        AppLanguage.ENGLISH -> en
    }
}

data class LocalizedList(
    val en: List<String>,
    val hi: List<String>,
    val gu: List<String>
) {
    fun get(lang: AppLanguage): List<String> = when (lang) {
        AppLanguage.HINDI -> hi
        AppLanguage.GUJARATI -> gu
        AppLanguage.ENGLISH -> en
    }
}
