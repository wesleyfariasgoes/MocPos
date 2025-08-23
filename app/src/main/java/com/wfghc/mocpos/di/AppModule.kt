package com.wfghc.mocpos.di

import com.wfghc.mocpos.data.repository.PaymentRepositoryImpl
import com.wfghc.mocpos.domain.usecase.PerformPaymentUseCase
import com.wfghc.mocpos.domain.repository.PaymentRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providePaymentRepository(
        paymentRepositoryImpl: PaymentRepositoryImpl
    ): PaymentRepository = paymentRepositoryImpl

    @Provides
    @Singleton
    fun providePerformPaymentUseCase(
        paymentRepository: PaymentRepository
    ): PerformPaymentUseCase = PerformPaymentUseCase(paymentRepository)
}