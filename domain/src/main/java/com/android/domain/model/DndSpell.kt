package com.android.domain.model

data class DndSpell(
    val name: String,
    val level: Int,
    val school: String,
    val castingTime: String,
    val range: String,
    val duration: String,
    val concentration: Boolean,
    val description: String,
    val classes: String,
) {
    companion object {
        fun default() = DndSpell(
            name = "",
            level = 0,
            school = "",
            castingTime = "",
            range = "",
            duration = "",
            concentration = false,
            description = "",
            classes = "",
        )
    }
}
