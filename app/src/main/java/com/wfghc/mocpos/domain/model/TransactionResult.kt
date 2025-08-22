package com.wfghc.mocpos.domain.model

data class TransactionResult(
    val amount: Double,
    val isApproved: Boolean,
    val transactionId: String? = null // Em um cenário real, teria um ID
)
