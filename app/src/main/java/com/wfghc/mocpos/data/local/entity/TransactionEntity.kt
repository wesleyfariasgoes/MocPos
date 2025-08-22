package com.wfghc.mocpos.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val amount: Double,
    val paymentMethod: String,
    val isApproved: Boolean,
    val transactionTimestamp: Long = System.currentTimeMillis()
)
