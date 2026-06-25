package com.l2b.vendor.feature.onboarding.data.di

import com.l2b.vendor.feature.onboarding.data.repository.OnboardingRepositoryImpl
import com.l2b.vendor.feature.onboarding.data.repository.VendorSessionRepositoryImpl
import com.l2b.vendor.feature.onboarding.domain.repository.OnboardingRepository
import com.l2b.vendor.feature.onboarding.domain.repository.VendorSessionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class OnboardingModule {

    @Binds
    @Singleton
    abstract fun bindOnboardingRepository(
        impl: OnboardingRepositoryImpl,
    ): OnboardingRepository

    @Binds
    @Singleton
    abstract fun bindVendorSessionRepository(
        impl: VendorSessionRepositoryImpl,
    ): VendorSessionRepository
}
