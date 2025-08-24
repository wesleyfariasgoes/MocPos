package com.wfghc.mocpos.domain.usecase

import com.wfghc.mocpos.domain.model.TransactionResult
import com.wfghc.mocpos.domain.repository.PaymentMethodEnum
import com.wfghc.mocpos.domain.repository.PaymentRepository
import kotlinx.coroutines.delay
import javax.inject.Inject
import kotlin.random.Random

class PerformPaymentUseCase @Inject constructor(
    private val paymentRepository: PaymentRepository
) {
    suspend fun execute(amount: Double, paymentMethod: PaymentMethodEnum): TransactionResult {
        delay(Random.nextLong(2000, 3001))

        val isApproved = Random.nextDouble() < 0.80
        return paymentRepository.processPayment(amount, paymentMethod, isApproved)
    }
}