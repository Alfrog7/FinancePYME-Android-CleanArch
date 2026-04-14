package com.alfredoguzman.financepyme.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.alfredoguzman.financepyme.domain.model.Transaction
import com.alfredoguzman.financepyme.domain.model.TransactionType
import androidx.compose.foundation.layout.Arrangement

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTransactionScreen(
    viewModel: TransactionViewModel
) {

    //Estados para campos del texto
    var amount by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    //Estado del viewModel
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Nueva Transacción", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Monto") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val transaction = Transaction(
                    amount = amount.toDoubleOrNull() ?: 0.0,
                    description = description,
                    type = TransactionType.EXPENSE
                )
                viewModel.addTransaction(transaction)
            },
            modifier = Modifier.fillMaxWidth()
        ){
            Text(text = "Agregar Transacción")
        }
        when (state) {
            is TransactionState.Loading -> CircularProgressIndicator()
            is TransactionState.Success -> Text("✅ Guardado con éxito en Firebase", color = MaterialTheme.colorScheme.primary)
            is TransactionState.Error -> Text("❌ Error: ${(state as TransactionState.Error).message}", color = MaterialTheme.colorScheme.error)
            else -> {}
        }
    }
}