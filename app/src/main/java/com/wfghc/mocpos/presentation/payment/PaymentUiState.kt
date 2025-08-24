package com.wfghc.mocpos.presentation.payment

import com.wfghc.mocpos.domain.repository.PaymentMethodEnum
import com.wfghc.mocpos.presentation.TransactionState

data class PaymentUiState(
    val amountInput: String = "",
    val selectedMethod: PaymentMethodEnum? = null,
    val transactionState: TransactionState = TransactionState.INPUT
)