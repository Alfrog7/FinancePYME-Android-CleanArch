package com.alfredoguzman.financepyme.domain.repository

import com.alfredoguzman.financepyme.domain.model.Transaction
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    suspend fun addTransaction(transaction: Transaction): Result<Unit>
    fun getTransactionsByBusiness(businessId: String): Flow<List<Transaction>>
}