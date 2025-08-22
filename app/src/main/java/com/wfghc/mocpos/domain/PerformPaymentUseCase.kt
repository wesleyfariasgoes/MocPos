package com.wfghc.mocpos.domain

import com.wfghc.mocpos.domain.model.TransactionResult
import com.wfghc.mocpos.domain.repository.PaymentMethod
import com.wfghc.mocpos.domain.repository.PaymentRepository
import javax.inject.Inject

class PerformPaymentUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend fun execute(amount: Double, paymentMethod: PaymentMethod): TransactionResult {
        return paymentRepository.processPayment(amount, paymentMethod)
    }
}