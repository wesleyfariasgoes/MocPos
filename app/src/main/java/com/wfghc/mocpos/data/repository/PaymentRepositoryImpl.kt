package com.wfghc.mocpos.data.repository

import com.wfghc.mocpos.data.local.dao.TransactionDao
import com.wfghc.mocpos.domain.model.TransactionResult
import com.wfghc.mocpos.domain.repository.PaymentMethodEnum
import com.wfghc.mocpos.domain.repository.PaymentRepository
import kotlinx.coroutines.delay
import javax.inject.Inject
import kotlin.random.Random

class PaymentRepositoryImpl @Inject constructor(
    private val transactionDao: TransactionDao
): PaymentRepository {
    override suspend fun processPayment(amount: Double, paymentMethod: PaymentMethodEnum): TransactionResult {
        // Simula um tempo de processamento de 2 a 3 segundos
        delay(Random.nextLong(2000, 3001))

        // Simula o resultado: 80% de chance de aprovação, 20% de chance de recusa
        val isApproved = Random.nextDouble() < 0.80

        return TransactionResult(
            amount = amount,
            isApproved = isApproved,
            transactionId = if (isApproved) "TXN${System.currentTimeMillis()}" else null
        )
    }
}