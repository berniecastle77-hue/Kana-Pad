package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "character_progress")
data class CharacterProgressEntity(
    @PrimaryKey val charId: String,
    val script: String,
    val masteryStars: Int = 0,
    val practiceCount: Int = 0,
    val isFavorite: Boolean = false,
    val lastPracticedAt: Long = 0L
)

@Entity(tableName = "vocab_favorites")
data class VocabFavoriteEntity(
    @PrimaryKey val vocabId: String,
    val isFavorite: Boolean = false,
    val knownLevel: Int = 0,
    val updatedAt: Long = 0L
)

@Entity(tableName = "study_stats")
data class StudyStatsEntity(
    @PrimaryKey val id: Int = 1,
    val streakDays: Int = 0,
    val lastStudyDayEpoch: Long = -1L,
    val totalStrokesDrawn: Int = 0,
    val totalPracticeSessions: Int = 0,
    val lastPracticedCharId: String = "h_a"
)

@Entity(tableName = "game_scores")
data class GameScoreEntity(
    @PrimaryKey val gameId: String,
    val bestScore: Int = 0,
    val gamesPlayed: Int = 0,
    val lastPlayedAt: Long = 0L
)

@Entity(tableName = "user_prefs")
data class UserPrefsEntity(
    @PrimaryKey val id: Int = 1,
    val themeMode: String = "SYSTEM",
    val showRomaji: Boolean = true,
    val kanjiModeInVocab: Boolean = true,
    val slowAudio: Boolean = false,
    val gridStyle: String = "GENKOYOSHI"
)
