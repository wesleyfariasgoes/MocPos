package com.wfghc.mocpos.presentation.payment

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.mockpos.utils.CurrencyInputWatcher
import com.wfghc.mocpos.R
import com.wfghc.mocpos.databinding.FragmentPaymentBinding
import com.wfghc.mocpos.domain.repository.PaymentMethodEnum
import com.wfghc.mocpos.presentation.TransactionState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@AndroidEntryPoint
class PaymentFragment : Fragment() {

    private var _binding: FragmentPaymentBinding? = null
    private val binding get() = _binding!!

    private val paymentViewModel: PaymentViewModel by viewModels()
    private lateinit var currencyInputWatcher: CurrencyInputWatcher

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPaymentBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        currencyInputWatcher = CurrencyInputWatcher(binding.amountEditText)
        binding.amountEditText.addTextChangedListener(currencyInputWatcher)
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
                val action = PaymentFragmentDirections.actionPaymentFragmentToResultPaymentFragment(
                    transactionResult
                )
                findNavController().navigate(action)
            }
        }
    }

    private fun updateUi(uiState: PaymentUiState) {
        if (uiState.amountInput.isEmpty() && binding.amountEditText.text.toString().isNotEmpty()) {
            binding.amountEditText.setText("")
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
                val typedValue = TypedValue()
                binding.performPaymentButton.text = getString(R.string.processing_payment)
                context?.theme?.resolveAttribute(com.google.android.material.R.attr.colorPrimary, typedValue, true)
                val colorOnPrimary = typedValue.data
                binding.performPaymentButton.setTextColor(colorOnPrimary)
            }

            else -> {
                binding.performPaymentButton.text = getString(R.string.perform_payment_button)
            }
        }
    }

    private fun updateMethodButtonState(button: Button, isSelected: Boolean) {
        val context = button.context
        val typedValue = TypedValue()

        context.theme.resolveAttribute(com.google.android.material.R.attr.colorSurfaceVariant, typedValue, true)
        val colorSurfaceVariant = typedValue.data

        context.theme.resolveAttribute(com.google.android.material.R.attr.colorOnSurface, typedValue, true)
        val colorOnSurface = typedValue.data

        if (isSelected) {
            context.theme.resolveAttribute(com.google.android.material.R.attr.colorPrimary, typedValue, true)
            val colorPrimary = typedValue.data
            context.theme.resolveAttribute(com.google.android.material.R.attr.colorOnPrimary, typedValue, true)
            val colorOnPrimary = typedValue.data

            button.setBackgroundColor(colorPrimary)
            button.setTextColor(colorOnPrimary)
        } else {
            button.setBackgroundColor(colorSurfaceVariant)
            button.setTextColor(colorOnSurface)
        }
    }

    /**
     * Limpa a referência ao binding para evitar memory leaks quando a view do fragmento é destruída.
     */
    override fun onDestroyView() {
        super.onDestroyView()
        _binding?.amountEditText?.removeTextChangedListener(currencyInputWatcher)
        _binding = null
    }
}