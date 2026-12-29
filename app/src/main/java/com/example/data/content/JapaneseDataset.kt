package com.example.data.content

import com.example.data.model.JapaneseChar
import com.example.data.model.ScriptType
import com.example.data.model.VocabCategory
import com.example.data.model.VocabItem

object JapaneseDataset {

    val hiraganaList: List<JapaneseChar> = listOf(
        JapaneseChar("h_a", "あ", "a", ScriptType.HIRAGANA, "Vocales", 3, exampleWord = "あめ", exampleReading = "ame", exampleMeaning = "lluvia"),
        JapaneseChar("h_i", "い", "i", ScriptType.HIRAGANA, "Vocales", 2, exampleWord = "いぬ", exampleReading = "inu", exampleMeaning = "perro"),
        JapaneseChar("h_u", "う", "u", ScriptType.HIRAGANA, "Vocales", 2, exampleWord = "うみ", exampleReading = "umi", exampleMeaning = "mar"),
        JapaneseChar("h_e", "え", "e", ScriptType.HIRAGANA, "Vocales", 2, exampleWord = "えき", exampleReading = "eki", exampleMeaning = "estación"),
        JapaneseChar("h_o", "お", "o", ScriptType.HIRAGANA, "Vocales", 3, exampleWord = "おちゃ", exampleReading = "ocha", exampleMeaning = "té verde"),
        JapaneseChar("h_ka", "か", "ka", ScriptType.HIRAGANA, "Fila K", 3, exampleWord = "かわ", exampleReading = "kawa", exampleMeaning = "río"),
        JapaneseChar("h_ki", "き", "ki", ScriptType.HIRAGANA, "Fila K", 4, exampleWord = "き", exampleReading = "ki", exampleMeaning = "árbol"),
        JapaneseChar("h_ku", "く", "ku", ScriptType.HIRAGANA, "Fila K", 1, exampleWord = "くも", exampleReading = "kumo", exampleMeaning = "nube"),
        JapaneseChar("h_ke", "け", "ke", ScriptType.HIRAGANA, "Fila K", 3, exampleWord = "いけ", exampleReading = "ike", exampleMeaning = "estanque"),
        JapaneseChar("h_ko", "こ", "ko", ScriptType.HIRAGANA, "Fila K", 2, exampleWord = "ここ", exampleReading = "koko", exampleMeaning = "aquí"),
        JapaneseChar("h_sa", "さ", "sa", ScriptType.HIRAGANA, "Fila S", 3, exampleWord = "さくら", exampleReading = "sakura", exampleMeaning = "cerezo"),
        JapaneseChar("h_shi", "し", "shi", ScriptType.HIRAGANA, "Fila S", 1, exampleWord = "しお", exampleReading = "shio", exampleMeaning = "sal"),
        JapaneseChar("h_su", "す", "su", ScriptType.HIRAGANA, "Fila S", 2, exampleWord = "すし", exampleReading = "sushi", exampleMeaning = "sushi"),
        JapaneseChar("h_se", "せ", "se", ScriptType.HIRAGANA, "Fila S", 3, exampleWord = "せんせい", exampleReading = "sensei", exampleMeaning = "profesor"),
        JapaneseChar("h_so", "そ", "so", ScriptType.HIRAGANA, "Fila S", 1, exampleWord = "そら", exampleReading = "sora", exampleMeaning = "cielo"),
        JapaneseChar("h_ta", "た", "ta", ScriptType.HIRAGANA, "Fila T", 4, exampleWord = "たまご", exampleReading = "tamago", exampleMeaning = "huevo"),
        JapaneseChar("h_chi", "ち", "chi", ScriptType.HIRAGANA, "Fila T", 2, exampleWord = "ちず", exampleReading = "chizu", exampleMeaning = "mapa"),
        JapaneseChar("h_tsu", "つ", "tsu", ScriptType.HIRAGANA, "Fila T", 1, exampleWord = "つき", exampleReading = "tsuki", exampleMeaning = "luna"),
        JapaneseChar("h_te", "て", "te", ScriptType.HIRAGANA, "Fila T", 1, exampleWord = "てがみ", exampleReading = "tegami", exampleMeaning = "carta"),
        JapaneseChar("h_to", "と", "to", ScriptType.HIRAGANA, "Fila T", 2, exampleWord = "とり", exampleReading = "tori", exampleMeaning = "pájaro"),
        JapaneseChar("h_na", "な", "na", ScriptType.HIRAGANA, "Fila N", 4, exampleWord = "なつ", exampleReading = "natsu", exampleMeaning = "verano"),
        JapaneseChar("h_ni", "に", "ni", ScriptType.HIRAGANA, "Fila N", 3, exampleWord = "にわ", exampleReading = "niwa", exampleMeaning = "jardín"),
        JapaneseChar("h_nu", "ぬ", "nu", ScriptType.HIRAGANA, "Fila N", 2, exampleWord = "いぬ", exampleReading = "inu", exampleMeaning = "perro"),
        JapaneseChar("h_ne", "ね", "ne", ScriptType.HIRAGANA, "Fila N", 2, exampleWord = "ねこ", exampleReading = "neko", exampleMeaning = "gato"),
        JapaneseChar("h_no", "の", "no", ScriptType.HIRAGANA, "Fila N", 1, exampleWord = "のみもの", exampleReading = "nomimono", exampleMeaning = "bebida"),
        JapaneseChar("h_ha", "は", "ha", ScriptType.HIRAGANA, "Fila H", 3, exampleWord = "はな", exampleReading = "hana", exampleMeaning = "flor"),
        JapaneseChar("h_hi", "ひ", "hi", ScriptType.HIRAGANA, "Fila H", 1, exampleWord = "ひ", exampleReading = "hi", exampleMeaning = "fuego / día"),
        JapaneseChar("h_fu", "ふ", "fu", ScriptType.HIRAGANA, "Fila H", 4, exampleWord = "ふゆ", exampleReading = "fuyu", exampleMeaning = "invierno"),
        JapaneseChar("h_he", "へ", "he", ScriptType.HIRAGANA, "Fila H", 1, exampleWord = "へや", exampleReading = "heya", exampleMeaning = "habitación"),
        JapaneseChar("h_ho", "ほ", "ho", ScriptType.HIRAGANA, "Fila H", 4, exampleWord = "ほし", exampleReading = "hoshi", exampleMeaning = "estrella"),
        JapaneseChar("h_ma", "ま", "ma", ScriptType.HIRAGANA, "Fila M", 3, exampleWord = "まち", exampleReading = "machi", exampleMeaning = "ciudad"),
        JapaneseChar("h_mi", "み", "mi", ScriptType.HIRAGANA, "Fila M", 2, exampleWord = "みず", exampleReading = "mizu", exampleMeaning = "agua"),
        JapaneseChar("h_mu", "む", "mu", ScriptType.HIRAGANA, "Fila M", 3, exampleWord = "むし", exampleReading = "mushi", exampleMeaning = "insecto"),
        JapaneseChar("h_me", "め", "me", ScriptType.HIRAGANA, "Fila M", 2, exampleWord = "め", exampleReading = "me", exampleMeaning = "ojo"),
        JapaneseChar("h_mo", "も", "mo", ScriptType.HIRAGANA, "Fila M", 3, exampleWord = "もり", exampleReading = "mori", exampleMeaning = "bosque"),
        JapaneseChar("h_ya", "や", "ya", ScriptType.HIRAGANA, "Fila Y", 3, exampleWord = "やま", exampleReading = "yama", exampleMeaning = "montaña"),
        JapaneseChar("h_yu", "ゆ", "yu", ScriptType.HIRAGANA, "Fila Y", 2, exampleWord = "ゆき", exampleReading = "yuki", exampleMeaning = "nieve"),
        JapaneseChar("h_yo", "よ", "yo", ScriptType.HIRAGANA, "Fila Y", 2, exampleWord = "よる", exampleReading = "yoru", exampleMeaning = "noche"),
        JapaneseChar("h_ra", "ら", "ra", ScriptType.HIRAGANA, "Fila R", 2, exampleWord = "そら", exampleReading = "sora", exampleMeaning = "cielo"),
        JapaneseChar("h_ri", "り", "ri", ScriptType.HIRAGANA, "Fila R", 2, exampleWord = "りんご", exampleReading = "ringo", exampleMeaning = "manzana"),
        JapaneseChar("h_ru", "る", "ru", ScriptType.HIRAGANA, "Fila R", 1, exampleWord = "くるま", exampleReading = "kuruma", exampleMeaning = "coche"),
        JapaneseChar("h_re", "れ", "re", ScriptType.HIRAGANA, "Fila R", 2, exampleWord = "れきし", exampleReading = "rekishi", exampleMeaning = "historia"),
        JapaneseChar("h_ro", "ろ", "ro", ScriptType.HIRAGANA, "Fila R", 1, exampleWord = "しろ", exampleReading = "shiro", exampleMeaning = "blanco"),
        JapaneseChar("h_wa", "わ", "wa", ScriptType.HIRAGANA, "Fila W", 2, exampleWord = "わたし", exampleReading = "watashi", exampleMeaning = "yo"),
        JapaneseChar("h_wo", "を", "wo", ScriptType.HIRAGANA, "Fila W", 3, exampleWord = "みずを", exampleReading = "mizu o", exampleMeaning = "agua (partícula)"),
        JapaneseChar("h_n", "ん", "n", ScriptType.HIRAGANA, "Fila W", 1, exampleWord = "ほん", exampleReading = "hon", exampleMeaning = "libro")
    )

    val katakanaList: List<JapaneseChar> = listOf(
        JapaneseChar("k_a", "ア", "a", ScriptType.KATAKANA, "Vocales", 2, exampleWord = "アイス", exampleReading = "aisu", exampleMeaning = "helado"),
        JapaneseChar("k_i", "イ", "i", ScriptType.KATAKANA, "Vocales", 2, exampleWord = "インド", exampleReading = "indo", exampleMeaning = "India"),
        JapaneseChar("k_u", "ウ", "u", ScriptType.KATAKANA, "Vocales", 3, exampleWord = "ウェブ", exampleReading = "webu", exampleMeaning = "web"),
        JapaneseChar("k_e", "エ", "e", ScriptType.KATAKANA, "Vocales", 3, exampleWord = "エレベーター", exampleReading = "erebētā", exampleMeaning = "ascensor"),
        JapaneseChar("k_o", "オ", "o", ScriptType.KATAKANA, "Vocales", 3, exampleWord = "オレンジ", exampleReading = "orenji", exampleMeaning = "naranja"),
        JapaneseChar("k_ka", "カ", "ka", ScriptType.KATAKANA, "Fila K", 2, exampleWord = "カメラ", exampleReading = "kamera", exampleMeaning = "cámara"),
        JapaneseChar("k_ki", "キ", "ki", ScriptType.KATAKANA, "Fila K", 3, exampleWord = "キッチン", exampleReading = "kitchin", exampleMeaning = "cocina"),
        JapaneseChar("k_ku", "ク", "ku", ScriptType.KATAKANA, "Fila K", 2, exampleWord = "クラス", exampleReading = "kurasu", exampleMeaning = "clase"),
        JapaneseChar("k_ke", "ケ", "ke", ScriptType.KATAKANA, "Fila K", 3, exampleWord = "ケーキ", exampleReading = "kēki", exampleMeaning = "pastel"),
        JapaneseChar("k_ko", "コ", "ko", ScriptType.KATAKANA, "Fila K", 2, exampleWord = "コーヒー", exampleReading = "kōhī", exampleMeaning = "café"),
        JapaneseChar("k_sa", "サ", "sa", ScriptType.KATAKANA, "Fila S", 3, exampleWord = "サラダ", exampleReading = "sarada", exampleMeaning = "ensalada"),
        JapaneseChar("k_shi", "シ", "shi", ScriptType.KATAKANA, "Fila S", 3, exampleWord = "シャツ", exampleReading = "shatsu", exampleMeaning = "camisa"),
        JapaneseChar("k_su", "ス", "su", ScriptType.KATAKANA, "Fila S", 2, exampleWord = "スーパー", exampleReading = "sūpā", exampleMeaning = "supermercado"),
        JapaneseChar("k_se", "セ", "se", ScriptType.KATAKANA, "Fila S", 2, exampleWord = "セーター", exampleReading = "sētā", exampleMeaning = "suéter"),
        JapaneseChar("k_so", "ソ", "so", ScriptType.KATAKANA, "Fila S", 2, exampleWord = "ソフト", exampleReading = "sofuto", exampleMeaning = "helado suave"),
        JapaneseChar("k_ta", "タ", "ta", ScriptType.KATAKANA, "Fila T", 3, exampleWord = "タクシー", exampleReading = "takushī", exampleMeaning = "taxi"),
        JapaneseChar("k_chi", "チ", "chi", ScriptType.KATAKANA, "Fila T", 3, exampleWord = "チーズ", exampleReading = "chīzu", exampleMeaning = "queso"),
        JapaneseChar("k_tsu", "ツ", "tsu", ScriptType.KATAKANA, "Fila T", 3, exampleWord = "ツアー", exampleReading = "tsuā", exampleMeaning = "tour"),
        JapaneseChar("k_te", "テ", "te", ScriptType.KATAKANA, "Fila T", 3, exampleWord = "テレビ", exampleReading = "terebi", exampleMeaning = "televisor"),
        JapaneseChar("k_to", "ト", "to", ScriptType.KATAKANA, "Fila T", 2, exampleWord = "トイレ", exampleReading = "toire", exampleMeaning = "baño"),
        JapaneseChar("k_na", "ナ", "na", ScriptType.KATAKANA, "Fila N", 2, exampleWord = "ナイフ", exampleReading = "naifu", exampleMeaning = "cuchillo"),
        JapaneseChar("k_ni", "ニ", "ni", ScriptType.KATAKANA, "Fila N", 2, exampleWord = "ニュース", exampleReading = "nyūsu", exampleMeaning = "noticias"),
        JapaneseChar("k_nu", "ヌ", "nu", ScriptType.KATAKANA, "Fila N", 2, exampleWord = "ヌードル", exampleReading = "nūdoru", exampleMeaning = "fideos"),
        JapaneseChar("k_ne", "ネ", "ne", ScriptType.KATAKANA, "Fila N", 4, exampleWord = "ネット", exampleReading = "netto", exampleMeaning = "internet"),
        JapaneseChar("k_no", "ノ", "no", ScriptType.KATAKANA, "Fila N", 1, exampleWord = "ノート", exampleReading = "nōto", exampleMeaning = "cuaderno"),
        JapaneseChar("k_ha", "ハ", "ha", ScriptType.KATAKANA, "Fila H", 2, exampleWord = "ハンバーガー", exampleReading = "hanbāgā", exampleMeaning = "hamburguesa"),
        JapaneseChar("k_hi", "ヒ", "hi", ScriptType.KATAKANA, "Fila H", 2, exampleWord = "ヒーター", exampleReading = "hītā", exampleMeaning = "calentador"),
        JapaneseChar("k_fu", "フ", "fu", ScriptType.KATAKANA, "Fila H", 1, exampleWord = "フルーツ", exampleReading = "furūtsu", exampleMeaning = "fruta"),
        JapaneseChar("k_he", "ヘ", "he", ScriptType.KATAKANA, "Fila H", 1, exampleWord = "ヘルメット", exampleReading = "herumetto", exampleMeaning = "casco"),
        JapaneseChar("k_ho", "ホ", "ho", ScriptType.KATAKANA, "Fila H", 4, exampleWord = "ホテル", exampleReading = "hoteru", exampleMeaning = "hotel"),
        JapaneseChar("k_ma", "マ", "ma", ScriptType.KATAKANA, "Fila M", 2, exampleWord = "マスク", exampleReading = "masuku", exampleMeaning = "mascarilla"),
        JapaneseChar("k_mi", "ミ", "mi", ScriptType.KATAKANA, "Fila M", 3, exampleWord = "ミルク", exampleReading = "miruku", exampleMeaning = "leche"),
        JapaneseChar("k_mu", "ム", "mu", ScriptType.KATAKANA, "Fila M", 2, exampleWord = "ムード", exampleReading = "mūdo", exampleMeaning = "ambiente"),
        JapaneseChar("k_me", "メ", "me", ScriptType.KATAKANA, "Fila M", 2, exampleWord = "メニュー", exampleReading = "menyū", exampleMeaning = "menú"),
        JapaneseChar("k_mo", "モ", "mo", ScriptType.KATAKANA, "Fila M", 3, exampleWord = "モバイル", exampleReading = "mobairu", exampleMeaning = "móvil"),
        JapaneseChar("k_ya", "ヤ", "ya", ScriptType.KATAKANA, "Fila Y", 2, exampleWord = "ヤシ", exampleReading = "yashi", exampleMeaning = "palmera"),
        JapaneseChar("k_yu", "ユ", "yu", ScriptType.KATAKANA, "Fila Y", 2, exampleWord = "ユーロ", exampleReading = "yūro", exampleMeaning = "euro"),
        JapaneseChar("k_yo", "ヨ", "yo", ScriptType.KATAKANA, "Fila Y", 3, exampleWord = "ヨーグルト", exampleReading = "yōguruto", exampleMeaning = "yogur"),
        JapaneseChar("k_ra", "ラ", "ra", ScriptType.KATAKANA, "Fila R", 2, exampleWord = "ラーメン", exampleReading = "rāmen", exampleMeaning = "ramen"),
        JapaneseChar("k_ri", "リ", "ri", ScriptType.KATAKANA, "Fila R", 2, exampleWord = "リズム", exampleReading = "rizumu", exampleMeaning = "ritmo"),
        JapaneseChar("k_ru", "ル", "ru", ScriptType.KATAKANA, "Fila R", 2, exampleWord = "ルール", exampleReading = "rūru", exampleMeaning = "regla"),
        JapaneseChar("k_re", "レ", "re", ScriptType.KATAKANA, "Fila R", 1, exampleWord = "レストラン", exampleReading = "resutoran", exampleMeaning = "restaurante"),
        JapaneseChar("k_ro", "ロ", "ro", ScriptType.KATAKANA, "Fila R", 3, exampleWord = "ロボット", exampleReading = "robotto", exampleMeaning = "robot"),
        JapaneseChar("k_wa", "ワ", "wa", ScriptType.KATAKANA, "Fila W", 2, exampleWord = "ワイン", exampleReading = "wain", exampleMeaning = "vino"),
        JapaneseChar("k_wo", "ヲ", "wo", ScriptType.KATAKANA, "Fila W", 3, exampleWord = "ヲ", exampleReading = "o", exampleMeaning = "partícula clásica"),
        JapaneseChar("k_n", "ン", "n", ScriptType.KATAKANA, "Fila W", 2, exampleWord = "パン", exampleReading = "pan", exampleMeaning = "pan")
    )

    val kanjiList: List<JapaneseChar> = listOf(
        JapaneseChar("j_1", "一", "ichi", ScriptType.KANJI, "Números", 1, "Uno", "イチ / イツ", "ひと(つ)", "Una sola línea horizontal", "一つ", "ひとつ", "uno"),
        JapaneseChar("j_2", "二", "ni", ScriptType.KANJI, "Números", 2, "Dos", "ニ", "ふた(つ)", "Dos líneas paralelas", "二月", "にがつ", "febrero"),
        JapaneseChar("j_3", "三", "san", ScriptType.KANJI, "Números", 3, "Tres", "サン", "みっ(つ)", "Tres líneas horizontales", "三日", "みっか", "día 3"),
        JapaneseChar("j_4", "四", "yon", ScriptType.KANJI, "Números", 5, "Cuatro", "シ", "よん / よっ(つ)", "Un marco cerrado con cuatro espacios", "四時", "よじ", "las cuatro"),
        JapaneseChar("j_5", "五", "go", ScriptType.KANJI, "Números", 4, "Cinco", "ゴ", "いつ(つ)", "Trazo superior, diagonal y caja", "五月", "ごがつ", "mayo"),
        JapaneseChar("j_6", "六", "roku", ScriptType.KANJI, "Números", 4, "Seis", "ロク", "むっ(つ)", "Tapa superior y dos patas", "六時", "ろくじ", "las seis"),
        JapaneseChar("j_7", "七", "nana", ScriptType.KANJI, "Números", 2, "Siete", "シチ", "なな(つ)", "Una barra cruzada en gancho", "七日", "なのか", "día 7"),
        JapaneseChar("j_8", "八", "hachi", ScriptType.KANJI, "Números", 2, "Ocho", "ハチ", "やっ(つ)", "Dos trazos que se abren", "八月", "はちがつ", "agosto"),
        JapaneseChar("j_9", "九", "kyū", ScriptType.KANJI, "Números", 2, "Nueve", "キュウ / ク", "ここの(つ)", "Curva larga que termina en gancho", "九時", "くじ", "las nueve"),
        JapaneseChar("j_10", "十", "jū", ScriptType.KANJI, "Números", 2, "Diez", "ジュウ", "とお", "Cruz equilibrada", "十円", "じゅうえん", "diez yenes"),
        JapaneseChar("j_hi", "日", "nichi", ScriptType.KANJI, "Naturaleza", 4, "Sol / Día", "ニチ / ジツ", "ひ / -び", "Ventana que refleja el sol", "日本", "にほん", "Japón"),
        JapaneseChar("j_tsuki", "月", "getsu", ScriptType.KANJI, "Naturaleza", 4, "Luna / Mes", "ゲツ / ガツ", "つき", "Silueta de luna creciente", "月曜日", "げつようび", "lunes"),
        JapaneseChar("j_ka", "火", "ka", ScriptType.KANJI, "Naturaleza", 4, "Fuego", "カ", "ひ", "Persona rodeada de chispas", "火山", "かざん", "volcán"),
        JapaneseChar("j_sui", "水", "sui", ScriptType.KANJI, "Naturaleza", 4, "Agua", "スイ", "みず", "Corriente central y salpicaduras", "水曜日", "すいようび", "miércoles"),
        JapaneseChar("j_moku", "木", "moku", ScriptType.KANJI, "Naturaleza", 4, "Árbol / Madera", "モク / ボク", "き", "Tronco con ramas y raíces", "木曜日", "もくようび", "jueves"),
        JapaneseChar("j_tsuchi", "土", "do", ScriptType.KANJI, "Naturaleza", 3, "Tierra", "ド / ト", "つち", "Brote que sale del suelo", "土曜日", "どようび", "sábado"),
        JapaneseChar("j_yama", "山", "san", ScriptType.KANJI, "Naturaleza", 3, "Montaña", "サン", "やま", "Tres picos de montaña", "富士山", "ふじさん", "Monte Fuji"),
        JapaneseChar("j_kawa", "川", "sen", ScriptType.KANJI, "Naturaleza", 3, "Río", "セン", "かわ", "Tres corrientes paralelas", "川口", "かわぐち", "desembocadura"),
        JapaneseChar("j_hito", "人", "jin", ScriptType.KANJI, "Personas", 2, "Persona", "ジン / ニン", "ひと", "Dos piernas caminando", "日本人", "にほんじん", "japonés"),
        JapaneseChar("j_kuchi", "口", "kō", ScriptType.KANJI, "Personas", 3, "Boca", "コウ / ク", "くち", "Una boca abierta", "入口", "いりぐち", "entrada"),
        JapaneseChar("j_me", "目", "moku", ScriptType.KANJI, "Personas", 5, "Ojo", "モク / ボク", "め", "Ojo girado verticalmente", "目薬", "めぐすり", "gotas oculares"),
        JapaneseChar("j_te", "手", "shu", ScriptType.KANJI, "Personas", 4, "Mano", "シュ", "て", "Palma con dedos extendidos", "手紙", "てがみ", "carta"),
        JapaneseChar("j_dai", "大", "dai", ScriptType.KANJI, "Conceptos", 3, "Grande", "ダイ / タイ", "おお(きい)", "Persona abriendo los brazos", "大学", "だいがく", "universidad"),
        JapaneseChar("j_sho", "小", "shō", ScriptType.KANJI, "Conceptos", 3, "Pequeño", "ショウ", "ちい(さい)", "Algo pequeño dividido en tres", "小学校", "しょうがっこう", "escuela primaria"),
        JapaneseChar("j_ue", "上", "jō", ScriptType.KANJI, "Conceptos", 3, "Arriba", "ジョウ", "うえ / あ(がる)", "Indicador sobre la base", "上手", "じょうず", "hábil"),
        JapaneseChar("j_shita", "下", "ka", ScriptType.KANJI, "Conceptos", 3, "Abajo", "カ / ゲ", "した / さ(がる)", "Indicador bajo la línea", "地下鉄", "ちかてつ", "metro"),
        JapaneseChar("j_naka", "中", "chū", ScriptType.KANJI, "Conceptos", 4, "Centro / Dentro", "チュウ", "なか", "Línea que cruza el centro", "中国", "ちゅうごく", "China"),
        JapaneseChar("j_hon", "本", "hon", ScriptType.KANJI, "Conceptos", 5, "Libro / Origen", "ホン", "もと", "Un árbol con marca en la raíz", "本屋", "ほんや", "librería")
    )

    val allCharacters: List<JapaneseChar> = hiraganaList + katakanaList + kanjiList

    fun charactersByScript(script: ScriptType): List<JapaneseChar> = when (script) {
        ScriptType.HIRAGANA -> hiraganaList
        ScriptType.KATAKANA -> katakanaList
        ScriptType.KANJI -> kanjiList
    }

    fun findCharById(id: String): JapaneseChar? = allCharacters.find { it.id == id }

    fun findCharsForText(text: String): List<JapaneseChar> {
        return text.mapNotNull { ch ->
            allCharacters.find { it.glyph == ch.toString() }
        }.distinctBy { it.id }
    }

    val vocabList: List<VocabItem> = listOf(
        VocabItem("v_k1", "コンビニ", "コンビニ", "konbini", "Tienda de conveniencia 24h", VocabCategory.REAL_KATAKANA, "Ciudad", "コンビニでみずをかいます。", "Compro agua en el konbini."),
        VocabItem("v_k2", "コーヒー", "コーヒー", "kōhī", "Café", VocabCategory.REAL_KATAKANA, "Menú", "ホットコーヒーをください。", "Un café caliente, por favor."),
        VocabItem("v_k3", "メニュー", "メニュー", "menyū", "Menú / Carta", VocabCategory.REAL_KATAKANA, "Menú", "メニューをみせてください。", "Muéstreme el menú, por favor."),
        VocabItem("v_k4", "ラーメン", "ラーメン", "rāmen", "Ramen", VocabCategory.REAL_KATAKANA, "Comida", "ラーメンはおいしいです。", "El ramen está delicioso."),
        VocabItem("v_k5", "レシート", "レシート", "reshīto", "Ticket / Recibo", VocabCategory.REAL_KATAKANA, "Konbini", "レシートはいりますか。", "¿Necesita el recibo?"),
        VocabItem("v_k6", "アイス", "アイス", "aisu", "Helado", VocabCategory.REAL_KATAKANA, "Konbini", "アイスがすきです。", "Me gusta el helado."),
        VocabItem("v_k7", "トイレ", "トイレ", "toire", "Baño / Aseo", VocabCategory.REAL_KATAKANA, "Señales", "トイレはどこですか。", "¿Dónde está el baño?"),
        VocabItem("v_k8", "タクシー", "タクシー", "takushī", "Taxi", VocabCategory.REAL_KATAKANA, "Transporte", "タクシーでいきます。", "Voy en taxi."),
        VocabItem("v_k9", "ホテル", "ホテル", "hoteru", "Hotel", VocabCategory.REAL_KATAKANA, "Viajes", "ホテルはえきのまえです。", "El hotel está frente a la estación."),
        VocabItem("v_k10", "スーパー", "スーパー", "sūpā", "Supermercado", VocabCategory.REAL_KATAKANA, "Ciudad", "スーパーでパンをかいます。", "Compro pan en el supermercado."),
        VocabItem("v_k11", "パン", "パン", "pan", "Pan", VocabCategory.REAL_KATAKANA, "Konbini", "あさパンをたべます。", "Como pan por la mañana."),
        VocabItem("v_k12", "レストラン", "レストラン", "resutoran", "Restaurante", VocabCategory.REAL_KATAKANA, "Menú", "このレストランはゆうめいです。", "Este restaurante es famoso."),
        VocabItem("v_k13", "ミルク", "ミルク", "miruku", "Leche", VocabCategory.REAL_KATAKANA, "Konbini", "ミルクをのみます。", "Bebo leche."),
        VocabItem("v_k14", "エレベーター", "エレベーター", "erebētā", "Ascensor", VocabCategory.REAL_KATAKANA, "Señales", "エレベーターはみぎです。", "El ascensor está a la derecha."),
        VocabItem("v_k15", "スマホ", "スマホ", "sumaho", "Teléfono inteligente", VocabCategory.REAL_KATAKANA, "Diario", "スマホでしゃしんをとります。", "Tomo una foto con el móvil."),
        VocabItem("v_k16", "カード", "カード", "kādo", "Tarjeta", VocabCategory.REAL_KATAKANA, "Konbini", "カードではらいます。", "Pago con tarjeta."),
        VocabItem("v_n1", "日本", "にほん", "nihon", "Japón", VocabCategory.JLPT_N5, "N5", "日本にいきたいです。", "Quiero ir a Japón."),
        VocabItem("v_n2", "水", "みず", "mizu", "Agua", VocabCategory.JLPT_N5, "N5", "水を一ぱいください。", "Un vaso de agua, por favor."),
        VocabItem("v_n3", "山", "やま", "yama", "Montaña", VocabCategory.JLPT_N5, "N5", "あそこに山がみえます。", "Allí se ve una montaña."),
        VocabItem("v_n4", "川", "かわ", "kawa", "Río", VocabCategory.JLPT_N5, "N5", "この川はとてもきれいです。", "Este río es muy limpio."),
        VocabItem("v_n5", "木", "き", "ki", "Árbol", VocabCategory.JLPT_N5, "N5", "大きい木があります。", "Hay un árbol grande."),
        VocabItem("v_n6", "本", "ほん", "hon", "Libro", VocabCategory.JLPT_N5, "N5", "毎日、本をよみます。", "Leo un libro todos los días."),
        VocabItem("v_n7", "火", "ひ", "hi", "Fuego", VocabCategory.JLPT_N5, "N5", "火にきをつけてください。", "Ten cuidado con el fuego."),
        VocabItem("v_n8", "月", "つき", "tsuki", "Luna", VocabCategory.JLPT_N5, "N5", "きょうの月はあかるいです。", "La luna de hoy está brillante."),
        VocabItem("v_n9", "目", "め", "me", "Ojo", VocabCategory.JLPT_N5, "N5", "目が大きいです。", "Tiene ojos grandes."),
        VocabItem("v_n10", "口", "くち", "kuchi", "Boca", VocabCategory.JLPT_N5, "N5", "口をあけてください。", "Abra la boca, por favor."),
        VocabItem("v_n11", "手", "て", "te", "Mano", VocabCategory.JLPT_N5, "N5", "手をあらいます。", "Me lavo las manos."),
        VocabItem("v_n12", "人", "ひと", "hito", "Persona", VocabCategory.JLPT_N5, "N5", "あの人はやさしいです。", "Aquella persona es amable."),
        VocabItem("v_n13", "大きい", "おおきい", "ōkii", "Grande", VocabCategory.JLPT_N5, "N5", "大きいまちです。", "Es una ciudad grande."),
        VocabItem("v_n14", "小さい", "ちいさい", "chiisai", "Pequeño", VocabCategory.JLPT_N5, "N5", "小さいねこがいます。", "Hay un gato pequeño."),
        VocabItem("v_n15", "上", "うえ", "ue", "Arriba / Encima", VocabCategory.JLPT_N5, "N5", "つくえの上に本があります。", "Hay un libro sobre la mesa."),
        VocabItem("v_n16", "下", "した", "shita", "Abajo / Debajo", VocabCategory.JLPT_N5, "N5", "いすの下にあります。", "Está debajo de la silla."),
        VocabItem("v_n17", "中", "なか", "naka", "Dentro / Centro", VocabCategory.JLPT_N5, "N5", "かばんの中にあります。", "Está dentro del bolso."),
        VocabItem("v_n18", "入口", "いりぐち", "iriguchi", "Entrada", VocabCategory.JLPT_N5, "N5", "入口はあそこです。", "La entrada está allí."),
        VocabItem("v_g1", "おはよう", "おはよう", "ohayō", "Buenos días", VocabCategory.GREETINGS, "Saludo", "おはよう、げんき？", "Buenos días, ¿cómo estás?"),
        VocabItem("v_g2", "こんにちは", "こんにちは", "konnichiwa", "Hola / Buenas tardes", VocabCategory.GREETINGS, "Saludo", "こんにちは、いい天気ですね。", "Hola, hace buen tiempo."),
        VocabItem("v_g3", "こんばんは", "こんばんは", "konbanwa", "Buenas noches (al llegar)", VocabCategory.GREETINGS, "Saludo", "こんばんは、おかえりなさい。", "Buenas noches, bienvenido."),
        VocabItem("v_g4", "ありがとう", "ありがとう", "arigatō", "Gracias", VocabCategory.GREETINGS, "Cortesía", "いつもありがとう。", "Gracias como siempre."),
        VocabItem("v_g5", "すみません", "すみません", "sumimasen", "Disculpe / Perdón", VocabCategory.GREETINGS, "Cortesía", "すみません、えきはどこですか。", "Disculpe, ¿dónde está la estación?"),
        VocabItem("v_g6", "さようなら", "さようなら", "sayōnara", "Adiós", VocabCategory.GREETINGS, "Despedida", "またあした、さようなら。", "Hasta mañana, adiós."),
        VocabItem("v_g7", "おねがいします", "おねがいします", "onegaishimasu", "Por favor (al pedir)", VocabCategory.GREETINGS, "Cortesía", "これをおねがいします。", "Esto, por favor."),
        VocabItem("v_g8", "はい", "はい", "hai", "Sí", VocabCategory.GREETINGS, "Básico", "はい、わかりました。", "Sí, entendido."),
        VocabItem("v_t1", "一", "いち", "ichi", "Uno (1)", VocabCategory.NUMBERS, "Número", "一つください。", "Uno, por favor."),
        VocabItem("v_t2", "二", "に", "ni", "Dos (2)", VocabCategory.NUMBERS, "Número", "二じにあいましょう。", "Nos vemos a las dos."),
        VocabItem("v_t3", "三", "さん", "san", "Tres (3)", VocabCategory.NUMBERS, "Número", "三ぷんまちます。", "Espero tres minutos."),
        VocabItem("v_t4", "五", "ご", "go", "Cinco (5)", VocabCategory.NUMBERS, "Número", "五がつはあたたかいです。", "Mayo es cálido."),
        VocabItem("v_t5", "十", "じゅう", "jū", "Diez (10)", VocabCategory.NUMBERS, "Número", "十じにねます。", "Duermo a las diez."),
        VocabItem("v_t6", "日", "ひ", "hi", "Día / Sol", VocabCategory.NUMBERS, "Tiempo", "いい日ですね。", "Es un buen día."),
        VocabItem("v_t7", "月曜日", "げつようび", "getsuyōbi", "Lunes", VocabCategory.NUMBERS, "Semana", "月曜日からしごとです。", "Trabajo desde el lunes."),
        VocabItem("v_t8", "土曜日", "どようび", "doyōbi", "Sábado", VocabCategory.NUMBERS, "Semana", "土曜日にえいがをみます。", "El sábado veo una película.")
    )
}
