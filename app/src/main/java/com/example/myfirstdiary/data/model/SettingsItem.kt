package com.example.myfirstdiary.data.model

import androidx.annotation.Keep
import androidx.annotation.StringRes
@Keep
data class SettingsItem(
    val id: Int,
    val title: Int,
    @get: StringRes   val subTitle: Int?,
    val icon: Int
)


