package com.example.data.local.seed

import com.example.data.local.BibleBookEntity
import com.example.data.local.BibleVersionEntity

object BibleCatalogSeed {

    val versions: List<BibleVersionEntity> = listOf(
        BibleVersionEntity(
            code = "TB",
            name = "Terjemahan Baru",
            shortDescription = "Terjemahan Indonesia standar yang akrab dan puitis",
            languageTag = "id-ID",
            isOfflineReady = true,
            displayOrder = 1
        ),
        BibleVersionEntity(
            code = "TL",
            name = "Terjemahan Lama",
            shortDescription = "Gaya bahasa Indonesia klasik bernuansa agung",
            languageTag = "id-ID",
            isOfflineReady = true,
            displayOrder = 2
        ),
        BibleVersionEntity(
            code = "BIS",
            name = "Bahasa Indonesia Sehari-hari",
            shortDescription = "Bahasa lugas dan mudah dipahami semua usia",
            languageTag = "id-ID",
            isOfflineReady = true,
            displayOrder = 3
        ),
        BibleVersionEntity(
            code = "KJV",
            name = "King James Version",
            shortDescription = "Classic English translation (1769 text)",
            languageTag = "en-US",
            isOfflineReady = true,
            displayOrder = 4
        ),
        BibleVersionEntity(
            code = "NIAS",
            name = "Li Niha (Suku Nias)",
            shortDescription = "Soera Ni'amoni'ö • Bahasa daerah Kepulauan Nias",
            languageTag = "id-ID",
            isOfflineReady = true,
            displayOrder = 5
        ),
        BibleVersionEntity(
            code = "JAWA",
            name = "Basa Jawa",
            shortDescription = "Kitab Suci • Bahasa daerah Jawa (Ngoko-Madya)",
            languageTag = "jv-ID",
            isOfflineReady = true,
            displayOrder = 6
        ),
        BibleVersionEntity(
            code = "SUNDA",
            name = "Basa Sunda",
            shortDescription = "Kitab Suci • Bahasa daerah Sunda, Jawa Barat",
            languageTag = "su-ID",
            isOfflineReady = true,
            displayOrder = 7
        ),
        BibleVersionEntity(
            code = "BATAK",
            name = "Hata Batak Toba",
            shortDescription = "Bibel • Bahasa daerah suku Batak Toba",
            languageTag = "id-ID",
            isOfflineReady = true,
            displayOrder = 8
        )
    )

    val books: List<BibleBookEntity> = listOf(
        // Perjanjian Lama (1..39)
        BibleBookEntity(1, "GEN", "Kejadian", "Genesis", "Kej", "PL", 50),
        BibleBookEntity(2, "EXO", "Keluaran", "Exodus", "Kel", "PL", 40),
        BibleBookEntity(3, "LEV", "Imamat", "Leviticus", "Ima", "PL", 27),
        BibleBookEntity(4, "NUM", "Bilangan", "Numbers", "Bil", "PL", 36),
        BibleBookEntity(5, "DEU", "Ulangan", "Deuteronomy", "Ul", "PL", 34),
        BibleBookEntity(6, "JOS", "Yosua", "Joshua", "Yos", "PL", 24),
        BibleBookEntity(7, "JDG", "Hakim-hakim", "Judges", "Hak", "PL", 21),
        BibleBookEntity(8, "RUT", "Rut", "Ruth", "Rut", "PL", 4),
        BibleBookEntity(9, "1SA", "1 Samuel", "1 Samuel", "1Sam", "PL", 31),
        BibleBookEntity(10, "2SA", "2 Samuel", "2 Samuel", "2Sam", "PL", 24),
        BibleBookEntity(11, "1KI", "1 Raja-raja", "1 Kings", "1Raj", "PL", 22),
        BibleBookEntity(12, "2KI", "2 Raja-raja", "2 Kings", "2Raj", "PL", 25),
        BibleBookEntity(13, "1CH", "1 Tawarikh", "1 Chronicles", "1Taw", "PL", 29),
        BibleBookEntity(14, "2CH", "2 Tawarikh", "2 Chronicles", "2Taw", "PL", 36),
        BibleBookEntity(15, "EZR", "Ezra", "Ezra", "Ezr", "PL", 10),
        BibleBookEntity(16, "NEH", "Nehemia", "Nehemiah", "Neh", "PL", 13),
        BibleBookEntity(17, "EST", "Ester", "Esther", "Est", "PL", 10),
        BibleBookEntity(18, "JOB", "Ayub", "Job", "Ayb", "PL", 42),
        BibleBookEntity(19, "PSA", "Mazmur", "Psalms", "Mzm", "PL", 150),
        BibleBookEntity(20, "PRO", "Amsal", "Proverbs", "Ams", "PL", 31),
        BibleBookEntity(21, "ECC", "Pengkhotbah", "Ecclesiastes", "Pkh", "PL", 12),
        BibleBookEntity(22, "SNG", "Kidung Agung", "Song of Solomon", "Kid", "PL", 8),
        BibleBookEntity(23, "ISA", "Yesaya", "Isaiah", "Yes", "PL", 66),
        BibleBookEntity(24, "JER", "Yeremia", "Jeremiah", "Yer", "PL", 52),
        BibleBookEntity(25, "LAM", "Ratapan", "Lamentations", "Rat", "PL", 5),
        BibleBookEntity(26, "EZK", "Yehezkiel", "Ezekiel", "Yeh", "PL", 48),
        BibleBookEntity(27, "DAN", "Daniel", "Daniel", "Dan", "PL", 12),
        BibleBookEntity(28, "HOS", "Hosea", "Hosea", "Hos", "PL", 14),
        BibleBookEntity(29, "JOL", "Yoel", "Joel", "Yl", "PL", 3),
        BibleBookEntity(30, "AMO", "Amos", "Amos", "Am", "PL", 9),
        BibleBookEntity(31, "OBA", "Obaja", "Obadiah", "Ob", "PL", 1),
        BibleBookEntity(32, "JON", "Yunus", "Jonah", "Yun", "PL", 4),
        BibleBookEntity(33, "MIC", "Mikha", "Micah", "Mi", "PL", 7),
        BibleBookEntity(34, "NAM", "Nahum", "Nahum", "Nah", "PL", 3),
        BibleBookEntity(35, "HAB", "Habakuk", "Habakkuk", "Hab", "PL", 3),
        BibleBookEntity(36, "ZEP", "Zefanya", "Zephaniah", "Zef", "PL", 3),
        BibleBookEntity(37, "HAG", "Hagai", "Haggai", "Hag", "PL", 2),
        BibleBookEntity(38, "ZEC", "Zakharia", "Zechariah", "Za", "PL", 14),
        BibleBookEntity(39, "MAL", "Maleakhi", "Malachi", "Mal", "PL", 4),

        // Perjanjian Baru (40..66)
        BibleBookEntity(40, "MAT", "Matius", "Matthew", "Mat", "PB", 28),
        BibleBookEntity(41, "MRK", "Markus", "Mark", "Mrk", "PB", 16),
        BibleBookEntity(42, "LUK", "Lukas", "Luke", "Luk", "PB", 24),
        BibleBookEntity(43, "JHN", "Yohanes", "John", "Yoh", "PB", 21),
        BibleBookEntity(44, "ACT", "Kisah Para Rasul", "Acts", "Kis", "PB", 28),
        BibleBookEntity(45, "ROM", "Roma", "Romans", "Rm", "PB", 16),
        BibleBookEntity(46, "1CO", "1 Korintus", "1 Corinthians", "1Kor", "PB", 16),
        BibleBookEntity(47, "2CO", "2 Korintus", "2 Corinthians", "2Kor", "PB", 13),
        BibleBookEntity(48, "GAL", "Galatia", "Galatians", "Gal", "PB", 6),
        BibleBookEntity(49, "EPH", "Efesus", "Ephesians", "Ef", "PB", 6),
        BibleBookEntity(50, "PHP", "Filipi", "Philippians", "Flp", "PB", 4),
        BibleBookEntity(51, "COL", "Kolose", "Colossians", "Kol", "PB", 4),
        BibleBookEntity(52, "1TH", "1 Tesalonika", "1 Thessalonians", "1Tes", "PB", 5),
        BibleBookEntity(53, "2TH", "2 Tesalonika", "2 Thessalonians", "2Tes", "PB", 3),
        BibleBookEntity(54, "1TI", "1 Timotius", "1 Timothy", "1Tim", "PB", 6),
        BibleBookEntity(55, "2TI", "2 Timotius", "2 Timothy", "2Tim", "PB", 4),
        BibleBookEntity(56, "TIT", "Titus", "Titus", "Tit", "PB", 3),
        BibleBookEntity(57, "PHM", "Filemon", "Philemon", "Flm", "PB", 1),
        BibleBookEntity(58, "HEB", "Ibrani", "Hebrews", "Ibr", "PB", 13),
        BibleBookEntity(59, "JAS", "Yakobus", "James", "Yak", "PB", 5),
        BibleBookEntity(60, "1PE", "1 Petrus", "1 Peter", "1Ptr", "PB", 5),
        BibleBookEntity(61, "2PE", "2 Petrus", "2 Peter", "2Ptr", "PB", 3),
        BibleBookEntity(62, "1JN", "1 Yohanes", "1 John", "1Yoh", "PB", 5),
        BibleBookEntity(63, "2JN", "2 Yohanes", "2 John", "2Yoh", "PB", 1),
        BibleBookEntity(64, "3JN", "3 Yohanes", "3 John", "3Yoh", "PB", 1),
        BibleBookEntity(65, "JUD", "Yudas", "Jude", "Yud", "PB", 1),
        BibleBookEntity(66, "REV", "Wahyu", "Revelation", "Why", "PB", 22)
    )
}
