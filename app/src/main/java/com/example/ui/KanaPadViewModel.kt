package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.content.JapaneseDataset
import com.example.data.local.CharacterProgressEntity
import com.example.data.local.GameScoreEntity
import com.example.data.local.KanaPadDatabase
import com.example.data.local.KanaPadRepository
import com.example.data.local.StudyStatsEntity
import com.example.data.local.UserPrefsEntity
import com.example.data.local.VocabFavoriteEntity
import com.example.data.model.AppTab
import com.example.data.model.GridStyle
import com.example.data.model.JapaneseChar
import com.example.data.model.ScriptType
import com.example.data.model.ThemePreference
import com.example.data.model.VocabCategory
import com.example.util.JapaneseTtsHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface OverlayScreen {
    data class DrawingStudio(
        val charId: String,
        val queueIds: List<String> = emptyList()
    ) : OverlayScreen

    data class FreePad(val referenceText: String = "", val referenceMeaning: String = "") : OverlayScreen
    data object Flashcards : OverlayScreen
    data object StatsAndSettings : OverlayScreen
    data class QuickQuiz(val scriptFilter: ScriptType? = null) : OverlayScreen
    data class DrawQuiz(val scriptFilter: ScriptType? = null) : OverlayScreen
    data object WordBuilder : OverlayScreen
    data object MemoryMatch : OverlayScreen
}

data class KanaPadUiState(
    val activeTab: AppTab = AppTab.HOME,
    val selectedScript: ScriptType = ScriptType.HIRAGANA,
    val overlay: OverlayScreen? = null,
    val charProgress: Map<String, CharacterProgressEntity> = emptyMap(),
    val vocabState: Map<String, VocabFavoriteEntity> = emptyMap(),
    val studyStats: StudyStatsEntity = StudyStatsEntity(),
    val gameScores: Map<String, GameScoreEntity> = emptyMap(),
    val prefs: UserPrefsEntity = UserPrefsEntity(),
    val ttsAvailable: Boolean = false,
    val vocabCategory: VocabCategory = VocabCategory.ALL
) {
    val hiraganaMastered: Int
        get() = JapaneseDataset.hiraganaList.count { (charProgress[it.id]?.masteryStars ?: 0) >= 2 }

    val katakanaMastered: Int
        get() = JapaneseDataset.katakanaList.count { (charProgress[it.id]?.masteryStars ?: 0) >= 2 }

    val kanjiMastered: Int
        get() = JapaneseDataset.kanjiList.count { (charProgress[it.id]?.masteryStars ?: 0) >= 2 }

    val totalMastered: Int
        get() = hiraganaMastered + katakanaMastered + kanjiMastered

    val totalChars: Int
        get() = JapaneseDataset.allCharacters.size

    val vocabKnownCount: Int
        get() = vocabState.values.count { it.knownLevel >= 2 }

    val themePreference: ThemePreference
        get() = runCatching { ThemePreference.valueOf(prefs.themeMode) }.getOrDefault(ThemePreference.SYSTEM)

    val gridStyle: GridStyle
        get() = runCatching { GridStyle.valueOf(prefs.gridStyle) }.getOrDefault(GridStyle.GENKOYOSHI)
}

class KanaPadViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: KanaPadRepository =
        KanaPadRepository(KanaPadDatabase.getInstance(application).kanaPadDao())

    val ttsHelper = JapaneseTtsHelper(application)

    private val activeTab = MutableStateFlow(AppTab.HOME)
    private val selectedScript = MutableStateFlow(ScriptType.HIRAGANA)
    private val overlay = MutableStateFlow<OverlayScreen?>(null)
    private val vocabCategory = MutableStateFlow(VocabCategory.ALL)

    private data class NavState(
        val tab: AppTab,
        val script: ScriptType,
        val overlay: OverlayScreen?,
        val vocabCat: VocabCategory
    )

    private val navFlow = combine(activeTab, selectedScript, overlay, vocabCategory) { tab, script, ov, cat ->
        NavState(tab, script, ov, cat)
    }

    private data class DbState(
        val charProgress: Map<String, CharacterProgressEntity>,
        val vocabState: Map<String, VocabFavoriteEntity>,
        val stats: StudyStatsEntity,
        val scores: Map<String, GameScoreEntity>,
        val prefs: UserPrefsEntity
    )

    private val dbFlow = combine(
        repository.allCharacterProgress,
        repository.allVocabState,
        repository.studyStats,
        repository.gameScores,
        repository.userPrefs
    ) { cp, vs, st, sc, pr ->
        DbState(cp, vs, st, sc, pr)
    }

    val uiState: StateFlow<KanaPadUiState> = combine(
        navFlow,
        dbFlow,
        ttsHelper.isAvailable
    ) { nav, db, ttsReady ->
        KanaPadUiState(
            activeTab = nav.tab,
            selectedScript = nav.script,
            overlay = nav.overlay,
            charProgress = db.charProgress,
            vocabState = db.vocabState,
            studyStats = db.stats,
            gameScores = db.scores,
            prefs = db.prefs,
            ttsAvailable = ttsReady,
            vocabCategory = nav.vocabCat
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = KanaPadUiState()
    )

    fun selectTab(tab: AppTab) {
        activeTab.value = tab
        overlay.value = null
    }

    fun selectScript(script: ScriptType) {
        selectedScript.value = script
    }

    fun openScriptLibrary(script: ScriptType) {
        selectedScript.value = script
        activeTab.value = AppTab.PRACTICE
        overlay.value = null
    }

    fun openVocabCategory(category: VocabCategory) {
        vocabCategory.value = category
        activeTab.value = AppTab.VOCAB
        overlay.value = null
    }

    fun setVocabCategory(category: VocabCategory) {
        vocabCategory.value = category
    }

    fun openCharacterPractice(char: JapaneseChar, customQueue: List<JapaneseChar>? = null) {
        val queueIds = (customQueue ?: JapaneseDataset.charactersByScript(char.script)).map { it.id }
        overlay.value = OverlayScreen.DrawingStudio(char.id, queueIds)
    }

    fun openCharacterById(charId: String, queueIds: List<String> = emptyList()) {
        val target = JapaneseDataset.findCharById(charId) ?: JapaneseDataset.hiraganaList.first()
        val resolvedQueue = queueIds.ifEmpty {
            JapaneseDataset.charactersByScript(target.script).map { it.id }
        }
        overlay.value = OverlayScreen.DrawingStudio(target.id, resolvedQueue)
    }

    fun openFreePad(referenceText: String = "", referenceMeaning: String = "") {
        overlay.value = OverlayScreen.FreePad(referenceText, referenceMeaning)
    }

    fun openOverlay(screen: OverlayScreen) {
        overlay.value = screen
    }

    fun closeOverlay() {
        overlay.value = null
    }

    fun speakJapanese(text: String) {
        ttsHelper.speak(text, slow = uiState.value.prefs.slowAudio)
    }

    fun toggleCharacterFavorite(char: JapaneseChar) {
        viewModelScope.launch {
            repository.toggleCharacterFavorite(char.id, char.script)
        }
    }

    fun recordPractice(char: JapaneseChar, stars: Int, strokesDrawn: Int) {
        viewModelScope.launch {
            repository.recordCharacterPractice(char.id, char.script, stars, strokesDrawn)
        }
    }

    fun recordFreePadStroke() {
        viewModelScope.launch {
            repository.recordFreePadStrokes(1)
        }
    }

    fun toggleVocabFavorite(vocabId: String) {
        viewModelScope.launch {
            repository.toggleVocabFavorite(vocabId)
        }
    }

    fun updateVocabKnownLevel(vocabId: String, level: Int) {
        viewModelScope.launch {
            repository.updateVocabKnownLevel(vocabId, level)
        }
    }

    fun recordGameScore(gameId: String, score: Int) {
        viewModelScope.launch {
            repository.recordGameScore(gameId, score)
        }
    }

    fun setThemePreference(theme: ThemePreference) {
        viewModelScope.launch { repository.updateTheme(theme) }
    }

    fun setShowRomaji(show: Boolean) {
        viewModelScope.launch { repository.updateShowRomaji(show) }
    }

    fun setKanjiMode(enabled: Boolean) {
        viewModelScope.launch { repository.updateKanjiMode(enabled) }
    }

    fun setSlowAudio(slow: Boolean) {
        viewModelScope.launch { repository.updateSlowAudio(slow) }
    }

    fun setGridStyle(style: GridStyle) {
        viewModelScope.launch { repository.updateGridStyle(style) }
    }

    fun resetAllProgress() {
        viewModelScope.launch { repository.resetAllProgress() }
    }

    override fun onCleared() {
        super.onCleared()
        ttsHelper.shutdown()
    }
}
