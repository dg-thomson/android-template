package com.android.data.mapper

import com.android.data.model.CreditReportInfoJson
import com.android.data.model.SpellsJson
import com.android.data.model.SpellsResults
import com.android.domain.model.CreditReportInfo
import com.android.domain.model.SpellsData
import com.android.domain.model.SpellsResultsData

class SpellsListMapper {
    fun toDomain(spellsJson: SpellsJson): SpellsData =
        SpellsData(
            count = spellsJson.count,
            results = spellsJson.results.map {
                it.toData()
            }
        )

    private fun SpellsResults.toData(): SpellsResultsData = SpellsResultsData(
        index = index,
        name = name,
        level = level,
        url = url
    )
}