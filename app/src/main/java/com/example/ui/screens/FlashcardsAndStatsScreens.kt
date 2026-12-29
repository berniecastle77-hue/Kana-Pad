package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.DeleteForever
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.model.GridStyle
import com.example.data.model.ThemePreference
import com.example.ui.KanaPadUiState
import com.example.ui.components.ProgressRingGauge
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.JapaneseGlyphFont

@Composable
fun FlashcardsScreen(
    uiState: KanaPadUiState,
    onUpdateKnownLevel: (String, Int) -> Unit,
    onSpeak: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val deck = remember { JapaneseDataset.vocabList }
    var currentIndex by remember { mutableIntStateOf(0) }
    var flipped by remember(currentIndex) { mutableStateOf(false) }

    val item = deck[currentIndex]
    val kanjiMode = uiState.prefs.kanjiModeInVocab

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 580.dp)
                .padding(bottom = 24.dp)
        ) {
            SubScreenTopBar(
                title = "Tarjetas de repaso",
                subtitle = "${currentIndex + 1} de ${deck.size} · ${uiState.vocabKnownCount} dominadas",
                onBack = onBack
            )

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 24.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .clickable { flipped = !flipped }
                    .testTag("flashcard_surface"),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Surface(
                        shape = RoundedCornerShape(99.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = item.contextTag,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(22.dp))
                    Text(
                        text = if (kanjiMode) item.kanjiForm else item.kanaForm,
                        fontFamily = JapaneseGlyphFont,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    IconButton(onClick = { onSpeak(item.kanaForm) }) {
                        Icon(
                            imageVector = Icons.Rounded.VolumeUp,
                            contentDescription = stringResource(R.string.cd_listen),
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(28.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    if (flipped) {
                        if (kanjiMode && item.kanjiForm != item.kanaForm) {
                            Text(
                                text = item.kanaForm,
                                fontFamily = JapaneseGlyphFont,
                                fontSize = 20.sp,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        Text(
                            text = item.romaji,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = item.meaning,
                            style = MaterialTheme.typography.headlineMedium,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        Text(
                            text = item.exampleSentenceJp,
                            fontFamily = JapaneseGlyphFont,
                            style = MaterialTheme.typography.bodyLarge,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = item.exampleSentenceEs,
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        Text(
                            text = "Toca la tarjeta para ver la respuesta",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        onUpdateKnownLevel(item.id, 1)
                        currentIndex = (currentIndex + 1) % deck.size
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f).testTag("flashcard_review_button")
                ) {
                    Icon(Icons.Rounded.Replay, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Repasar")
                }
                Button(
                    onClick = {
                        onUpdateKnownLevel(item.id, 2)
                        currentIndex = (currentIndex + 1) % deck.size
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.tertiary
                    ),
                    modifier = Modifier.weight(1f).testTag("flashcard_known_button")
                ) {
                    Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("La sé")
                }
            }
        }
    }
}

@Composable
fun StatsAndSettingsScreen(
    uiState: KanaPadUiState,
    onSetTheme: (ThemePreference) -> Unit,
    onSetShowRomaji: (Boolean) -> Unit,
    onSetKanjiMode: (Boolean) -> Unit,
    onSetSlowAudio: (Boolean) -> Unit,
    onSetGridStyle: (GridStyle) -> Unit,
    onResetProgress: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    var showResetConfirm by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
        ) {
            SubScreenTopBar(
                title = "Progreso y ajustes",
                subtitle = "100% guardado localmente en tu dispositivo",
                onBack = onBack
            )

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Text("Resumen de estudio", style = MaterialTheme.typography.titleMedium)
                            Spacer(modifier = Modifier.height(14.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                ProgressRingGauge(
                                    progress = uiState.totalMastered.toFloat() / uiState.totalChars,
                                    label = "Total",
                                    valueText = "${uiState.totalMastered}",
                                    accentColor = MaterialTheme.colorScheme.primary
                                )
                                ProgressRingGauge(
                                    progress = uiState.vocabKnownCount.toFloat() / JapaneseDataset.vocabList.size,
                                    label = "Palabras",
                                    valueText = "${uiState.vocabKnownCount}",
                                    accentColor = MaterialTheme.colorScheme.secondary
                                )
                                ProgressRingGauge(
                                    progress = (uiState.studyStats.streakDays / 7f).coerceIn(0f, 1f),
                                    label = "Racha",
                                    valueText = "${uiState.studyStats.streakDays}d",
                                    accentColor = MaterialTheme.colorScheme.tertiary
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    "Trazos dibujados: ${uiState.studyStats.totalStrokesDrawn}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    "Sesiones: ${uiState.studyStats.totalPracticeSessions}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text("Apariencia", style = MaterialTheme.typography.titleMedium)
                            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                                ThemePreference.entries.forEachIndexed { idx, pref ->
                                    SegmentedButton(
                                        selected = uiState.themePreference == pref,
                                        onClick = { onSetTheme(pref) },
                                        shape = SegmentedButtonDefaults.itemShape(idx, ThemePreference.entries.size),
                                        label = { Text(pref.label, maxLines = 1) }
                                    )
                                }
                            }

                            Text("Cuadrícula de escritura", style = MaterialTheme.typography.titleMedium)
                            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                                val quickGrids = listOf(GridStyle.GENKOYOSHI, GridStyle.CROSSHAIR, GridStyle.BLANK)
                                quickGrids.forEachIndexed { idx, style ->
                                    SegmentedButton(
                                        selected = uiState.gridStyle == style,
                                        onClick = { onSetGridStyle(style) },
                                        shape = SegmentedButtonDefaults.itemShape(idx, quickGrids.size),
                                        label = {
                                            Text(
                                                text = when (style) {
                                                    GridStyle.GENKOYOSHI -> "4×"
                                                    GridStyle.CROSSHAIR -> "Cruz"
                                                    else -> "Liso"
                                                },
                                                maxLines = 1
                                            )
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                    ) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Preferencias de estudio", style = MaterialTheme.typography.titleMedium)
                            SettingToggleRow(
                                title = "Mostrar Romaji",
                                subtitle = "Muestra la lectura fonética en tarjetas y cuadrículas",
                                checked = uiState.prefs.showRomaji,
                                onCheckedChange = onSetShowRomaji
                            )
                            SettingToggleRow(
                                title = "Modo Kanji en vocabulario",
                                subtitle = "Muestra Kanji con lectura Kana debajo",
                                checked = uiState.prefs.kanjiModeInVocab,
                                onCheckedChange = onSetKanjiMode
                            )
                            SettingToggleRow(
                                title = "Audio lento (estudio)",
                                subtitle = "Pronunciación japonesa más pausada al escuchar",
                                checked = uiState.prefs.slowAudio,
                                onCheckedChange = onSetSlowAudio
                            )
                        }
                    }
                }

                item {
                    OutlinedButton(
                        onClick = { showResetConfirm = true },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error
                        ),
                        modifier = Modifier.fillMaxWidth().testTag("reset_progress_button")
                    ) {
                        Icon(Icons.Rounded.DeleteForever, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Reiniciar todo el progreso local")
                    }
                }
            }
        }
    }

    if (showResetConfirm) {
        AlertDialog(
            onDismissRequest = { showResetConfirm = false },
            title = { Text("¿Reiniciar progreso?") },
            text = { Text("Se borrarán tus sellos hanko, favoritos, racha y récords guardados en este dispositivo.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        onResetProgress()
                        showResetConfirm = false
                    }
                ) {
                    Text("Reiniciar", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirm = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
private fun SettingToggleRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(text = title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
            Text(text = subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
