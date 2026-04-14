package com.alfredoguzman.financepyme.domain.usecase

import com.alfredoguzman.financepyme.domain.model.Transaction
import com.alfredoguzman.financepyme.domain.repository.TransactionRepository
import javax.inject.Inject

class AddTransactionUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction): Result<Unit> {
        if (transaction.amount <= 0) {
            return Result.failure(Exception("El monto debe ser mayor que cero"))
        }

        if (transaction.description.isBlank()) {
            return Result.failure(Exception("La descripción no puede estar en blanco"))

        }
        return repository.addTransaction(transaction)
    }
}




