package com.example.myfirstdiary.data.model

import androidx.annotation.Keep

@Keep
data class LanguageItem(
    val languageName: String,
    val languageFlag: Int,
    val languageCode: String
)