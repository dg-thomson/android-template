package com.android.data.repository

import com.android.data.api.ApiResult
import com.android.data.mapper.DndSpellMapper
import com.android.data.source.dndSpell.DndSpellRemoteDataSource
import com.android.domain.model.DndSpell
import com.android.domain.model.DndSpellSummary
import com.android.domain.repository.DndSpellRepository
import com.android.domain.repository.RepositoryResult
import io.github.aakira.napier.Napier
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

    override suspend fun getSpells(): RepositoryResult<List<DndSpellSummary>> =
        when (val result = dndSpellRemoteDataSource.getSpells()) {
            is ApiResult.Success -> {
                val summaries = result.data.results.map { dndSpellMapper.toSummaryDomain(it) }
                RepositoryResult.Success(summaries)
            }
            is ApiResult.ApiError.EmptyResponse -> {
                Napier.w("Empty spell list response")
                RepositoryResult.Error(Throwable("Empty Response"))
            }
            is ApiResult.ApiError.HttpError -> {
                Napier.w("HTTP Error ${result.code}: ${result.message}")
                RepositoryResult.Error(Throwable("HTTP Error ${result.code}: ${result.message}"), httpCode = result.code)
            }
            is ApiResult.ApiError.IOError -> {
                Napier.w("IO Error: ${result.message}")
                RepositoryResult.Error(Throwable("IO Error: ${result.message}", result.cause))
            }
            is ApiResult.ApiError.ResponseError -> {
                Napier.w("Response Error: ${result.message}")
                RepositoryResult.Error(Throwable("Response Error: ${result.message}", result.cause))
            }
        }

    override suspend fun getSpell(index: String) {
        apiCallToRepositoryResult(
            apiCall = { dndSpellRemoteDataSource.getSpell(index) },
            mapper = { dndSpellMapper.toDomain(it) },
            dispatcher = dispatcher,
        ).collect { result ->
            _spell.value = result
        }
    }
}
