package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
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
import com.example.data.model.JapaneseChar
import com.example.data.model.ScriptType
import com.example.ui.components.HankoBadge
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.JapaneseGlyphFont

private data class QuizQuestion(
    val target: JapaneseChar,
    val options: List<JapaneseChar>
)

private fun buildQuizQuestions(scriptFilter: ScriptType?, count: Int = 10): List<QuizQuestion> {
    val pool = if (scriptFilter != null) {
        JapaneseDataset.charactersByScript(scriptFilter)
    } else {
        JapaneseDataset.allCharacters
    }
    return pool.shuffled().take(count).map { target ->
        val sameScriptPool = JapaneseDataset.charactersByScript(target.script)
            .filter { it.id != target.id }
            .shuffled()
            .take(3)
        QuizQuestion(target = target, options = (sameScriptPool + target).shuffled())
    }
}

@Composable
fun QuickQuizScreen(
    initialScript: ScriptType? = null,
    onSpeak: (String) -> Unit,
    onFinishGame: (Int) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    var selectedFilter by remember { mutableStateOf(initialScript) }
    var sessionSeed by remember { mutableIntStateOf(0) }
    val questions = remember(selectedFilter, sessionSeed) { buildQuizQuestions(selectedFilter, 10) }

    var currentIdx by remember(selectedFilter, sessionSeed) { mutableIntStateOf(0) }
    var selectedAnswerId by remember(selectedFilter, sessionSeed) { mutableStateOf<String?>(null) }
    var score by remember(selectedFilter, sessionSeed) { mutableIntStateOf(0) }
    var streak by remember(selectedFilter, sessionSeed) { mutableIntStateOf(0) }
    var correctCount by remember(selectedFilter, sessionSeed) { mutableIntStateOf(0) }
    var finished by remember(selectedFilter, sessionSeed) { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .padding(bottom = 20.dp)
        ) {
            SubScreenTopBar(
                title = "Quiz rápido",
                subtitle = if (!finished) "Pregunta ${currentIdx + 1} de ${questions.size}" else "Resultado final",
                onBack = onBack,
                actions = {
                    Surface(
                        shape = RoundedCornerShape(99.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = "$score pts",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            )

            // Script filter row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                FilterChip(
                    selected = selectedFilter == null,
                    onClick = { selectedFilter = null },
                    label = { Text("Mixto") }
                )
                ScriptType.entries.forEach { st ->
                    FilterChip(
                        selected = selectedFilter == st,
                        onClick = { selectedFilter = st },
                        label = { Text(st.badge + " " + st.label.substringBefore(" ")) }
                    )
                }
            }

            if (finished) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    HankoBadge(
                        label = if (correctCount >= 8) "優" else "良",
                        size = 84.dp,
                        color = if (correctCount >= 8) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "$correctCount / ${questions.size} correctas",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Puntuación total: $score puntos",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { sessionSeed++ },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth().testTag("quiz_replay_button")
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Jugar otra vez")
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = onBack,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Volver a juegos")
                    }
                }
            } else {
                val question = questions[currentIdx]
                val answered = selectedAnswerId != null

                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { (currentIdx + 1).toFloat() / questions.size },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .height(6.dp)
                        .clip(RoundedCornerShape(99.dp))
                )

                Spacer(modifier = Modifier.height(20.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer
                            ) {
                                Text(
                                    text = question.target.script.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            if (streak >= 2) {
                                Text(
                                    text = "Racha ×$streak",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            IconButton(onClick = { onSpeak(question.target.glyph) }) {
                                Icon(
                                    imageVector = Icons.Rounded.VolumeUp,
                                    contentDescription = stringResource(R.string.cd_listen),
                                    tint = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }

                        Text(
                            text = question.target.glyph,
                            fontFamily = JapaneseGlyphFont,
                            fontSize = 86.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (question.target.script == ScriptType.KANJI)
                                "¿Cuál es su significado?"
                            else
                                "¿Cómo se lee este carácter?",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    question.options.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { option ->
                                val isSelected = selectedAnswerId == option.id
                                val isCorrect = option.id == question.target.id
                                val bgColor = when {
                                    answered && isCorrect -> MaterialTheme.colorScheme.tertiaryContainer
                                    answered && isSelected && !isCorrect -> MaterialTheme.colorScheme.primaryContainer
                                    else -> MaterialTheme.colorScheme.surfaceContainerLowest
                                }
                                val borderColor = when {
                                    answered && isCorrect -> MaterialTheme.colorScheme.tertiary
                                    answered && isSelected && !isCorrect -> MaterialTheme.colorScheme.primary
                                    else -> MaterialTheme.colorScheme.outlineVariant
                                }
                                val textColor = when {
                                    answered && isCorrect -> MaterialTheme.colorScheme.onTertiaryContainer
                                    answered && isSelected && !isCorrect -> MaterialTheme.colorScheme.onPrimaryContainer
                                    else -> MaterialTheme.colorScheme.onSurface
                                }

                                Surface(
                                    onClick = {
                                        if (!answered) {
                                            selectedAnswerId = option.id
                                            if (option.id == question.target.id) {
                                                streak++
                                                correctCount++
                                                score += 10 + (streak - 1) * 5
                                            } else {
                                                streak = 0
                                            }
                                            onSpeak(question.target.glyph)
                                        }
                                    },
                                    shape = RoundedCornerShape(16.dp),
                                    color = bgColor,
                                    border = BorderStroke(1.5.dp, borderColor),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(64.dp)
                                        .testTag("quiz_option_${option.id}")
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = if (question.target.script == ScriptType.KANJI)
                                                option.meaning
                                            else
                                                option.romaji,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = textColor,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                if (answered) {
                    Button(
                        onClick = {
                            if (currentIdx < questions.lastIndex) {
                                currentIdx++
                                selectedAnswerId = null
                            } else {
                                finished = true
                                onFinishGame(score)
                            }
                        },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .testTag("quiz_next_button")
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (currentIdx < questions.lastIndex) "Siguiente pregunta" else "Ver resultado")
                    }
                }
            }
        }
    }
}
