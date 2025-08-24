package com.wfghc.mocpos.presentation.info

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.wfghc.mocpos.BuildConfig
import com.wfghc.mocpos.R
import com.wfghc.mocpos.databinding.FragmentInfoBinding
import com.wfghc.mocpos.databinding.FragmentPaymentBinding

class InfoFragment : Fragment() {

    private var _binding: FragmentInfoBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInfoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.appTitle.text = BuildConfig.APP_DISPLAY_NAME
        binding.appVersion.text = getString(R.string.app_info_version, BuildConfig.VERSION_NAME)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}