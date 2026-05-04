package com.android.data.model

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class DndSpellListJson(
    val count: Int,
    val results: List<DndSpellSummaryJson>,
)

@JsonClass(generateAdapter = true)
data class DndSpellSummaryJson(
    val index: String,
    val name: String,
    val level: Int,
    val url: String,
)

@JsonClass(generateAdapter = true)
data class DndSpellDetailJson(
    val index: String,
    val name: String,
    val desc: List<String>,
    val range: String,
    val duration: String,
    val concentration: Boolean,
    @field:Json(name = "casting_time") val castingTime: String,
    val level: Int,
    val school: DndSchoolJson,
    val classes: List<DndApiReferenceJson>,
)

@JsonClass(generateAdapter = true)
data class DndSchoolJson(
    val index: String,
    val name: String,
)

@JsonClass(generateAdapter = true)
data class DndApiReferenceJson(
    val index: String,
    val name: String,
)
