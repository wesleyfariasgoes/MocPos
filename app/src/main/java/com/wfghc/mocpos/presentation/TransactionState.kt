package com.wfghc.mocpos.presentation

sealed class TransactionState {
    object INPUT : TransactionState()
    object PROCESSING : TransactionState()
    object APPROVED : TransactionState()
    object DECLINED : TransactionState()
}