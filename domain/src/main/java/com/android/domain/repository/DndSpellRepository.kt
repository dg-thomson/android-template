package com.android.domain.repository

import com.android.domain.model.DndSpell
import kotlinx.coroutines.flow.StateFlow

interface DndSpellRepository {
    val spell: StateFlow<RepositoryResult<DndSpell>>
    suspend fun getRandomSpell()
}
