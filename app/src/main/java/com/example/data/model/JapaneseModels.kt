package com.example.data.model

import androidx.compose.ui.geometry.Offset

enum class ScriptType(val label: String, val badge: String) {
    HIRAGANA("Hiragana", "あ"),
    KATAKANA("Katakana", "ア"),
    KANJI("Kanji N5", "漢")
}

enum class VocabCategory(val label: String) {
    ALL("Todo"),
    REAL_KATAKANA("Katakana real"),
    JLPT_N5("JLPT N5"),
    GREETINGS("Saludos"),
    NUMBERS("Números y tiempo")
}

enum class GridStyle(val label: String) {
    GENKOYOSHI("Cuadrícula 4×"),
    CROSSHAIR("Cruz guía"),
    LINED("Líneas"),
    BLANK("Washi liso")
}

enum class ThemePreference(val label: String) {
    SYSTEM("Sistema"),
    LIGHT("Claro"),
    DARK("Oscuro")
}

enum class AppTab(val label: String) {
    HOME("Inicio"),
    PRACTICE("Trazos"),
    VOCAB("Palabras"),
    GAMES("Juegos")
}

data class StrokePathData(
    val points: List<Offset>
)

data class JapaneseChar(
    val id: String,
    val glyph: String,
    val romaji: String,
    val script: ScriptType,
    val group: String,
    val strokeCount: Int,
    val meaning: String = "",
    val onyomi: String = "",
    val kunyomi: String = "",
    val hint: String = "",
    val exampleWord: String = "",
    val exampleReading: String = "",
    val exampleMeaning: String = ""
)

data class VocabItem(
    val id: String,
    val kanjiForm: String,
    val kanaForm: String,
    val romaji: String,
    val meaning: String,
    val category: VocabCategory,
    val contextTag: String,
    val exampleSentenceJp: String,
    val exampleSentenceEs: String
)

fun parseStrokeSpec(spec: String): List<StrokePathData> {
    if (spec.isBlank()) return emptyList()
    return spec.split("|").mapNotNull { strokeStr ->
        val pts = strokeStr.trim().split(" ").mapNotNull { pair ->
            val xy = pair.split(",")
            if (xy.size == 2) {
                val x = xy[0].toFloatOrNull()
                val y = xy[1].toFloatOrNull()
                if (x != null && y != null) Offset(x, y) else null
            } else null
        }
        if (pts.size >= 2) StrokePathData(pts) else null
    }
}
