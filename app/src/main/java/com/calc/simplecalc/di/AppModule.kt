package com.calc.simplecalc.di

import com.calc.simplecalc.repository.CalculationRepository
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
    fun provideCalculationRepository(): CalculationRepository {
        return CalculationRepository()
    }
}