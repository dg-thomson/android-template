package com.android.domain.repository

import com.android.domain.model.CreditScore
import com.android.domain.model.SpellsData
import kotlinx.coroutines.flow.StateFlow

interface SpellRepository {
    val spells: StateFlow<RepositoryResult<SpellsData>>
    suspend fun getFetchSpells()
}