package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        CharacterProgressEntity::class,
        VocabFavoriteEntity::class,
        StudyStatsEntity::class,
        GameScoreEntity::class,
        UserPrefsEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class KanaPadDatabase : RoomDatabase() {
    abstract fun kanaPadDao(): KanaPadDao

    companion object {
        @Volatile
        private var INSTANCE: KanaPadDatabase? = null

        fun getInstance(context: Context): KanaPadDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    KanaPadDatabase::class.java,
                    "kanapad_offline.db"
                ).fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
