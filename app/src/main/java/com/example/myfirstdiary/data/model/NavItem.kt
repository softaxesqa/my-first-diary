package com.example.myfirstdiary.data.model

import androidx.annotation.Keep
import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector
@Keep
data class NavItem(
    @get:StringRes val label: Int,
    val icon: ImageVector,
    val route: String

)
