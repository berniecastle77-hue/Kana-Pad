package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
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
import com.example.ui.components.DrawnStroke
import com.example.ui.components.HankoBadge
import com.example.ui.components.JapanesePracticeCanvas
import com.example.ui.components.MasteryStarsRow
import com.example.ui.components.StrokeEvaluation
import com.example.ui.components.SubScreenTopBar
import com.example.ui.components.evaluateUserStrokes

@Composable
fun DrawQuizScreen(
    scriptFilter: ScriptType? = null,
    gridStyle: GridStyle = GridStyle.GENKOYOSHI,
    onSpeak: (String) -> Unit,
    onRecordPractice: (JapaneseChar, Int, Int) -> Unit,
    onFinishGame: (Int) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    var seed by remember { mutableIntStateOf(0) }
    val rounds = remember(scriptFilter, seed) {
        val pool = if (scriptFilter != null) JapaneseDataset.charactersByScript(scriptFilter) else JapaneseDataset.allCharacters
        pool.shuffled().take(5)
    }

    var idx by remember(seed) { mutableIntStateOf(0) }
    var totalScore by remember(seed) { mutableIntStateOf(0) }
    var revealed by remember(seed, idx) { mutableStateOf(false) }
    var evaluation by remember(seed, idx) { mutableStateOf<StrokeEvaluation?>(null) }
    var playTrigger by remember(seed, idx) { mutableIntStateOf(0) }
    var finished by remember(seed) { mutableStateOf(false) }

    val drawnStrokes = remember(seed, idx) { mutableStateListOf<DrawnStroke>() }
    val activePoints = remember(seed, idx) { mutableStateListOf<Offset>() }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp)
        ) {
            SubScreenTopBar(
                title = "Dibuja de memoria",
                subtitle = if (!finished) "Reto ${idx + 1} de ${rounds.size}" else "Completado",
                onBack = onBack,
                actions = {
                    Surface(
                        shape = RoundedCornerShape(99.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = "$totalScore pts",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            )

            if (finished) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 48.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    HankoBadge(label = "筆", size = 84.dp, color = MaterialTheme.colorScheme.secondary)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "¡Sesión completada!",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Puntuación: $totalScore puntos",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { seed++ },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Otro reto")
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(onClick = onBack, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                        Text("Volver a juegos")
                    }
                }
            } else {
                val target = rounds[idx]
                val guideStrokes = remember(target.glyph) { StrokeGuideData.getStrokes(target.glyph) }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = target.script.label.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (target.script == ScriptType.KANJI)
                                    "${target.meaning} (${target.romaji})"
                                else
                                    target.romaji.uppercase(),
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${target.strokeCount} trazos",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { onSpeak(target.glyph) }) {
                            Icon(
                                imageVector = Icons.Rounded.VolumeUp,
                                contentDescription = stringResource(R.string.cd_listen),
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                val inkColor = MaterialTheme.colorScheme.onSurface
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    JapanesePracticeCanvas(
                        glyphTemplate = target.glyph,
                        guideStrokes = guideStrokes,
                        drawnStrokes = drawnStrokes,
                        activeStrokePoints = activePoints,
                        brushColor = inkColor,
                        brushWidthDp = 12f,
                        gridStyle = gridStyle,
                        showTemplate = revealed,
                        showStrokeNumbers = revealed,
                        templateAlpha = 0.25f,
                        playAnimationTrigger = playTrigger,
                        onStrokeStart = { pt ->
                            if (!revealed) {
                                activePoints.clear()
                                activePoints.add(pt)
                            }
                        },
                        onStrokeDrag = { pt ->
                            if (!revealed) activePoints.add(pt)
                        },
                        onStrokeEnd = {
                            if (!revealed && activePoints.isNotEmpty()) {
                                drawnStrokes.add(
                                    DrawnStroke(activePoints.toList(), color = inkColor, widthPx = 12f)
                                )
                                activePoints.clear()
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                AnimatedVisibility(visible = evaluation != null) {
                    evaluation?.let { eval ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 4.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (eval.stars >= 2) MaterialTheme.colorScheme.tertiaryContainer
                                else MaterialTheme.colorScheme.primaryContainer
                            )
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
                                        text = "${eval.accuracyPercent}% de similitud",
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(text = eval.feedback, style = MaterialTheme.typography.bodyMedium)
                                }
                                MasteryStarsRow(stars = eval.stars, starSize = 20.dp)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilledTonalIconButton(
                            onClick = { if (!revealed && drawnStrokes.isNotEmpty()) drawnStrokes.removeAt(drawnStrokes.lastIndex) }
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.Undo, contentDescription = stringResource(R.string.cd_undo))
                        }
                        FilledTonalIconButton(
                            onClick = {
                                if (!revealed) {
                                    drawnStrokes.clear()
                                    activePoints.clear()
                                }
                            }
                        ) {
                            Icon(Icons.Rounded.DeleteOutline, contentDescription = stringResource(R.string.cd_clear))
                        }
                    }

                    if (!revealed) {
                        Button(
                            onClick = {
                                val res = evaluateUserStrokes(drawnStrokes, guideStrokes)
                                evaluation = res
                                revealed = true
                                playTrigger++
                                onSpeak(target.glyph)
                                val pts = res.stars * 20
                                totalScore += pts
                                if (res.stars > 0) onRecordPractice(target, res.stars, drawnStrokes.size)
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.testTag("draw_quiz_check_button")
                        ) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Comprobar y revelar")
                        }
                    } else {
                        Button(
                            onClick = {
                                if (idx < rounds.lastIndex) {
                                    idx++
                                } else {
                                    finished = true
                                    onFinishGame(totalScore)
                                }
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.testTag("draw_quiz_next_button")
                        ) {
                            Text(if (idx < rounds.lastIndex) "Siguiente" else "Finalizar")
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}
