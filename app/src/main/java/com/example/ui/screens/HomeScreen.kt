package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Draw
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.content.JapaneseDataset
import com.example.data.model.ScriptType
import com.example.ui.KanaPadUiState
import com.example.ui.components.HankoBadge
import com.example.ui.components.ProgressRingGauge
import com.example.ui.theme.GoldAmber
import com.example.ui.theme.JapaneseGlyphFont

@Composable
fun HomeScreen(
    uiState: KanaPadUiState,
    onContinuePractice: (String) -> Unit,
    onOpenScript: (ScriptType) -> Unit,
    onOpenFreePad: () -> Unit,
    onOpenFlashcards: () -> Unit,
    onOpenRealKatakana: () -> Unit,
    onOpenStats: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lastChar = JapaneseDataset.findCharById(uiState.studyStats.lastPracticedCharId)
        ?: JapaneseDataset.hiraganaList.first()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    HankoBadge(
                        label = "書",
                        size = 42.dp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "KanaPad",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Estudio japonés offline",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(99.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocalFireDepartment,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "${uiState.studyStats.streakDays} d",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                    IconButton(
                        onClick = onOpenStats,
                        modifier = Modifier.testTag("home_stats_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.BarChart,
                            contentDescription = stringResource(R.string.cd_stats),
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            item {
                val previewPainter = if (LocalInspectionMode.current) {
                    painterResource(R.drawable.img_hero_stationery)
                } else null

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("hero_continue_card"),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                    ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(196.dp)
                    ) {
                        AsyncImage(
                            model = R.drawable.img_hero_stationery,
                            contentDescription = "Escritorio japonés de caligrafía",
                            placeholder = previewPainter,
                            error = previewPainter,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        0.0f to Color(0xF2FBF7F0),
                                        0.55f to Color(0xCCFBF7F0),
                                        1.0f to Color(0x1AFBF7F0)
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = Color(0xFF1F1C18).copy(alpha = 0.08f)
                                ) {
                                    Text(
                                        text = "CONTINUAR TRAZADO",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFC83E2B),
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(verticalAlignment = Alignment.Bottom) {
                                    Text(
                                        text = lastChar.glyph,
                                        fontFamily = JapaneseGlyphFont,
                                        fontSize = 44.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF1F1C18)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.padding(bottom = 8.dp)) {
                                        Text(
                                            text = lastChar.romaji.uppercase(),
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF1F1C18)
                                        )
                                        Text(
                                            text = "${lastChar.script.label} · ${lastChar.strokeCount} trazos",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFF4A443C)
                                        )
                                    }
                                }
                            }

                            Button(
                                onClick = { onContinuePractice(lastChar.id) },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFC83E2B),
                                    contentColor = Color.White
                                ),
                                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
                                modifier = Modifier.testTag("continue_practice_button")
                            ) {
                                Text("Practicar ahora", fontWeight = FontWeight.SemiBold)
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                    )
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Tu progreso",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${uiState.studyStats.totalStrokesDrawn} trazos hechos",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            ProgressRingGauge(
                                progress = uiState.hiraganaMastered.toFloat() / JapaneseDataset.hiraganaList.size,
                                label = "Hiragana",
                                valueText = "${uiState.hiraganaMastered}/${JapaneseDataset.hiraganaList.size}",
                                accentColor = MaterialTheme.colorScheme.primary
                            )
                            ProgressRingGauge(
                                progress = uiState.katakanaMastered.toFloat() / JapaneseDataset.katakanaList.size,
                                label = "Katakana",
                                valueText = "${uiState.katakanaMastered}/${JapaneseDataset.katakanaList.size}",
                                accentColor = MaterialTheme.colorScheme.secondary
                            )
                            ProgressRingGauge(
                                progress = uiState.kanjiMastered.toFloat() / JapaneseDataset.kanjiList.size,
                                label = "Kanji N5",
                                valueText = "${uiState.kanjiMastered}/${JapaneseDataset.kanjiList.size}",
                                accentColor = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }
                }
            }

            item {
                Text(
                    text = "Cuadernos de caligrafía",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ScriptTrackCard(
                        glyph = "あ",
                        title = "Hiragana",
                        subtitle = "Silabario básico · 46 caracteres con guía animada",
                        progress = uiState.hiraganaMastered.toFloat() / JapaneseDataset.hiraganaList.size,
                        countLabel = "${uiState.hiraganaMastered} de 46 dominados",
                        accentColor = MaterialTheme.colorScheme.primary,
                        tag = "track_hiragana_card",
                        onClick = { onOpenScript(ScriptType.HIRAGANA) }
                    )
                    ScriptTrackCard(
                        glyph = "ア",
                        title = "Katakana",
                        subtitle = "Menús, konbini y préstamos · 46 caracteres",
                        progress = uiState.katakanaMastered.toFloat() / JapaneseDataset.katakanaList.size,
                        countLabel = "${uiState.katakanaMastered} de 46 dominados",
                        accentColor = MaterialTheme.colorScheme.secondary,
                        tag = "track_katakana_card",
                        onClick = { onOpenScript(ScriptType.KATAKANA) }
                    )
                    ScriptTrackCard(
                        glyph = "山",
                        title = "Kanji JLPT N5",
                        subtitle = "Números, naturaleza y conceptos · ${JapaneseDataset.kanjiList.size} kanji",
                        progress = uiState.kanjiMastered.toFloat() / JapaneseDataset.kanjiList.size,
                        countLabel = "${uiState.kanjiMastered} de ${JapaneseDataset.kanjiList.size} dominados",
                        accentColor = MaterialTheme.colorScheme.tertiary,
                        tag = "track_kanji_card",
                        onClick = { onOpenScript(ScriptType.KANJI) }
                    )
                }
            }

            item {
                Text(
                    text = "Herramientas rápidas",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickActionTile(
                        icon = Icons.Rounded.Draw,
                        title = "Pizarra libre",
                        subtitle = "Trazo abierto",
                        accent = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f).testTag("quick_free_pad"),
                        onClick = onOpenFreePad
                    )
                    QuickActionTile(
                        icon = Icons.Rounded.Storefront,
                        title = "Katakana real",
                        subtitle = "Konbini y menú",
                        accent = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(1f).testTag("quick_real_katakana"),
                        onClick = onOpenRealKatakana
                    )
                    QuickActionTile(
                        icon = Icons.Rounded.Style,
                        title = "Flashcards",
                        subtitle = "${uiState.vocabKnownCount} sabidas",
                        accent = GoldAmber,
                        modifier = Modifier.weight(1f).testTag("quick_flashcards"),
                        onClick = onOpenFlashcards
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
private fun ScriptTrackCard(
    glyph: String,
    title: String,
    subtitle: String,
    progress: Float,
    countLabel: String,
    accentColor: Color,
    tag: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag(tag),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(58.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(accentColor.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = glyph,
                    fontFamily = JapaneseGlyphFont,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = accentColor
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${(progress * 100).toInt()}%",
                        style = MaterialTheme.typography.labelLarge,
                        color = accentColor
                    )
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { progress.coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(99.dp)),
                    color = accentColor,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = countLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun QuickActionTile(
    icon: ImageVector,
    title: String,
    subtitle: String,
    accent: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accent,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}
