package com.android.data.mapper

import com.android.data.model.DndSpellDetailJson
import com.android.data.model.DndSpellSummaryJson
import com.android.domain.model.DndSpell
import com.android.domain.model.DndSpellSummary

class DndSpellMapper {
    fun toSummaryDomain(json: DndSpellSummaryJson): DndSpellSummary = DndSpellSummary(
        index = json.index,
        name = json.name,
        level = json.level,
    )

    fun toDomain(json: DndSpellDetailJson): DndSpell = DndSpell(
        name = json.name,
        level = json.level,
        school = json.school.name,
        castingTime = json.castingTime,
        range = json.range,
        duration = json.duration,
        concentration = json.concentration,
        description = json.desc.joinToString("\n\n"),
        classes = json.classes.joinToString(", ") { it.name },
    )
}
