package com.wfghc.mocpos.presentation.payment

import android.os.Bundle
import android.text.Editable
import android.text.InputFilter
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.wfghc.mocpos.R
import com.wfghc.mocpos.databinding.FragmentPaymentBinding
import com.wfghc.mocpos.domain.repository.PaymentMethodEnum
import com.wfghc.mocpos.presentation.TransactionState
import com.wfghc.mocpos.utils.MoneyInputFilter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class PaymentFragment : Fragment() {

    private var _binding: FragmentPaymentBinding? = null
    private val binding get() = _binding!!

    private val paymentViewModel: PaymentViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPaymentBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.amountEditText.filters = arrayOf<InputFilter>(MoneyInputFilter())
        setupListeners()
        observeViewModel()

    }

    private fun setupListeners() {
        binding.amountEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                paymentViewModel.onAmountChanged(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        binding.creditButton.setOnClickListener {
            paymentViewModel.onMethodSelected(PaymentMethodEnum.CREDIT)
        }

        binding.debitButton.setOnClickListener {
            paymentViewModel.onMethodSelected(PaymentMethodEnum.DEBIT)
        }

        binding.performPaymentButton.setOnClickListener {
            paymentViewModel.performPayment()
        }
    }


    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            paymentViewModel.uiState.collect { uiState ->
                updateUi(uiState)
            }
        }


        viewLifecycleOwner.lifecycleScope.launch {
            paymentViewModel.navigateToResult.collectLatest { transactionResult ->
                val action = PaymentFragmentDirections.actionPaymentFragmentToPaymentResultFragment(
                    transactionResult
                )
                findNavController().navigate(action)
            }
        }
    }

    private fun updateUi(uiState: PaymentUiState) {
        if (binding.amountEditText.text.toString() != uiState.amountInput) {
            binding.amountEditText.setText(uiState.amountInput)
            binding.amountEditText.setSelection(uiState.amountInput.length) // Mantém o cursor no final
        }

        updateMethodButtonState(
            binding.creditButton,
            uiState.selectedMethod == PaymentMethodEnum.CREDIT
        )
        updateMethodButtonState(binding.debitButton, uiState.selectedMethod == PaymentMethodEnum.DEBIT)

        val isButtonEnabled = uiState.selectedMethod != null &&
                uiState.amountInput.toDoubleOrNull() != null &&
                uiState.transactionState != TransactionState.PROCESSING
        binding.performPaymentButton.isEnabled = isButtonEnabled

        when (uiState.transactionState) {
            TransactionState.PROCESSING -> {
                binding.performPaymentButton.text = getString(R.string.processing_payment)
            }

            else -> {
                binding.performPaymentButton.text = getString(R.string.perform_payment_button)
            }
        }
    }

    private fun updateMethodButtonState(button: Button, isSelected: Boolean) {
        val context = button.context
        if (isSelected) {
            button.setBackgroundColor(ContextCompat.getColor(context, R.color.colorPrimaryApp))
            button.setTextColor(ContextCompat.getColor(context, R.color.white))
        } else {
            button.setBackgroundColor(
                ContextCompat.getColor(context, R.color.neutral_button_text)
            )
            button.setTextColor(
                ContextCompat.getColor(context, R.color.button_text)
            )
        }
    }

    /**
     * Limpa a referência ao binding para evitar memory leaks quando a view do fragmento é destruída.
     */
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}