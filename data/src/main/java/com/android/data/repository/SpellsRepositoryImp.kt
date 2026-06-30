package com.android.data.repository

import android.util.Log
import com.android.data.mapper.CreditScoreMapper
import com.android.data.mapper.SpellsListMapper
import com.android.data.source.creditScore.CreditScoreRemoteDataSource
import com.android.data.source.creditScore.SpellsListDataSource
import com.android.domain.model.CreditScore
import com.android.domain.model.SpellsData
import com.android.domain.repository.RepositoryResult
import com.android.domain.repository.SpellRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SpellsRepositoryImp(
    private val spellsListDataSource: SpellsListDataSource,
    private val spellsListMapper: SpellsListMapper,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO,
) : SpellRepository {
    private val _spells = MutableStateFlow<RepositoryResult<SpellsData>>(RepositoryResult.Loading())
    override val spells: StateFlow<RepositoryResult<SpellsData>> = _spells.asStateFlow()

    override suspend fun getFetchSpells() {
        apiCallToRepositoryResult(
            apiCall = { spellsListDataSource.getSpellsList() },
            mapper = { spellsListMapper.toDomain(it) },
            dispatcher = dispatcher,
            ).collect { result ->
            _spells.value = result
            Log.d("test" ,result.toString())
            }
    }
}