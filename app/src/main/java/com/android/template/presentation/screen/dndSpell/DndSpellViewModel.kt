package com.android.template.presentation.screen.dndSpell

import androidx.lifecycle.viewModelScope
import com.android.domain.model.DndSpell
import com.android.domain.repository.DndSpellRepository
import com.android.domain.repository.RepositoryResult
import com.android.template.common.BaseViewModel
import kotlinx.coroutines.launch

class DndSpellViewModel(
    private val dndSpellRepository: DndSpellRepository,
) : BaseViewModel<DndSpellViewModelState>(DndSpellViewModelState()) {
    init {
        start()
    }

    override fun start() {
        viewModelScope.launch { fetchSpell() }
        viewModelScope.launch { startSpellListener() }
    }

    private suspend fun fetchSpell() {
        dndSpellRepository.getRandomSpell()
    }

    private suspend fun startSpellListener() {
        dndSpellRepository.spell.collect { result ->
            when (result) {
                is RepositoryResult.Loading -> setState { copy(loading = true) }
                is RepositoryResult.Error -> setState {
                    copy(
                        loading = false,
                        error = when (result.httpCode) {
                            429 -> DndSpellError.RateLimit
                            else -> DndSpellError.Generic
                        },
                    )
                }
                is RepositoryResult.Success -> setState {
                    copy(spell = result.data, error = null, loading = false)
                }
            }
        }
    }

    fun handleUiEvent(event: DndSpellUiEvent) {
        when (event) {
            DndSpellUiEvent.Refresh -> viewModelScope.launch { fetchSpell() }
        }
    }
}

sealed interface DndSpellError {
    data object RateLimit : DndSpellError
    data object Generic : DndSpellError
}

sealed interface DndSpellUiEvent {
    data object Refresh : DndSpellUiEvent
}

data class DndSpellViewModelState(
    val loading: Boolean = true,
    val error: DndSpellError? = null,
    val spell: DndSpell = DndSpell.default(),
)
