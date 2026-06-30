package com.android.domain.repository

import com.android.domain.model.DndSpell
import com.android.domain.model.DndSpellSummary
import kotlinx.coroutines.flow.StateFlow

interface DndSpellRepository {
    val spell: StateFlow<RepositoryResult<DndSpell>>
    suspend fun getSpells(): RepositoryResult<List<DndSpellSummary>>
    suspend fun getSpell(index: String)
}
