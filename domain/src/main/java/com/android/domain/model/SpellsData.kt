package com.android.domain.model

data class SpellsData(
    val count: Int,
    val results: List<SpellsResultsData>,
)
class SpellsResultsData (
    val index: String,
    val name: String,
    val level: Int,
    val url: String
)
