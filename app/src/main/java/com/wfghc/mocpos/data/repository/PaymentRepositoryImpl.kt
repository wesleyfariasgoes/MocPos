package com.wfghc.mocpos.data.repository

import com.wfghc.mocpos.data.local.dao.TransactionDao
import com.wfghc.mocpos.data.local.entity.TransactionEntity
import com.wfghc.mocpos.domain.model.TransactionResult
import com.wfghc.mocpos.domain.repository.PaymentMethodEnum
import com.wfghc.mocpos.domain.repository.PaymentRepository
import javax.inject.Inject

class PaymentRepositoryImpl @Inject constructor(
    private val transactionDao: TransactionDao
): PaymentRepository {
    override suspend fun processPayment(
        amount: Double,
        paymentMethod: PaymentMethodEnum,
        isApproved: Boolean
    ): TransactionResult {


        val transactionEntity = TransactionEntity(
            amount = amount,
            paymentMethod = paymentMethod.name,
            isApproved = isApproved
        )

        val transactionId = transactionDao.insertTransaction(transactionEntity)

        return TransactionResult(
            amount = amount,
            isApproved = isApproved,
            transactionId = transactionId.toString()
        )
    }
}