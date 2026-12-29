package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.content.JapaneseDataset
import com.example.data.content.StrokeGuideData
import com.example.data.model.GridStyle
import com.example.data.model.JapaneseChar
import com.example.data.model.ScriptType
import com.example.ui.KanaPadUiState
import com.example.ui.components.DrawnStroke
import com.example.ui.components.JapanesePracticeCanvas
import com.example.ui.components.MasteryStarsRow
import com.example.ui.components.StrokeEvaluation
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.evaluateUserStrokes
import com.example.ui.theme.BrushInkColors
import com.example.ui.theme.JapaneseGlyphFont

@Composable
fun DrawingStudioScreen(
    charId: String,
    queueIds: List<String>,
    uiState: KanaPadUiState,
    onNavigateChar: (String) -> Unit,
    onBack: () -> Unit,
    onSpeak: (String) -> Unit,
    onToggleFavorite: (JapaneseChar) -> Unit,
    onSavePractice: (JapaneseChar, Int, Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val haptics = LocalHapticFeedback.current
    val char = remember(charId) {
        JapaneseDataset.findCharById(charId) ?: JapaneseDataset.hiraganaList.first()
    }
    val guideStrokes = remember(char.glyph) { StrokeGuideData.getStrokes(char.glyph) }
    val progress = uiState.charProgress[char.id]
    val effectiveQueue = remember(queueIds, char.script) {
        queueIds.ifEmpty { JapaneseDataset.charactersByScript(char.script).map { it.id } }
    }
    val currentIndex = effectiveQueue.indexOf(char.id).coerceAtLeast(0)

    val drawnStrokes = remember(char.id) { mutableStateListOf<DrawnStroke>() }
    val activePoints = remember(char.id) { mutableStateListOf<Offset>() }

    var showTemplate by remember { mutableStateOf(true) }
    var showNumbers by remember { mutableStateOf(true) }
    var brushColorIndex by remember { mutableIntStateOf(0) }
    var brushWidthDp by remember { mutableFloatStateOf(12f) }
    var playTrigger by remember(char.id) { mutableIntStateOf(0) }
    var evaluation by remember(char.id) { mutableStateOf<StrokeEvaluation?>(null) }

    val selectedBrushColor = if (brushColorIndex == 0) {
        MaterialTheme.colorScheme.onSurface
    } else {
        BrushInkColors[brushColorIndex]
    }

    val targetStrokeCount = if (guideStrokes.isNotEmpty()) guideStrokes.size else char.strokeCount

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp)
        ) {
            SubScreenTopBar(
                title = "${char.script.label} · ${char.group}",
                subtitle = "Carácter ${currentIndex + 1} de ${effectiveQueue.size}",
                onBack = onBack,
                actions = {
                    IconButton(
                        onClick = { onSpeak(char.glyph) },
                        modifier = Modifier.testTag("studio_audio_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.VolumeUp,
                            contentDescription = stringResource(R.string.cd_listen),
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                    IconButton(
                        onClick = { onToggleFavorite(char) },
                        modifier = Modifier.testTag("studio_favorite_button")
                    ) {
                        Icon(
                            imageVector = if (progress?.isFavorite == true) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                            contentDescription = stringResource(R.string.cd_favorite),
                            tint = if (progress?.isFavorite == true) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            )

            // Character Info Strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = char.glyph,
                            fontFamily = JapaneseGlyphFont,
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = if (char.script == ScriptType.KANJI) char.meaning else char.romaji.uppercase(),
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (char.script == ScriptType.KANJI)
                                    "On: ${char.onyomi} · Kun: ${char.kunyomi}"
                                else
                                    "$targetStrokeCount trazos · Romaji: ${char.romaji}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                Column(horizontalAlignment = Alignment.End) {
                    MasteryStarsRow(stars = progress?.masteryStars ?: 0, starSize = 18.dp)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${drawnStrokes.size}/$targetStrokeCount trazos",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Main Interactive Washi Handwriting Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                JapanesePracticeCanvas(
                    glyphTemplate = char.glyph,
                    guideStrokes = guideStrokes,
                    drawnStrokes = drawnStrokes,
                    activeStrokePoints = activePoints,
                    brushColor = selectedBrushColor,
                    brushWidthDp = brushWidthDp,
                    gridStyle = uiState.gridStyle,
                    showTemplate = showTemplate,
                    showStrokeNumbers = showNumbers,
                    playAnimationTrigger = playTrigger,
                    onStrokeStart = { pt ->
                        evaluation = null
                        activePoints.clear()
                        activePoints.add(pt)
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    },
                    onStrokeDrag = { pt ->
                        activePoints.add(pt)
                    },
                    onStrokeEnd = {
                        if (activePoints.isNotEmpty()) {
                            drawnStrokes.add(
                                DrawnStroke(
                                    points = activePoints.toList(),
                                    color = selectedBrushColor,
                                    widthPx = brushWidthDp
                                )
                            )
                            activePoints.clear()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Evaluation Feedback Banner
            AnimatedVisibility(visible = evaluation != null) {
                evaluation?.let { eval ->
                    val bannerColor = when (eval.stars) {
                        3 -> MaterialTheme.colorScheme.tertiaryContainer
                        2 -> MaterialTheme.colorScheme.secondaryContainer
                        else -> MaterialTheme.colorScheme.primaryContainer
                    }
                    val contentColor = when (eval.stars) {
                        3 -> MaterialTheme.colorScheme.onTertiaryContainer
                        2 -> MaterialTheme.colorScheme.onSecondaryContainer
                        else -> MaterialTheme.colorScheme.onPrimaryContainer
                    }
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 4.dp)
                            .testTag("studio_eval_banner"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = bannerColor)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${eval.accuracyPercent}% de precisión",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = contentColor
                                )
                                Text(
                                    text = eval.feedback,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = contentColor
                                )
                            }
                            MasteryStarsRow(stars = eval.stars, starSize = 22.dp)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Canvas Tool Action Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilledTonalIconButton(
                        onClick = { playTrigger++ },
                        modifier = Modifier.testTag("studio_play_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = stringResource(R.string.cd_play_strokes)
                        )
                    }
                    FilledTonalIconButton(
                        onClick = {
                            if (showTemplate && showNumbers) {
                                showNumbers = false
                            } else if (showTemplate) {
                                showTemplate = false
                            } else {
                                showTemplate = true
                                showNumbers = true
                            }
                        },
                        modifier = Modifier.testTag("studio_guide_toggle")
                    ) {
                        Icon(
                            imageVector = if (showTemplate) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                            contentDescription = stringResource(R.string.cd_toggle_guide)
                        )
                    }
                    FilledTonalIconButton(
                        onClick = {
                            if (drawnStrokes.isNotEmpty()) {
                                drawnStrokes.removeAt(drawnStrokes.lastIndex)
                                evaluation = null
                            }
                        },
                        modifier = Modifier.testTag("studio_undo_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Undo,
                            contentDescription = stringResource(R.string.cd_undo)
                        )
                    }
                    FilledTonalIconButton(
                        onClick = {
                            drawnStrokes.clear()
                            activePoints.clear()
                            evaluation = null
                        },
                        modifier = Modifier.testTag("studio_clear_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.DeleteOutline,
                            contentDescription = stringResource(R.string.cd_clear)
                        )
                    }
                }

                Button(
                    onClick = {
                        val result = evaluateUserStrokes(drawnStrokes, guideStrokes)
                        evaluation = result
                        if (result.stars > 0) {
                            onSavePractice(char, result.stars, drawnStrokes.size)
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    modifier = Modifier.testTag("studio_check_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Evaluar")
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Brush Color & Thickness Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        BrushInkColors.forEachIndexed { idx, color ->
                            val displayColor = if (idx == 0) MaterialTheme.colorScheme.onSurface else color
                            val isSelected = idx == brushColorIndex
                            Box(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .size(30.dp)
                                    .clip(CircleShape)
                                    .background(displayColor)
                                    .border(
                                        width = if (isSelected) 3.dp else 1.dp,
                                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                                        shape = CircleShape
                                    )
                                    .clickable { brushColorIndex = idx }
                            )
                        }
                    }
                    Slider(
                        value = brushWidthDp,
                        onValueChange = { brushWidthDp = it },
                        valueRange = 6f..22f,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Example Word & Kanji Hint Card
            if (char.exampleWord.isNotBlank() || char.hint.isNotBlank()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        if (char.hint.isNotBlank()) {
                            Text(
                                text = "Truco visual: ${char.hint}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                        if (char.exampleWord.isNotBlank()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(
                                        text = "EJEMPLO",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = char.exampleWord,
                                            fontFamily = JapaneseGlyphFont,
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "${char.exampleReading} · ${char.exampleMeaning}",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                IconButton(onClick = { onSpeak(char.exampleWord) }) {
                                    Icon(
                                        imageVector = Icons.Rounded.VolumeUp,
                                        contentDescription = stringResource(R.string.cd_listen),
                                        tint = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Previous / Next Navigation
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        if (currentIndex > 0) onNavigateChar(effectiveQueue[currentIndex - 1])
                    },
                    enabled = currentIndex > 0,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("studio_prev_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Anterior")
                }
                Button(
                    onClick = {
                        if (currentIndex < effectiveQueue.lastIndex) {
                            onNavigateChar(effectiveQueue[currentIndex + 1])
                        }
                    },
                    enabled = currentIndex < effectiveQueue.lastIndex,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("studio_next_button")
                ) {
                    Text("Siguiente")
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}
