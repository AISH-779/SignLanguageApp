package com.example.signlanguageapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.signlanguageapp.navigation.NavGraph
import com.example.signlanguageapp.ui.theme.SignLanguageAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SignLanguageAppTheme {
                NavGraph()
            }

        }
    }
}