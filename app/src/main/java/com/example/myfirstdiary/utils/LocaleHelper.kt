package com.example.myfirstdiary.utils

import android.app.Activity
import android.content.Context
import java.util.Locale
import androidx.core.content.edit

object LocaleHelper {
private const val PREFS_NAME = "diary_app_prefs"
private const val KEY_LANG = "selected_language"

    fun setLanguage(context: Context,languageCode: String){
       val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit {
            putString(KEY_LANG,languageCode)
        }
        if (context is Activity) {
            context.recreate()
        }
    }
    fun loadLanguage(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val language = prefs.getString(KEY_LANG, "en") ?: "en"
        return language
    }

    fun applyLanguage(context: Context): Context{
        val lang = loadLanguage(context)
        val locale = Locale.forLanguageTag(lang)
        Locale.setDefault(locale)
        val config = context.resources.configuration
        config.setLocale(locale)
        return context.createConfigurationContext(config)
    }
}