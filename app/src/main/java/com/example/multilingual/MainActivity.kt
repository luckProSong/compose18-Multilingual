package com.example.multilingual

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppLocaleProvider {
                LanguageSwitcherScreen()
            }
        }
    }
}

@Composable
fun LanguageSwitcherScreen() {
    // CompositionLocal에서 언어 상태를 가져옴
    val currentLocaleState = LocalAppLocale.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = localizedStringResource(R.string.hello_message),
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(64.dp))
        val context = LocalContext.current
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(onClick = {
                LocalizationManager.saveLanguageCode(context, "ko")
                currentLocaleState.value = Locale.forLanguageTag("ko")
            }) {
                Text(text = localizedStringResource(R.string.button_korean))
            }
            Button(onClick = {
                LocalizationManager.saveLanguageCode(context, "en")
                currentLocaleState.value = Locale.forLanguageTag("en")
            }) {
                Text(text = localizedStringResource(R.string.button_english))
            }
            Button(onClick = {
                LocalizationManager.saveLanguageCode(context, "ja")
                currentLocaleState.value = Locale.forLanguageTag("ja")
            }) {
                Text(text = localizedStringResource(R.string.button_japanese))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LanguageSwitcherScreenPreview() {
    AppLocaleProvider {
        LanguageSwitcherScreen()
    }
}