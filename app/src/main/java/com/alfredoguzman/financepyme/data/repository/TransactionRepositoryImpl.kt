package com.alfredoguzman.financepyme.data.repository


import com.alfredoguzman.financepyme.domain.model.Transaction
import com.alfredoguzman.financepyme.domain.repository.TransactionRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class TransactionRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : TransactionRepository {

    private val transactionCollection = firestore.collection("transactions")

    override suspend fun addTransaction(transaction: Transaction): Result<Unit> {
        return try {
            transactionCollection.document().set(transaction).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getTransactionsByBusiness(businessId: String): Flow<List<Transaction>> = callbackFlow {
        val subscription = transactionCollection
            .whereEqualTo("businessId", businessId)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                // Mapeamos los documentos de Firebase a nuestra Transaction de Dominio [cite: 2011-2023]
                val transactions = snapshot?.toObjects(Transaction::class.java) ?: emptyList()
                trySend(transactions)
            }
        awaitClose { subscription.remove() }
    }
}