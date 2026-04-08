package com.alfredoguzman.financepyme.domain.model

data class Transaction(
    val id: String = "",
    val businessId: String = "",
    val userId: String = "",
    val amount: Double = 0.0,
    val description: String = "",
    val type: TransactionType = TransactionType.EXPENSE,
    val categoryId: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

enum class TransactionType {
    INCOME, EXPENSE
}