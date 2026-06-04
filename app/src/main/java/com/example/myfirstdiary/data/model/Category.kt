package com.example.myfirstdiary.data.model

import androidx.annotation.Keep
import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
@Keep
data class Category(val id: Int,
                    @get:StringRes
                    val name:Int, val color: Color, val borderColor: Color)
