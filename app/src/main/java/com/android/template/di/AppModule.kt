package com.android.template.di

import com.android.template.navigation.DefaultNavigator
import com.android.template.navigation.NavBarViewModel
import com.android.template.navigation.Navigator
import com.android.template.presentation.screen.creditScore.CreditScoreViewModel
import com.android.template.presentation.screen.dndSpell.DndSpellViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single<Navigator> { DefaultNavigator() }
    viewModel { NavBarViewModel(navigator = get()) }
    viewModel { CreditScoreViewModel(creditScoreRepository = get()) }
    viewModel { DndSpellViewModel(dndSpellRepository = get()) }
}
