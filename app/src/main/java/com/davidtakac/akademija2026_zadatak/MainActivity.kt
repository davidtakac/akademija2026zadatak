package com.davidtakac.akademija2026_zadatak

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.davidtakac.akademija2026_zadatak.ui.theme.Akademija2026_ZadatakTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Akademija2026_ZadatakTheme {
                TODO(
                    reason = """
                        Construct a ShoppingListViewModel using by viewModels and its Factory.
                        Using the ViewModel, get the shopping list only once.
                        Collect its state and based on its value show the ShoppingListScreen, ErrorScreen or LoadingScreen.
                        Get the shopping list when the user clicks the retry button in the ErrorScreen.
                    """.trimIndent()
                )
            }
        }
    }
}
