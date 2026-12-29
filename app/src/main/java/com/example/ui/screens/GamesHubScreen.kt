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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.ui.KanaPadUiState
import com.example.ui.OverlayScreen
import com.example.ui.theme.GoldAmber

@Composable
fun GamesHubScreen(
    uiState: KanaPadUiState,
    onOpenGame: (OverlayScreen) -> Unit,
    modifier: Modifier = Modifier
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_games_banner)
    } else null

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "Minijuegos",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Refuerza lectura, escritura y memoria jugando",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                    ) {
                        AsyncImage(
                            model = R.drawable.img_games_banner,
                            contentDescription = "Tablillas ema y origami japonés",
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
                                        0.0f to Color(0xF0FBF7F0),
                                        0.6f to Color(0xB8FBF7F0),
                                        1.0f to Color(0x10FBF7F0)
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "ENTRENAMIENTO DIARIO",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFC83E2B),
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "4 modos interactivos\n100% offline",
                                style = MaterialTheme.typography.titleLarge,
                                color = Color(0xFF1F1C18)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Supera tu mejor puntuación",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF4A443C)
                            )
                        }
                    }
                }
            }

            item {
                GameModeCard(
                    icon = Icons.Rounded.Quiz,
                    title = "Quiz rápido",
                    description = "Identifica Hiragana, Katakana y Kanji en 10 rondas con racha y audio.",
                    bestScore = uiState.gameScores["quick_quiz"]?.bestScore ?: 0,
                    scoreUnit = "pts",
                    accentColor = MaterialTheme.colorScheme.primary,
                    tag = "game_quick_quiz",
                    onClick = { onOpenGame(OverlayScreen.QuickQuiz()) }
                )
            }

            item {
                GameModeCard(
                    icon = Icons.Rounded.Brush,
                    title = "Dibuja de memoria",
                    description = "Lee el romaji o escucha la sílaba y traza el carácter sin mirar la plantilla.",
                    bestScore = uiState.gameScores["draw_quiz"]?.bestScore ?: 0,
                    scoreUnit = "pts",
                    accentColor = MaterialTheme.colorScheme.secondary,
                    tag = "game_draw_quiz",
                    onClick = { onOpenGame(OverlayScreen.DrawQuiz()) }
                )
            }

            item {
                GameModeCard(
                    icon = Icons.Rounded.Extension,
                    title = "Arma la palabra",
                    description = "Ordena las fichas de Kana para construir palabras reales de menú y ciudad.",
                    bestScore = uiState.gameScores["word_builder"]?.bestScore ?: 0,
                    scoreUnit = "pts",
                    accentColor = MaterialTheme.colorScheme.tertiary,
                    tag = "game_word_builder",
                    onClick = { onOpenGame(OverlayScreen.WordBuilder) }
                )
            }

            item {
                GameModeCard(
                    icon = Icons.Rounded.GridView,
                    title = "Parejas Kana",
                    description = "Encuentra los pares entre caracteres japoneses y su lectura romaji.",
                    bestScore = uiState.gameScores["memory_match"]?.bestScore ?: 0,
                    scoreUnit = "pts",
                    accentColor = GoldAmber,
                    tag = "game_memory_match",
                    onClick = { onOpenGame(OverlayScreen.MemoryMatch) }
                )
            }

            item { Spacer(modifier = Modifier.height(10.dp)) }
        }
    }
}

@Composable
private fun GameModeCard(
    icon: ImageVector,
    title: String,
    description: String,
    bestScore: Int,
    scoreUnit: String,
    accentColor: Color,
    tag: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onClick)
            .testTag(tag),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(accentColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(28.dp)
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
                    if (bestScore > 0) {
                        Surface(
                            shape = RoundedCornerShape(99.dp),
                            color = accentColor.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = "Récord $bestScore $scoreUnit",
                                style = MaterialTheme.typography.labelSmall,
                                color = accentColor,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
