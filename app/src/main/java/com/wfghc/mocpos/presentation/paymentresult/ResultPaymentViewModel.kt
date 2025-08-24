package com.wfghc.mocpos.presentation.paymentresult

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wfghc.mocpos.R
import com.wfghc.mocpos.domain.model.TransactionResult
import com.wfghc.mocpos.domain.repository.PaymentMethodEnum
import com.wfghc.mocpos.domain.usecase.PerformPaymentUseCase
import com.wfghc.mocpos.presentation.TransactionState
import com.wfghc.mocpos.presentation.payment.PaymentUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale
import javax.inject.Inject
@HiltViewModel
class ResultPaymentViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle
): ViewModel() {
    private val _uiState = MutableStateFlow(ResultPaymentUiState())
    val uiState: StateFlow<ResultPaymentUiState> = _uiState.asStateFlow()


    fun processTransactionResult(result: TransactionResult) {
        viewModelScope.launch {
            val formattedAmount = NumberFormat.getCurrencyInstance(Locale("pt", "BR")).format(result.amount)
            if (result.isApproved) {
                _uiState.update {
                    it.copy(
                        transactionResult = result,
                        title = "Pagamento Aprovado!",
                        message = "O pagamento de $formattedAmount foi aprovado com sucesso.",
                        iconResId = R.drawable.ic_success
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        transactionResult = result,
                        title = "Pagamento Recusado!",
                        message = "O pagamento de $formattedAmount foi recusado. Por favor, tente novamente.",
                        iconResId = R.drawable.ic_error
                    )
                }
            }
        }
    }
}