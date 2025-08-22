package com.wfghc.mocpos.data.local.entity


data class TransactionEntity(
    val id: Long = 0,
    val amount: Double,
    val paymentMethod: String,
    val isApproved: Boolean,
    val transactionTimestamp: Long = System.currentTimeMillis()
)
