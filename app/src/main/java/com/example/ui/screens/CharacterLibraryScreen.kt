package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Draw
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.content.JapaneseDataset
import com.example.data.local.CharacterProgressEntity
import com.example.data.model.JapaneseChar
import com.example.data.model.ScriptType
import com.example.ui.KanaPadUiState
import com.example.ui.components.MasteryStarsRow
import com.example.ui.theme.JapaneseGlyphFont

private enum class CharFilter(val label: String) {
    ALL("Todos"),
    PENDING("Por dominar"),
    FAVORITES("Favoritos")
}

@Composable
fun CharacterLibraryScreen(
    uiState: KanaPadUiState,
    onSelectScript: (ScriptType) -> Unit,
    onOpenCharacter: (JapaneseChar, List<JapaneseChar>) -> Unit,
    onOpenFreePad: () -> Unit,
    modifier: Modifier = Modifier
) {
    var activeFilter by remember { mutableStateOf(CharFilter.ALL) }
    val allForScript = remember(uiState.selectedScript) {
        JapaneseDataset.charactersByScript(uiState.selectedScript)
    }

    val filteredChars = remember(allForScript, uiState.charProgress, activeFilter) {
        when (activeFilter) {
            CharFilter.ALL -> allForScript
            CharFilter.PENDING -> allForScript.filter {
                (uiState.charProgress[it.id]?.masteryStars ?: 0) < 2
            }
            CharFilter.FAVORITES -> allForScript.filter {
                uiState.charProgress[it.id]?.isFavorite == true
            }
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 780.dp)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Práctica de trazos",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Toca cualquier carácter para abrir el lienzo",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                IconButton(
                    onClick = onOpenFreePad,
                    modifier = Modifier.testTag("library_free_pad_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Draw,
                        contentDescription = stringResource(R.string.cd_free_pad),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            SingleChoiceSegmentedButtonRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("script_selector_row")
            ) {
                ScriptType.entries.forEachIndexed { index, script ->
                    SegmentedButton(
                        selected = uiState.selectedScript == script,
                        onClick = { onSelectScript(script) },
                        shape = SegmentedButtonDefaults.itemShape(index, ScriptType.entries.size),
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            activeContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        ),
                        label = {
                            Text(
                                text = "${script.badge} ${script.label}",
                                maxLines = 1,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(vertical = 4.dp)
            ) {
                items(CharFilter.entries.size) { i ->
                    val filter = CharFilter.entries[i]
                    FilterChip(
                        selected = activeFilter == filter,
                        onClick = { activeFilter = filter },
                        label = { Text(filter.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        leadingIcon = if (filter == CharFilter.FAVORITES) {
                            {
                                Icon(
                                    imageVector = if (activeFilter == filter) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        } else null
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (filteredChars.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = if (activeFilter == CharFilter.FAVORITES) "心" else "完",
                            fontFamily = JapaneseGlyphFont,
                            fontSize = 52.sp,
                            color = MaterialTheme.colorScheme.outline
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (activeFilter == CharFilter.FAVORITES)
                                "Aún no tienes favoritos en ${uiState.selectedScript.label}"
                            else
                                "¡Ya dominaste todos los caracteres aquí!",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = if (uiState.selectedScript == ScriptType.KANJI) 106.dp else 76.dp),
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(top = 4.dp, bottom = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredChars, key = { it.id }) { ch ->
                        CharacterTile(
                            char = ch,
                            progress = uiState.charProgress[ch.id],
                            showRomaji = uiState.prefs.showRomaji,
                            onClick = { onOpenCharacter(ch, filteredChars) }
                        )
                    }
                    item(span = { GridItemSpan(maxLineSpan) }) {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun CharacterTile(
    char: JapaneseChar,
    progress: CharacterProgressEntity?,
    showRomaji: Boolean,
    onClick: () -> Unit
) {
    val stars = progress?.masteryStars ?: 0
    val isFav = progress?.isFavorite == true
    val borderColor = when {
        stars >= 3 -> MaterialTheme.colorScheme.tertiary.copy(alpha = 0.65f)
        stars >= 1 -> MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)
        else -> MaterialTheme.colorScheme.outlineVariant
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .border(1.dp, borderColor, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("char_tile_${char.id}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                if (isFav) {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .size(13.dp)
                            .align(Alignment.TopEnd)
                            .padding(end = 2.dp)
                    )
                }
                Text(
                    text = char.glyph,
                    fontFamily = JapaneseGlyphFont,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            if (showRomaji) {
                Text(
                    text = if (char.script == ScriptType.KANJI && char.meaning.isNotBlank()) {
                        char.meaning.substringBefore(" /")
                    } else {
                        char.romaji
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            MasteryStarsRow(stars = stars, starSize = 12.dp)
        }
    }
}
