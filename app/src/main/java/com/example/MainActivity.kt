package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Draw
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material.icons.rounded.Draw
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.content.JapaneseDataset
import com.example.data.model.AppTab
import com.example.data.model.ThemePreference
import com.example.data.model.VocabCategory
import com.example.ui.KanaPadUiState
import com.example.ui.KanaPadViewModel
import com.example.ui.OverlayScreen
import com.example.ui.screens.CharacterLibraryScreen
import com.example.ui.screens.DrawQuizScreen
import com.example.ui.screens.DrawingStudioScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.FreePadScreen
import com.example.ui.screens.GamesHubScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MemoryMatchScreen
import com.example.ui.screens.QuickQuizScreen
import com.example.ui.screens.StatsAndSettingsScreen
import com.example.ui.screens.VocabularyScreen
import com.example.ui.screens.WordBuilderScreen
import com.example.ui.theme.KanaPadTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: KanaPadViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            val useDarkTheme = when (uiState.themePreference) {
                ThemePreference.SYSTEM -> isSystemInDarkTheme()
                ThemePreference.LIGHT -> false
                ThemePreference.DARK -> true
            }

            KanaPadTheme(darkTheme = useDarkTheme) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    KanaPadApp(
                        uiState = uiState,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

private data class NavTabMeta(
    val tab: AppTab,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val navTabs = listOf(
    NavTabMeta(AppTab.HOME, Icons.Rounded.Home, Icons.Outlined.Home),
    NavTabMeta(AppTab.PRACTICE, Icons.Rounded.Draw, Icons.Outlined.Draw),
    NavTabMeta(AppTab.VOCAB, Icons.Rounded.MenuBook, Icons.Outlined.MenuBook),
    NavTabMeta(AppTab.GAMES, Icons.Rounded.SportsEsports, Icons.Outlined.SportsEsports)
)

@Composable
private fun KanaPadApp(
    uiState: KanaPadUiState,
    viewModel: KanaPadViewModel
) {
    val activeOverlay = uiState.overlay

    if (activeOverlay != null) {
        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (activeOverlay) {
                    is OverlayScreen.DrawingStudio -> {
                        DrawingStudioScreen(
                            charId = activeOverlay.charId,
                            queueIds = activeOverlay.queueIds,
                            uiState = uiState,
                            onNavigateChar = { nextId ->
                                viewModel.openCharacterById(nextId, activeOverlay.queueIds)
                            },
                            onBack = viewModel::closeOverlay,
                            onSpeak = viewModel::speakJapanese,
                            onToggleFavorite = viewModel::toggleCharacterFavorite,
                            onSavePractice = viewModel::recordPractice
                        )
                    }

                    is OverlayScreen.FreePad -> {
                        FreePadScreen(
                            referenceText = activeOverlay.referenceText,
                            referenceMeaning = activeOverlay.referenceMeaning,
                            initialGridStyle = uiState.gridStyle,
                            onGridStyleChange = viewModel::setGridStyle,
                            onStrokeRecorded = viewModel::recordFreePadStroke,
                            onSpeak = viewModel::speakJapanese,
                            onBack = viewModel::closeOverlay
                        )
                    }

                    OverlayScreen.Flashcards -> {
                        FlashcardsScreen(
                            uiState = uiState,
                            onUpdateKnownLevel = viewModel::updateVocabKnownLevel,
                            onSpeak = viewModel::speakJapanese,
                            onBack = viewModel::closeOverlay
                        )
                    }

                    OverlayScreen.StatsAndSettings -> {
                        StatsAndSettingsScreen(
                            uiState = uiState,
                            onSetTheme = viewModel::setThemePreference,
                            onSetShowRomaji = viewModel::setShowRomaji,
                            onSetKanjiMode = viewModel::setKanjiMode,
                            onSetSlowAudio = viewModel::setSlowAudio,
                            onSetGridStyle = viewModel::setGridStyle,
                            onResetProgress = viewModel::resetAllProgress,
                            onBack = viewModel::closeOverlay
                        )
                    }

                    is OverlayScreen.QuickQuiz -> {
                        QuickQuizScreen(
                            initialScript = activeOverlay.scriptFilter,
                            onSpeak = viewModel::speakJapanese,
                            onFinishGame = { score -> viewModel.recordGameScore("quick_quiz", score) },
                            onBack = viewModel::closeOverlay
                        )
                    }

                    is OverlayScreen.DrawQuiz -> {
                        DrawQuizScreen(
                            scriptFilter = activeOverlay.scriptFilter,
                            gridStyle = uiState.gridStyle,
                            onSpeak = viewModel::speakJapanese,
                            onRecordPractice = viewModel::recordPractice,
                            onFinishGame = { score -> viewModel.recordGameScore("draw_quiz", score) },
                            onBack = viewModel::closeOverlay
                        )
                    }

                    OverlayScreen.WordBuilder -> {
                        WordBuilderScreen(
                            onSpeak = viewModel::speakJapanese,
                            onFinishGame = { score -> viewModel.recordGameScore("word_builder", score) },
                            onBack = viewModel::closeOverlay
                        )
                    }

                    OverlayScreen.MemoryMatch -> {
                        MemoryMatchScreen(
                            onSpeak = viewModel::speakJapanese,
                            onFinishGame = { score -> viewModel.recordGameScore("memory_match", score) },
                            onBack = viewModel::closeOverlay
                        )
                    }
                }
            }
        }
        return
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        if (useRail) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
            ) {
                NavigationRail(
                    modifier = Modifier.fillMaxHeight(),
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                ) {
                    navTabs.forEach { meta ->
                        val selected = uiState.activeTab == meta.tab
                        NavigationRailItem(
                            selected = selected,
                            onClick = { viewModel.selectTab(meta.tab) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) meta.selectedIcon else meta.unselectedIcon,
                                    contentDescription = meta.tab.label
                                )
                            },
                            label = { Text(meta.tab.label) },
                            modifier = Modifier.testTag("nav_${meta.tab.name.lowercase()}")
                        )
                    }
                }
                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    TabContent(uiState = uiState, viewModel = viewModel)
                }
            }
        } else {
            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                containerColor = MaterialTheme.colorScheme.background,
                bottomBar = {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                    ) {
                        navTabs.forEach { meta ->
                            val selected = uiState.activeTab == meta.tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(meta.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) meta.selectedIcon else meta.unselectedIcon,
                                        contentDescription = meta.tab.label
                                    )
                                },
                                label = { Text(meta.tab.label) },
                                modifier = Modifier.testTag("nav_${meta.tab.name.lowercase()}")
                            )
                        }
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    TabContent(uiState = uiState, viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
private fun TabContent(
    uiState: KanaPadUiState,
    viewModel: KanaPadViewModel
) {
    Crossfade(targetState = uiState.activeTab, label = "tab_crossfade") { tab ->
        when (tab) {
            AppTab.HOME -> HomeScreen(
                uiState = uiState,
                onContinuePractice = { charId -> viewModel.openCharacterById(charId) },
                onOpenScript = viewModel::openScriptLibrary,
                onOpenFreePad = { viewModel.openFreePad() },
                onOpenFlashcards = { viewModel.openOverlay(OverlayScreen.Flashcards) },
                onOpenRealKatakana = { viewModel.openVocabCategory(VocabCategory.REAL_KATAKANA) },
                onOpenStats = { viewModel.openOverlay(OverlayScreen.StatsAndSettings) }
            )

            AppTab.PRACTICE -> CharacterLibraryScreen(
                uiState = uiState,
                onSelectScript = viewModel::selectScript,
                onOpenCharacter = { ch, queue -> viewModel.openCharacterPractice(ch, queue) },
                onOpenFreePad = { viewModel.openFreePad() }
            )

            AppTab.VOCAB -> VocabularyScreen(
                uiState = uiState,
                onSelectCategory = viewModel::setVocabCategory,
                onToggleKanjiMode = viewModel::setKanjiMode,
                onToggleFavorite = viewModel::toggleVocabFavorite,
                onSpeak = viewModel::speakJapanese,
                onPracticeWord = { word ->
                    val targetChars = JapaneseDataset.findCharsForText(
                        if (uiState.prefs.kanjiModeInVocab) word.kanjiForm else word.kanaForm
                    )
                    if (targetChars.isNotEmpty()) {
                        viewModel.openCharacterPractice(targetChars.first(), targetChars)
                    } else {
                        viewModel.openFreePad(
                            referenceText = if (uiState.prefs.kanjiModeInVocab) word.kanjiForm else word.kanaForm,
                            referenceMeaning = word.meaning
                        )
                    }
                },
                onOpenFlashcards = { viewModel.openOverlay(OverlayScreen.Flashcards) }
            )

            AppTab.GAMES -> GamesHubScreen(
                uiState = uiState,
                onOpenGame = viewModel::openOverlay
            )
        }
    }
}
