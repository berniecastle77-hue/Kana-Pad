package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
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
import com.example.ui.components.HankoBadge
import com.example.ui.components.SubScreenTopBar
import com.example.ui.theme.JapaneseGlyphFont
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WordBuilderScreen(
    onSpeak: (String) -> Unit,
    onFinishGame: (Int) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    var seed by remember { mutableIntStateOf(0) }
    val rounds = remember(seed) {
        JapaneseDataset.vocabList
            .filter { it.kanaForm.length in 2..5 }
            .shuffled()
            .take(6)
    }

    var idx by remember(seed) { mutableIntStateOf(0) }
    var score by remember(seed) { mutableIntStateOf(0) }
    var finished by remember(seed) { mutableStateOf(false) }
    var roundStatus by remember(seed, idx) { mutableStateOf<String?>(null) }

    val targetWord = rounds.getOrNull(idx)
    val tilePool = remember(seed, idx) {
        if (targetWord == null) emptyList()
        else {
            val realChars = targetWord.kanaForm.map { it.toString() }
            val extraPool = listOf("あ", "い", "う", "か", "し", "ん", "ア", "イ", "ン", "ト", "ラ", "ー")
                .filterNot { it in realChars }
                .shuffled()
                .take(2)
            (realChars + extraPool).shuffled().mapIndexed { i, s -> i to s }
        }
    }
    val chosenIndices = remember(seed, idx) { mutableStateListOf<Int>() }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .padding(bottom = 24.dp)
        ) {
            SubScreenTopBar(
                title = "Arma la palabra",
                subtitle = if (!finished) "Palabra ${idx + 1} de ${rounds.size}" else "Resultado",
                onBack = onBack,
                actions = {
                    Surface(
                        shape = RoundedCornerShape(99.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer
                    ) {
                        Text(
                            text = "$score pts",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            )

            if (finished || targetWord == null) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    HankoBadge(label = "語", size = 84.dp, color = MaterialTheme.colorScheme.tertiary)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("¡Buen trabajo!", style = MaterialTheme.typography.headlineMedium)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Puntuación: $score pts", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = { seed++ }, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Jugar otra vez")
                    }
                }
            } else {
                val builtWord = chosenIndices.mapNotNull { ci -> tilePool.find { it.first == ci }?.second }.joinToString("")

                Spacer(modifier = Modifier.height(16.dp))
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer
                        ) {
                            Text(
                                text = targetWord.contextTag,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = targetWord.meaning,
                            style = MaterialTheme.typography.headlineMedium,
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = targetWord.romaji,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        IconButton(onClick = { onSpeak(targetWord.kanaForm) }) {
                            Icon(
                                imageVector = Icons.Rounded.VolumeUp,
                                contentDescription = stringResource(R.string.cd_listen),
                                tint = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Answer slot
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(
                        1.5.dp,
                        when (roundStatus) {
                            "ok" -> MaterialTheme.colorScheme.tertiary
                            "wrong" -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.outline
                        }
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .height(74.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = builtWord.ifBlank { "Toca las fichas abajo…" },
                            fontFamily = JapaneseGlyphFont,
                            fontSize = if (builtWord.isBlank()) 15.sp else 30.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (builtWord.isBlank()) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface
                        )
                        if (chosenIndices.isNotEmpty() && roundStatus != "ok") {
                            IconButton(onClick = {
                                chosenIndices.removeAt(chosenIndices.lastIndex)
                                roundStatus = null
                            }) {
                                Icon(Icons.AutoMirrored.Rounded.Backspace, contentDescription = "Borrar último")
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Tile choices
                FlowRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    tilePool.forEach { (id, charStr) ->
                        val used = id in chosenIndices
                        Surface(
                            onClick = {
                                if (!used && roundStatus != "ok") {
                                    chosenIndices.add(id)
                                    roundStatus = null
                                }
                            },
                            enabled = !used,
                            shape = RoundedCornerShape(16.dp),
                            color = if (used) MaterialTheme.colorScheme.surfaceContainerHigh else MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.5.dp, if (used) MaterialTheme.colorScheme.outlineVariant else MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)),
                            modifier = Modifier.size(64.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = charStr,
                                    fontFamily = JapaneseGlyphFont,
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (used) MaterialTheme.colorScheme.outline else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                if (roundStatus == "wrong") {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Casi · respuesta correcta: ${targetWord.kanaForm}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (roundStatus != "ok") {
                        OutlinedButton(
                            onClick = {
                                chosenIndices.clear()
                                roundStatus = null
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Limpiar")
                        }
                        Button(
                            onClick = {
                                if (builtWord == targetWord.kanaForm) {
                                    roundStatus = "ok"
                                    score += 20
                                    onSpeak(targetWord.kanaForm)
                                } else {
                                    roundStatus = "wrong"
                                }
                            },
                            enabled = builtWord.isNotBlank(),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.weight(1f).testTag("word_builder_check")
                        ) {
                            Text("Comprobar")
                        }
                    } else {
                        Button(
                            onClick = {
                                if (idx < rounds.lastIndex) idx++ else {
                                    finished = true
                                    onFinishGame(score)
                                }
                            },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (idx < rounds.lastIndex) "Siguiente palabra" else "Ver resultado")
                        }
                    }
                }
            }
        }
    }
}

private data class MatchCard(
    val pairId: String,
    val display: String,
    val isJapanese: Boolean
)

@Composable
fun MemoryMatchScreen(
    onSpeak: (String) -> Unit,
    onFinishGame: (Int) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    var seed by remember { mutableIntStateOf(0) }
    val cards = remember(seed) {
        JapaneseDataset.hiraganaList.plus(JapaneseDataset.katakanaList)
            .shuffled()
            .take(6)
            .flatMap { ch ->
                listOf(
                    MatchCard(ch.id, ch.glyph, isJapanese = true),
                    MatchCard(ch.id, ch.romaji, isJapanese = false)
                )
            }
            .shuffled()
    }

    val matchedIds = remember(seed) { mutableStateListOf<String>() }
    val flippedIndices = remember(seed) { mutableStateListOf<Int>() }
    var moves by remember(seed) { mutableIntStateOf(0) }
    var score by remember(seed) { mutableIntStateOf(0) }
    var completed by remember(seed) { mutableStateOf(false) }

    LaunchedEffect(flippedIndices.size) {
        if (flippedIndices.size == 2) {
            val first = cards[flippedIndices[0]]
            val second = cards[flippedIndices[1]]
            moves++
            delay(480)
            if (first.pairId == second.pairId) {
                matchedIds.add(first.pairId)
                score += 20
                val jp = if (first.isJapanese) first.display else second.display
                onSpeak(jp)
                if (matchedIds.size == 6) {
                    val bonus = maxOf(0, (16 - moves) * 5)
                    score += bonus
                    completed = true
                    onFinishGame(score)
                }
            }
            flippedIndices.clear()
        }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .padding(horizontal = 20.dp, vertical = 6.dp)
        ) {
            SubScreenTopBar(
                title = "Parejas Kana",
                subtitle = "${matchedIds.size}/6 parejas · $moves intentos",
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

            Spacer(modifier = Modifier.height(14.dp))

            if (completed) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    HankoBadge(label = "勝", size = 84.dp, color = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("¡Todas las parejas encontradas!", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Completado en $moves intentos · $score pts", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = { seed++ }, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Jugar otra vez")
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    itemsIndexed(cards) { index, card ->
                        val isMatched = card.pairId in matchedIds
                        val isFaceUp = isMatched || index in flippedIndices
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(0.92f)
                                .clip(RoundedCornerShape(18.dp))
                                .clickable(enabled = !isFaceUp && flippedIndices.size < 2) {
                                    flippedIndices.add(index)
                                },
                            shape = RoundedCornerShape(18.dp),
                            color = when {
                                isMatched -> MaterialTheme.colorScheme.tertiaryContainer
                                isFaceUp -> MaterialTheme.colorScheme.surfaceContainerLowest
                                else -> MaterialTheme.colorScheme.secondaryContainer
                            },
                            border = BorderStroke(
                                1.5.dp,
                                when {
                                    isMatched -> MaterialTheme.colorScheme.tertiary
                                    isFaceUp -> MaterialTheme.colorScheme.primary
                                    else -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f)
                                }
                            )
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = if (isFaceUp) card.display else "印",
                                    fontFamily = JapaneseGlyphFont,
                                    fontSize = if (!isFaceUp) 28.sp else if (card.isJapanese) 34.sp else 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = when {
                                        isMatched -> MaterialTheme.colorScheme.onTertiaryContainer
                                        isFaceUp -> MaterialTheme.colorScheme.onSurface
                                        else -> MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.55f)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
