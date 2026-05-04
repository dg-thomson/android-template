package com.android.template.presentation.screen.dndSpell

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.android.domain.model.DndSpell
import com.android.template.R
import com.android.template.presentation.screen.creditScore.components.ScreenLoading
import com.android.template.ui.theme.TemplateTheme
import com.android.template.ui.theme.creditScoreSize

@Composable
fun DndSpellScreen(
    uiState: DndSpellViewModelState,
    handleUiEvent: (DndSpellUiEvent) -> Unit,
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        AnimatedContent(
            targetState = uiState.loading,
            label = "LoadingAnimation",
            modifier = Modifier.fillMaxSize(),
        ) { isLoading ->
            if (isLoading) {
                ScreenLoading(modifier = Modifier.size(creditScoreSize))
            } else {
                val error = uiState.error
                if (error != null) {
                    DndSpellError(error = error, handleUiEvent = handleUiEvent)
                } else {
                    DndSpellContent(spell = uiState.spell, handleUiEvent = handleUiEvent)
                }
            }
        }
    }
}

@Composable
fun DndSpellContent(
    spell: DndSpell,
    handleUiEvent: (DndSpellUiEvent) -> Unit,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier =
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 16.dp),
    ) {
        Text(
            text = spell.name,
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text =
                if (spell.level == 0) {
                    stringResource(R.string.spell_level_cantrip)
                } else {
                    stringResource(R.string.spell_level, spell.level)
                },
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Text(
            text = spell.school,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(16.dp))
        SpellStatRow(label = stringResource(R.string.spell_casting_time), value = spell.castingTime)
        SpellStatRow(label = stringResource(R.string.spell_range), value = spell.range)
        SpellStatRow(label = stringResource(R.string.spell_duration), value = spell.duration)
        SpellStatRow(
            label = stringResource(R.string.spell_concentration),
            value = if (spell.concentration) stringResource(R.string.yes) else stringResource(R.string.no),
        )
        if (spell.classes.isNotEmpty()) {
            SpellStatRow(label = stringResource(R.string.spell_classes), value = spell.classes)
        }
        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = spell.description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { handleUiEvent(DndSpellUiEvent.Refresh) }) {
            Text(text = stringResource(R.string.random_spell))
        }
    }
}

@Composable
private fun SpellStatRow(
    label: String,
    value: String,
) {
    Row(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
        )
    }
}

@Composable
fun DndSpellError(
    error: DndSpellError,
    color: Color = MaterialTheme.colorScheme.onSurface,
    handleUiEvent: (DndSpellUiEvent) -> Unit,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier =
            Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
    ) {
        Text(
            text =
                stringResource(
                    when (error) {
                        DndSpellError.RateLimit -> R.string.error_dnd_spell_rate_limit
                        DndSpellError.Generic -> R.string.error_dnd_spell
                    },
                ),
            textAlign = TextAlign.Center,
            color = color,
            modifier = Modifier.fillMaxWidth(),
        )
        IconButton(onClick = { handleUiEvent(DndSpellUiEvent.Refresh) }) {
            Icon(
                imageVector = Icons.Default.Refresh,
                tint = color,
                contentDescription = stringResource(R.string.refresh_cd),
            )
        }
    }
}

@Preview
@Composable
fun PreviewDndSpellContent() {
    TemplateTheme(darkTheme = true) {
        Surface {
            DndSpellContent(
                spell =
                    DndSpell(
                        name = "Fireball",
                        level = 3,
                        school = "Evocation",
                        castingTime = "1 action",
                        range = "150 feet",
                        duration = "Instantaneous",
                        concentration = false,
                        description = "A bright streak flashes from your pointing finger to a point you choose...",
                        classes = "Sorcerer, Wizard",
                    ),
                handleUiEvent = {},
            )
        }
    }
}

@Preview
@Composable
fun PreviewDndSpellCantrip() {
    TemplateTheme(darkTheme = true) {
        Surface {
            DndSpellContent(
                spell =
                    DndSpell(
                        name = "Fire Bolt",
                        level = 0,
                        school = "Evocation",
                        castingTime = "1 action",
                        range = "120 feet",
                        duration = "Instantaneous",
                        concentration = false,
                        description = "You hurl a mote of fire at a creature or object within range.",
                        classes = "Sorcerer, Wizard",
                    ),
                handleUiEvent = {},
            )
        }
    }
}

@Preview
@Composable
fun PreviewDndSpellError() {
    TemplateTheme(darkTheme = true) {
        Surface {
            DndSpellError(error = DndSpellError.Generic, handleUiEvent = {})
        }
    }
}
