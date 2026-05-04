package com.android.data.repository

import com.android.data.mapper.DndSpellMapper
import com.android.data.source.dndSpell.DndSpellRemoteDataSource
import com.android.domain.model.DndSpell
import com.android.domain.repository.DndSpellRepository
import com.android.domain.repository.RepositoryResult
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DndSpellRepositoryImpl(
    private val dndSpellRemoteDataSource: DndSpellRemoteDataSource,
    private val dndSpellMapper: DndSpellMapper,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO,
) : DndSpellRepository {
    private val _spell = MutableStateFlow<RepositoryResult<DndSpell>>(RepositoryResult.Loading())
    override val spell: StateFlow<RepositoryResult<DndSpell>> = _spell.asStateFlow()

    override suspend fun getRandomSpell() {
        apiCallToRepositoryResult(
            apiCall = { dndSpellRemoteDataSource.getRandomSpell() },
            mapper = { dndSpellMapper.toDomain(it) },
            dispatcher = dispatcher,
        ).collect { result ->
            _spell.value = result
        }
    }
}
