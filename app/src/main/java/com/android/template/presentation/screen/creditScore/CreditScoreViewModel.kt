package com.android.template.presentation.screen.creditScore

import androidx.lifecycle.viewModelScope
import com.android.domain.model.CreditScore
import com.android.domain.repository.CreditScoreRepository
import com.android.domain.repository.RepositoryResult
import com.android.domain.repository.SpellRepository
import com.android.template.common.BaseViewModel
import kotlinx.coroutines.launch

class CreditScoreViewModel(
    private val creditScoreRepository: CreditScoreRepository,
    private val spellRepository: SpellRepository,
) : BaseViewModel<CreditScoreViewModelState>(CreditScoreViewModelState()) {
    init {
        start() // temporary
    }

    override fun start() {
        viewModelScope.launch { refreshCreditScore() }
        viewModelScope.launch { startCreditScoreListener() }
    }

    private suspend fun refreshCreditScore() {
        creditScoreRepository.getCreditScore()
        spellRepository.getFetchSpells()
    }

    private suspend fun startCreditScoreListener() {
        creditScoreRepository.creditScore.collect { result ->
            when (result) {
                is RepositoryResult.Loading -> {
                    setState { copy(loading = true) }
                }

                is RepositoryResult.Error -> {
                    setState { copy(loading = false, error = true) }
                }

                is RepositoryResult.Success -> {
                    setState {
                        copy(
                            creditScore = result.data,
                            error = false,
                            loading = false,
                        )
                    }
                }
            }
        }
    }


    fun handleUiEvent(event: CreditScoreUiEvent) {
        when (event) {
            is CreditScoreUiEvent.Refresh -> {
                viewModelScope.launch { refreshCreditScore() }
            }
        }
    }
}

sealed interface CreditScoreUiEvent {
    data object Refresh : CreditScoreUiEvent
}

data class CreditScoreViewModelState(
    val loading: Boolean = true,
    val error: Boolean = false,
    val creditScore: CreditScore = CreditScore.default(),
)
