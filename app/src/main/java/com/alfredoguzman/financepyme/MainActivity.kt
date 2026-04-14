package com.alfredoguzman.financepyme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.alfredoguzman.financepyme.presentation.AddTransactionScreen
import com.alfredoguzman.financepyme.presentation.TransactionViewModel
import com.alfredoguzman.financepyme.ui.theme.FinancePYMETheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint // Hilt funcione
class MainActivity : ComponentActivity() {

    // Hilt crea el ViewModel p
    private val viewModel: TransactionViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinancePYMETheme {
                // Llamamos a tu pantalla real en lugar del Greeting
                AddTransactionScreen(viewModel = viewModel)
            }
        }
    }
}