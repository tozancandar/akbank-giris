package com.candar.akbankgiris

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.candar.akbankgiris.ui.theme.AkbankGirisTheme
import com.candar.akbankgiris.ui.screens.EntryScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AkbankGirisTheme {
                EntryScreen()
            }
        }
    }
}

