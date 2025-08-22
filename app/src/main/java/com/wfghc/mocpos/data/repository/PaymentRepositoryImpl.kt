package com.wfghc.mocpos.data.repository

import com.wfghc.mocpos.data.local.dao.TransactionDao
import com.wfghc.mocpos.domain.model.TransactionResult
import com.wfghc.mocpos.domain.repository.PaymentMethod
import com.wfghc.mocpos.domain.repository.PaymentRepository
import kotlinx.coroutines.delay
import javax.inject.Inject
import kotlin.random.Random

class PaymentRepositoryImpl @Inject constructor(
    private val transactionDao: TransactionDao
): PaymentRepository {
    override suspend fun processPayment(amount: Double, paymentMethod: PaymentMethod): TransactionResult {
        // Simula um tempo de processamento de 2 a 3 segundos
        delay(Random.nextLong(2000, 3001))

        // Simula o resultado: 80% de chance de aprovação, 20% de chance de recusa
        val isApproved = Random.nextDouble() < 0.80

        // Retorna o resultado como uma entidade de domínio
        return TransactionResult(
            amount = amount,
            isApproved = isApproved,
            transactionId = if (isApproved) "TXN${System.currentTimeMillis()}" else null
        )
    }
}