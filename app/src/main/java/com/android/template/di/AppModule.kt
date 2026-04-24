package com.android.template.di

import com.android.template.presentation.screen.creditScore.CreditScoreViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    // Viewmodel
    viewModel { CreditScoreViewModel(creditScoreRepository = get()) }
}