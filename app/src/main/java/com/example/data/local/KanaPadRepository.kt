package com.example.data.local

import com.example.data.model.GridStyle
import com.example.data.model.ScriptType
import com.example.data.model.ThemePreference
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.concurrent.TimeUnit

class KanaPadRepository(private val dao: KanaPadDao) {

    val allCharacterProgress: Flow<Map<String, CharacterProgressEntity>> =
        dao.observeAllCharacterProgress().map { list -> list.associateBy { it.charId } }

    val allVocabState: Flow<Map<String, VocabFavoriteEntity>> =
        dao.observeAllVocabFavorites().map { list -> list.associateBy { it.vocabId } }

    val studyStats: Flow<StudyStatsEntity> =
        dao.observeStudyStats().map { it ?: StudyStatsEntity() }

    val gameScores: Flow<Map<String, GameScoreEntity>> =
        dao.observeGameScores().map { list -> list.associateBy { it.gameId } }

    val userPrefs: Flow<UserPrefsEntity> =
        dao.observeUserPrefs().map { it ?: UserPrefsEntity() }

    suspend fun toggleCharacterFavorite(charId: String, script: ScriptType) {
        val current = dao.getCharacterProgress(charId) ?: CharacterProgressEntity(
            charId = charId,
            script = script.name
        )
        dao.upsertCharacterProgress(current.copy(isFavorite = !current.isFavorite))
    }

    suspend fun recordCharacterPractice(
        charId: String,
        script: ScriptType,
        starsEarned: Int,
        strokesDrawn: Int
    ) {
        val now = System.currentTimeMillis()
        val current = dao.getCharacterProgress(charId) ?: CharacterProgressEntity(
            charId = charId,
            script = script.name
        )
        val clampedStars = starsEarned.coerceIn(0, 3)
        dao.upsertCharacterProgress(
            current.copy(
                masteryStars = maxOf(current.masteryStars, clampedStars),
                practiceCount = current.practiceCount + 1,
                lastPracticedAt = now
            )
        )
        bumpStudyStats(lastCharId = charId, strokesAdded = strokesDrawn)
    }

    suspend fun recordFreePadStrokes(strokesDrawn: Int) {
        if (strokesDrawn <= 0) return
        val stats = dao.getStudyStats() ?: StudyStatsEntity()
        val todayEpoch = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())
        val updatedStreak = computeStreak(stats.lastStudyDayEpoch, todayEpoch, stats.streakDays)
        dao.upsertStudyStats(
            stats.copy(
                streakDays = updatedStreak,
                lastStudyDayEpoch = todayEpoch,
                totalStrokesDrawn = stats.totalStrokesDrawn + strokesDrawn
            )
        )
    }

    suspend fun toggleVocabFavorite(vocabId: String) {
        val current = dao.getVocabFavorite(vocabId) ?: VocabFavoriteEntity(vocabId = vocabId)
        dao.upsertVocabFavorite(
            current.copy(
                isFavorite = !current.isFavorite,
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun updateVocabKnownLevel(vocabId: String, level: Int) {
        val current = dao.getVocabFavorite(vocabId) ?: VocabFavoriteEntity(vocabId = vocabId)
        dao.upsertVocabFavorite(
            current.copy(
                knownLevel = level.coerceIn(0, 2),
                updatedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun recordGameScore(gameId: String, score: Int) {
        val current = dao.getGameScore(gameId) ?: GameScoreEntity(gameId = gameId)
        dao.upsertGameScore(
            current.copy(
                bestScore = maxOf(current.bestScore, score),
                gamesPlayed = current.gamesPlayed + 1,
                lastPlayedAt = System.currentTimeMillis()
            )
        )
        bumpStudyStats(lastCharId = null, strokesAdded = 0)
    }

    suspend fun updateTheme(theme: ThemePreference) {
        val current = dao.getUserPrefs() ?: UserPrefsEntity()
        dao.upsertUserPrefs(current.copy(themeMode = theme.name))
    }

    suspend fun updateShowRomaji(show: Boolean) {
        val current = dao.getUserPrefs() ?: UserPrefsEntity()
        dao.upsertUserPrefs(current.copy(showRomaji = show))
    }

    suspend fun updateKanjiMode(enabled: Boolean) {
        val current = dao.getUserPrefs() ?: UserPrefsEntity()
        dao.upsertUserPrefs(current.copy(kanjiModeInVocab = enabled))
    }

    suspend fun updateSlowAudio(slow: Boolean) {
        val current = dao.getUserPrefs() ?: UserPrefsEntity()
        dao.upsertUserPrefs(current.copy(slowAudio = slow))
    }

    suspend fun updateGridStyle(gridStyle: GridStyle) {
        val current = dao.getUserPrefs() ?: UserPrefsEntity()
        dao.upsertUserPrefs(current.copy(gridStyle = gridStyle.name))
    }

    suspend fun resetAllProgress() {
        dao.clearCharacterProgress()
        dao.clearVocabFavorites()
        dao.clearStudyStats()
        dao.clearGameScores()
    }

    private suspend fun bumpStudyStats(lastCharId: String?, strokesAdded: Int) {
        val stats = dao.getStudyStats() ?: StudyStatsEntity()
        val todayEpoch = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())
        val updatedStreak = computeStreak(stats.lastStudyDayEpoch, todayEpoch, stats.streakDays)
        dao.upsertStudyStats(
            stats.copy(
                streakDays = updatedStreak,
                lastStudyDayEpoch = todayEpoch,
                totalStrokesDrawn = stats.totalStrokesDrawn + strokesAdded.coerceAtLeast(0),
                totalPracticeSessions = stats.totalPracticeSessions + 1,
                lastPracticedCharId = lastCharId ?: stats.lastPracticedCharId
            )
        )
    }

    private fun computeStreak(lastDay: Long, today: Long, currentStreak: Int): Int {
        return when {
            lastDay == today -> maxOf(1, currentStreak)
            lastDay == today - 1 -> currentStreak + 1
            else -> 1
        }
    }
}
