package com.android.domain.repository

import com.android.domain.model.CreditScore
import kotlinx.coroutines.flow.StateFlow

interface CreditScoreRepository {
    val creditScore: StateFlow<RepositoryResult<CreditScore>>
    suspend fun getCreditScore()
    suspend fun getFetchSpells()
}