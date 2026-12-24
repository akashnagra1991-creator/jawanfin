package com.example

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.ui.ForceFinanceHomeScreen
import com.example.ui.theme.BackgroundLight
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    val prefs = getSharedPreferences("jawan_finance_prefs", Context.MODE_PRIVATE)

    setContent {
      val systemDark = isSystemInDarkTheme()
      val savedTheme = prefs.getBoolean("is_dark_theme", systemDark)
      var isDarkTheme by remember { mutableStateOf(savedTheme) }

      MyApplicationTheme(darkTheme = isDarkTheme) {
        Surface(
          modifier = Modifier.fillMaxSize(),
          color = MaterialTheme.colorScheme.background
        ) {
          ForceFinanceHomeScreen(
            isDarkTheme = isDarkTheme,
            onToggleTheme = {
              val newTheme = !isDarkTheme
              isDarkTheme = newTheme
              prefs.edit().putBoolean("is_dark_theme", newTheme).apply()
            }
          )
        }
      }
    }
  }
}

