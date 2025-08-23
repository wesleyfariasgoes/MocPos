package com.wfghc.mocpos.presentation.paymentresult

import com.wfghc.mocpos.domain.model.TransactionResult

data class ResultPaymentUiState(
    val transactionResult: TransactionResult? = null,
    val title: String = "",
    val message: String = "",
    val iconResId: Int = 0
)