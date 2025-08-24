package com.wfghc.mocpos

import com.wfghc.mocpos.domain.model.TransactionResult
import com.wfghc.mocpos.domain.repository.PaymentMethodEnum
import com.wfghc.mocpos.domain.usecase.PerformPaymentUseCase
import com.wfghc.mocpos.presentation.TransactionState
import com.wfghc.mocpos.presentation.payment.PaymentViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@ExperimentalCoroutinesApi
class PaymentViewModelTest {
    private lateinit var viewModel: PaymentViewModel
    private val performPaymentUseCase: PerformPaymentUseCase = mockk()
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = PaymentViewModel(performPaymentUseCase)
    }

    @Test
    fun `onAmountChanged should update amountInput correctly`() = runTest {
        viewModel.onAmountChanged("150.00") // O watcher entrega o valor limpo com ponto
        assertEquals("150.00", viewModel.uiState.first().amountInput)

        viewModel.onAmountChanged("1234.56") // O watcher garante apenas 2 casas decimais
        assertEquals("1234.56", viewModel.uiState.first().amountInput)

        viewModel.onAmountChanged("abc") // O watcher já deveria limpar isso antes de passar, mas o ViewModel lida com isso.
        assertEquals("", viewModel.uiState.first().amountInput) // Garante que o ViewModel trata strings não numéricas
    }

    @Test
    fun `onMethodSelected should update selectedMethod`() = runTest {
        viewModel.onMethodSelected(PaymentMethodEnum.CREDIT)
        assertEquals(PaymentMethodEnum.CREDIT, viewModel.uiState.first().selectedMethod)

        viewModel.onMethodSelected(PaymentMethodEnum.DEBIT)
        assertEquals(PaymentMethodEnum.DEBIT, viewModel.uiState.first().selectedMethod)


    }

    @Test
    fun `performPayment should transition state to PROCESSING and emit navigation event on success`() = runTest {
        val amount = 100.00
        val paymentMethod = PaymentMethodEnum.CREDIT
        val expectedTransactionResult = TransactionResult(amount, true, "TXN_OK_123")

        // Configura o mock do UseCase para retornar um resultado de sucesso
        coEvery { performPaymentUseCase.execute(amount, paymentMethod) } returns expectedTransactionResult

        viewModel.onAmountChanged(amount.toString())
        viewModel.onMethodSelected(paymentMethod)

        assertEquals(TransactionState.INPUT, viewModel.uiState.first().transactionState)

        viewModel.performPayment()

        assertEquals(TransactionState.PROCESSING, viewModel.uiState.first().transactionState)

        val emittedResult = viewModel.navigateToResult.first()
        assertEquals(expectedTransactionResult, emittedResult)
        advanceUntilIdle()
        assertEquals(TransactionState.INPUT, viewModel.uiState.first().transactionState)
        assertEquals("", viewModel.uiState.first().amountInput)
        assertEquals(null, viewModel.uiState.first().selectedMethod)
    }

    @Test
    fun `performPayment should transition state to PROCESSING and emit navigation event on failure`() = runTest {
        val amount = 50.00
        val paymentMethod = PaymentMethodEnum.DEBIT
        val expectedTransactionResult = TransactionResult(amount, false, null)

        coEvery { performPaymentUseCase.execute(amount, paymentMethod) } returns expectedTransactionResult

        viewModel.onAmountChanged(amount.toString())
        viewModel.onMethodSelected(paymentMethod)

        viewModel.performPayment()

        assertEquals(TransactionState.PROCESSING, viewModel.uiState.first().transactionState)

        val emittedResult = viewModel.navigateToResult.first()
        assertEquals(expectedTransactionResult, emittedResult)

        advanceUntilIdle()

        assertEquals(TransactionState.INPUT, viewModel.uiState.first().transactionState)
    }

    @Test
    fun `resetTransaction should reset uiState`() = runTest {
        viewModel.onAmountChanged("123.45")
        viewModel.onMethodSelected(PaymentMethodEnum.CREDIT)
        assertEquals("123.45", viewModel.uiState.first().amountInput)
        assertEquals(PaymentMethodEnum.CREDIT, viewModel.uiState.first().selectedMethod)

        viewModel.resetTransaction()

        assertEquals(TransactionState.INPUT, viewModel.uiState.first().transactionState)
        assertEquals("", viewModel.uiState.first().amountInput)
        assertEquals(null, viewModel.uiState.first().selectedMethod)
    }
}