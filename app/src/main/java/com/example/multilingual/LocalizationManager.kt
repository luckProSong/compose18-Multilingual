package com.example.multilingual

import android.content.Context
import android.content.SharedPreferences
import java.util.Locale
import androidx.core.content.edit

object LocalizationManager {
    private const val PREFS_NAME = "MyAppPrefs"
    private const val LANGUAGE_CODE_KEY = "language_code"
    private const val DEFAULT_LANGUAGE = "ko"

    /**
     * SharedPreferences 객체를 생성
     * @param context Context 객체
     * @return SharedPreferences 객체
     */
    private fun getSharedPreferences(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    /**
     * 사용자가 선택한 언어 코드를 저장
     * @param context Context 객체
     * @param languageCode ISO 639-1 언어 코드 (예: "ko", "en", "ja")
     */
    fun saveLanguageCode(context: Context, languageCode: String) {
        getSharedPreferences(context).edit() { putString(LANGUAGE_CODE_KEY, languageCode) }
    }

    /**
     * 저장된 언어 코드를 반환
     * @param context Context 객체
     * @return 저장된 언어 코드 또는 기본 언어 코드 ("ko")
     */
    fun getSavedLanguageCode(context: Context): String {
        return getSharedPreferences(context).getString(LANGUAGE_CODE_KEY, DEFAULT_LANGUAGE)
            ?: DEFAULT_LANGUAGE
    }

    /**
     * 현재 앱에 적용된 Locale을 반환
     * @param context Context 객체
     * @return Locale 객체
     */
    fun getCurrentLocale(context: Context): Locale {
        return Locale.forLanguageTag(getSavedLanguageCode(context))
    }
}