package com.wfghc.mocpos.presentation.payment

import com.wfghc.mocpos.domain.repository.PaymentMethodEnum
import com.wfghc.mocpos.presentation.TransactionState

data class PaymentUiState(
    val amountInput: String = "", // O texto bruto inserido no campo de valor
    val selectedMethod: PaymentMethodEnum? = null, // O método de pagamento selecionado (Crédito ou Débito)
    val transactionState: TransactionState = TransactionState.INPUT // O estado atual da transação
)