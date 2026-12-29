package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.GridStyle
import com.example.ui.components.DrawnStroke
import com.example.ui.components.JapanesePracticeCanvas
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.BrushInkColors
import com.example.ui.theme.JapaneseGlyphFont

@Composable
fun FreePadScreen(
    referenceText: String,
    referenceMeaning: String,
    initialGridStyle: GridStyle,
    onGridStyleChange: (GridStyle) -> Unit,
    onStrokeRecorded: () -> Unit,
    onSpeak: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val haptics = LocalHapticFeedback.current
    val drawnStrokes = remember { mutableStateListOf<DrawnStroke>() }
    val activePoints = remember { mutableStateListOf<Offset>() }
    var brushColorIndex by remember { mutableIntStateOf(0) }
    var brushWidthDp by remember { mutableFloatStateOf(9f) }

    val selectedColor = if (brushColorIndex == 0) {
        MaterialTheme.colorScheme.onSurface
    } else {
        BrushInkColors[brushColorIndex]
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
                .padding(bottom = 16.dp)
        ) {
            SubScreenTopBar(
                title = "Pizarra libre",
                subtitle = "${drawnStrokes.size} trazos en esta hoja",
                onBack = onBack,
                actions = {
                    FilledTonalIconButton(
                        onClick = { if (drawnStrokes.isNotEmpty()) drawnStrokes.removeAt(drawnStrokes.lastIndex) },
                        modifier = Modifier.testTag("freepad_undo_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.Undo, contentDescription = stringResource(R.string.cd_undo))
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    FilledTonalIconButton(
                        onClick = {
                            drawnStrokes.clear()
                            activePoints.clear()
                        },
                        modifier = Modifier.testTag("freepad_clear_button")
                    ) {
                        Icon(Icons.Rounded.DeleteOutline, contentDescription = stringResource(R.string.cd_clear))
                    }
                }
            )

            if (referenceText.isNotBlank()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = referenceText,
                                fontFamily = JapaneseGlyphFont,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            if (referenceMeaning.isNotBlank()) {
                                Text(
                                    text = referenceMeaning,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f)
                                )
                            }
                        }
                        IconButton(onClick = { onSpeak(referenceText) }) {
                            Icon(
                                imageVector = Icons.Rounded.VolumeUp,
                                contentDescription = stringResource(R.string.cd_listen),
                                tint = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }

            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(GridStyle.entries.size) { idx ->
                    val style = GridStyle.entries[idx]
                    FilterChip(
                        selected = initialGridStyle == style,
                        onClick = { onGridStyleChange(style) },
                        label = { Text(style.label) }
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(horizontal = 20.dp, vertical = 6.dp)
            ) {
                JapanesePracticeCanvas(
                    glyphTemplate = "",
                    guideStrokes = emptyList(),
                    drawnStrokes = drawnStrokes,
                    activeStrokePoints = activePoints,
                    brushColor = selectedColor,
                    brushWidthDp = brushWidthDp,
                    gridStyle = initialGridStyle,
                    showTemplate = false,
                    showStrokeNumbers = false,
                    isSquare = false,
                    onStrokeStart = { pt ->
                        activePoints.clear()
                        activePoints.add(pt)
                        haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    },
                    onStrokeDrag = { pt -> activePoints.add(pt) },
                    onStrokeEnd = {
                        if (activePoints.isNotEmpty()) {
                            drawnStrokes.add(
                                DrawnStroke(
                                    points = activePoints.toList(),
                                    color = selectedColor,
                                    widthPx = brushWidthDp
                                )
                            )
                            activePoints.clear()
                            onStrokeRecorded()
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 6.dp),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 8.dp),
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
                        valueRange = 4f..22f,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
