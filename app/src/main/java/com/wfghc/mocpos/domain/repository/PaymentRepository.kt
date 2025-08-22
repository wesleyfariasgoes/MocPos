package com.wfghc.mocpos.domain.repository

import com.wfghc.mocpos.domain.model.TransactionResult

interface PaymentRepository {
    suspend fun processPayment(amount: Double, paymentMethod: PaymentMethod): TransactionResult
}

enum class PaymentMethod {
    CREDIT, DEBIT
}