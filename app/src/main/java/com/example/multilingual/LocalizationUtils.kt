package com.example.multilingual

import android.content.res.Configuration
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

val LocalAppLocale = compositionLocalOf { mutableStateOf(Locale.getDefault()) }

/**
 * resId에 해당하는 문자열을 현재 설정된 Locale에 맞게 반환
 */
@Composable
fun localizedStringResource(@StringRes resId: Int): String {
    println("test_1")
    val context = LocalContext.current
    val currentLocale by LocalAppLocale.current

    val config = Configuration(context.resources.configuration).apply {
        setLocale(currentLocale)
    }

    val localizedContext = context.createConfigurationContext(config)
    return localizedContext.getString(resId)
}

/**
 * 앱 전체에 Locale 상태를 제공하는 Provider
 */
@Composable
fun AppLocaleProvider(content: @Composable () -> Unit) {
    val context = LocalContext.current
    println("test_2")
    // 앱 시작 시 저장된 언어 불러오기
    val localeState = remember {
        mutableStateOf(LocalizationManager.getCurrentLocale(context))
    }

    CompositionLocalProvider(LocalAppLocale provides localeState) {
        content()
    }
}