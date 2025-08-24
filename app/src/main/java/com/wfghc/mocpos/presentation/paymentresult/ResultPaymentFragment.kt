package com.wfghc.mocpos.presentation.paymentresult

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.wfghc.mocpos.R
import com.wfghc.mocpos.databinding.FragmentResultPaymentBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ResultPaymentFragment : Fragment() {

    private var _binding: FragmentResultPaymentBinding? = null
    private val binding get() = _binding!!

    private val resultPaymentViewModel: ResultPaymentViewModel by viewModels()

    private val args: ResultPaymentFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResultPaymentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        resultPaymentViewModel.processTransactionResult(args.transactionResult)

        observeViewModel()
        setupListeners()
    }


    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            resultPaymentViewModel.uiState.collect { uiState ->
                binding.resultTitle.text = uiState.title
                binding.resultMessage.text = uiState.message

                if (uiState.iconResId != 0) {
                    val iconTint = if (uiState.transactionResult?.isApproved == true) {
                        ContextCompat.getColor(requireContext(), R.color.green_success)
                    } else {
                        ContextCompat.getColor(requireContext(), R.color.red_error)
                    }
                    binding.resultIcon.setImageResource(uiState.iconResId)
                    binding.resultIcon.setColorFilter(iconTint)
                }
            }
        }
    }

    private fun setupListeners() {
        binding.startNewSaleButton.setOnClickListener {
            findNavController().popBackStack(R.id.paymentFragment, false)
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