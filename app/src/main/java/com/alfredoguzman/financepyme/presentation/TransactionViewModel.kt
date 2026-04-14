package com.alfredoguzman.financepyme.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alfredoguzman.financepyme.domain.model.Transaction
import com.alfredoguzman.financepyme.domain.usecase.AddTransactionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val addTransactionUseCase: AddTransactionUseCase
) : ViewModel () {

    private val _state = MutableStateFlow<TransactionState>(TransactionState.Idle)
    val state: StateFlow<TransactionState> = _state

    fun addTransaction(transaction: Transaction) {
        viewModelScope.launch {
            _state.value = TransactionState.Loading
            val result = addTransactionUseCase(transaction)
            result.onSuccess {
                _state.value = TransactionState.Success
            }.onFailure {
                _state.value = TransactionState.Error(it.message ?: "Error desconocido")
            }
        }
    }
}

sealed class TransactionState {
    object Idle : TransactionState()
    object Loading : TransactionState()
    object Success : TransactionState()
    data class Error(val message: String) : TransactionState()
}




