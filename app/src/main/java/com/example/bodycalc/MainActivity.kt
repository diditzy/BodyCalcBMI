package com.example.bodycalc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.bodycalc.core.ComposeApp
import com.example.bodycalc.ui.theme.BodyCalcTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BodyCalcTheme {
                ComposeApp()
            }
        }
    }
}
