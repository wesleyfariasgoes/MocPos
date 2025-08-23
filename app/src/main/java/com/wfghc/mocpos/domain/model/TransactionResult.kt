package com.wfghc.mocpos.domain.model

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class TransactionResult(
    val amount: Double,
    val isApproved: Boolean,
    val transactionId: String? = null
): Parcelable
