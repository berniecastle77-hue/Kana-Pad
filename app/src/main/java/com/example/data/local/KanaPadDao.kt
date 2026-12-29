package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface KanaPadDao {
    @Query("SELECT * FROM character_progress")
    fun observeAllCharacterProgress(): Flow<List<CharacterProgressEntity>>

    @Query("SELECT * FROM character_progress WHERE charId = :charId LIMIT 1")
    suspend fun getCharacterProgress(charId: String): CharacterProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCharacterProgress(progress: CharacterProgressEntity)

    @Query("SELECT * FROM vocab_favorites")
    fun observeAllVocabFavorites(): Flow<List<VocabFavoriteEntity>>

    @Query("SELECT * FROM vocab_favorites WHERE vocabId = :vocabId LIMIT 1")
    suspend fun getVocabFavorite(vocabId: String): VocabFavoriteEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertVocabFavorite(item: VocabFavoriteEntity)

    @Query("SELECT * FROM study_stats WHERE id = 1 LIMIT 1")
    fun observeStudyStats(): Flow<StudyStatsEntity?>

    @Query("SELECT * FROM study_stats WHERE id = 1 LIMIT 1")
    suspend fun getStudyStats(): StudyStatsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStudyStats(stats: StudyStatsEntity)

    @Query("SELECT * FROM game_scores")
    fun observeGameScores(): Flow<List<GameScoreEntity>>

    @Query("SELECT * FROM game_scores WHERE gameId = :gameId LIMIT 1")
    suspend fun getGameScore(gameId: String): GameScoreEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertGameScore(score: GameScoreEntity)

    @Query("SELECT * FROM user_prefs WHERE id = 1 LIMIT 1")
    fun observeUserPrefs(): Flow<UserPrefsEntity?>

    @Query("SELECT * FROM user_prefs WHERE id = 1 LIMIT 1")
    suspend fun getUserPrefs(): UserPrefsEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUserPrefs(prefs: UserPrefsEntity)

    @Query("DELETE FROM character_progress")
    suspend fun clearCharacterProgress()

    @Query("DELETE FROM vocab_favorites")
    suspend fun clearVocabFavorites()

    @Query("DELETE FROM study_stats")
    suspend fun clearStudyStats()

    @Query("DELETE FROM game_scores")
    suspend fun clearGameScores()
}
