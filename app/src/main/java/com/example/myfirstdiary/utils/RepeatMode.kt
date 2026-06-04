package com.example.myfirstdiary.utils

import androidx.annotation.StringRes
import com.example.myfirstdiary.R

enum class RepeatMode(@get:StringRes val labelRes: Int) {
    ONCE(R.string.once),
    DAILY(R.string.daily),
    WEEKLY(R.string.weekly),
     MONTHLY(R.string.monthly),
    YEARLY(R.string.yearly)
}