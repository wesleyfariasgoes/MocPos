package com.wfghc.mocpos.presentation.payment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wfghc.mocpos.domain.model.TransactionResult
import com.wfghc.mocpos.domain.repository.PaymentMethodEnum
import com.wfghc.mocpos.domain.usecase.PerformPaymentUseCase
import com.wfghc.mocpos.presentation.TransactionState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class PaymentViewModel @Inject constructor(
    private val performPaymentUseCase: PerformPaymentUseCase
): ViewModel() {
    private val _uiState = MutableStateFlow(PaymentUiState())
    val uiState: StateFlow<PaymentUiState> = _uiState.asStateFlow()

    private val _navigateToResult = MutableSharedFlow<TransactionResult>()
    val navigateToResult: SharedFlow<TransactionResult> = _navigateToResult.asSharedFlow()

    fun onAmountChanged(newAmount: String) {
        val filtered = newAmount.filter { it.isDigit() || it == '.' || it == ',' }
        val normalized = filtered.replace(',', '.')

        val parts = normalized.split(".")
        val finalAmount = if (parts.size > 2) {
            "${parts[0]}.${parts[1]}"
        } else if (parts.size == 2 && parts[1].length > 2) {
            "${parts[0]}.${parts[1].substring(0, 2)}"
        }
        else {
            normalized
        }
        _uiState.update { it.copy(amountInput = finalAmount,) }
    }

    fun onMethodSelected(method: PaymentMethodEnum) {
        _uiState.update { it.copy(selectedMethod = method) }
    }

    fun performPayment() {
        val amount = _uiState.value.amountInput.toDoubleOrNull()
        val method = _uiState.value.selectedMethod

        if (amount == null || method == null) {
            return
        }
        _uiState.update { it.copy(transactionState = TransactionState.PROCESSING) }

        viewModelScope.launch {
            val transactionResult: TransactionResult = performPaymentUseCase.execute(amount, method)
            _navigateToResult.emit(transactionResult)
            resetTransaction()
        }
    }

    fun resetTransaction() {
        _uiState.update {
            PaymentUiState(
                amountInput = "",
                selectedMethod = null,
                transactionState = TransactionState.INPUT
            )
        }
    }
}