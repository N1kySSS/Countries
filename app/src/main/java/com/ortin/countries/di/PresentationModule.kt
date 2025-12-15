package com.ortin.countries.di

import com.ortin.countries.presentation.viewModel.MainScreenViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val presentationModule = module {
    viewModel<MainScreenViewModel> { MainScreenViewModel(get()) }
}
