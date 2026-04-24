package com.example.bodycalc.core

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.bodycalc.feature.bmi.InputScreen
import com.example.bodycalc.feature.bmi.ResultScreen

@Composable
fun ComposeApp() {
    val backStack = remember { mutableStateListOf<Route>(Route.Input) }

    CompositionLocalProvider(LocalBackStack provides backStack) {
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() }
        ) { route ->
            NavEntry(route) {
                when (route) {
                    is Route.Input -> InputScreen()
                    is Route.Result -> ResultScreen(result = route)
                }
            }
        }
    }
}
