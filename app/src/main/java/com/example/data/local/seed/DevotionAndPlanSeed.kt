package com.example.data.local.seed

import com.example.data.local.DevotionEntity
import com.example.data.local.ReadingPlanDayEntity
import com.example.data.local.ReadingPlanEntity

object DevotionAndPlanSeed {

    val devotions: List<DevotionEntity> = listOf(
        DevotionEntity(
            id = 1,
            title = "Gembala yang Setia di Pagi Hari",
            themeTag = "Damai",
            bookId = 19,
            chapter = 23,
            verseStart = 1,
            verseEnd = 3,
            reflectionBody = "Sering kali kita memulai hari dengan daftar panjang kekhawatiran dan target yang terasa berat. Mazmur 23 mengajak kita berhenti sejenak dan mengingat siapa yang memegang kendali: Tuhan adalah Gembala kita. Ia tidak hanya menuntun langkah kita, tetapi juga menyediakan ruang hening di air yang tenang agar jiwa yang lelah kembali disegarkan.\n\nHari ini, sebelum melangkah terlalu cepat, serahkan rencana dan kegelisahan Anda ke dalam tuntunan-Nya.",
            prayer = "Tuhan Yesus, Gembala yang baik, tuntunlah langkahku hari ini di jalan kebenaran-Mu. Tenangkan hatiku yang gelisah dan ajar aku untuk bersandar penuh kepada pemeliharaan-Mu. Amin."
        ),
        DevotionEntity(
            id = 2,
            title = "Kekuatan Baru di Tengah Lelah",
            themeTag = "Kekuatan",
            bookId = 23,
            chapter = 40,
            verseStart = 31,
            verseEnd = 31,
            reflectionBody = "Ada musim dalam hidup ketika tenaga terasa habis dan semangat meredup. Firman Tuhan mengingatkan bahwa kekuatan manusia ada batasnya, namun mereka yang menanti-nantikan Tuhan akan menerima pembaruan yang ajaib. Seperti rajawali yang memanfaatkan arus angin untuk terbang tinggi, kita pun belajar mengangkat doa di tengah kesulitan.\n\nJangan terburu-buru menyerah; beristirahatlah sejenak dalam hadirat Tuhan.",
            prayer = "Bapa di sorga, aku datang kepada-Mu dengan segala keterbatasanku. Curahkanlah kekuatan baru bagiku hari ini agar aku dapat berjalan dengan tekun dan penuh pengharapan. Amin."
        ),
        DevotionEntity(
            id = 3,
            title = "Rahmat yang Selalu Baru",
            themeTag = "Syukur",
            bookId = 25,
            chapter = 3,
            verseStart = 22,
            verseEnd = 23,
            reflectionBody = "Setiap matahari terbit adalah pengingat nyata bahwa kasih setia Tuhan tidak pernah usang. Kesalahan hari kemarin tidak menghentikan belas kasihan-Nya hari ini. Di dalam Tuhan, setiap pagi membuka lembaran segar untuk belajar kembali mengasihi, mengampuni, dan mengucap syukur atas berkat-berkat kecil di sekitar kita.",
            prayer = "Tuhan yang penuh rahmat, terima kasih atas pagi baru yang Kau anugerahkan. Ajarku mensyukuri setiap napas dan menjadi saluran kebaikan-Mu bagi sesama. Amin."
        ),
        DevotionEntity(
            id = 4,
            title = "Damai yang Melampaui Akal",
            themeTag = "Doa",
            bookId = 50,
            chapter = 4,
            verseStart = 6,
            verseEnd = 7,
            reflectionBody = "Kekhawatiran tidak pernah menyelesaikan persoalan esok hari, tetapi doa yang disertai ucapan syukur membuka pintu bagi damai sejahtera Allah. Ketika kita menceritakan isi hati kita kepada Tuhan, Ia menjaga pikiran dan perasaan kita seperti benteng yang teduh, bahkan ketika keadaan di luar belum sepenuhnya berubah.",
            prayer = "Ya Tuhan, aku menyerahkan segala kecemasanku ke dalam tangan-Mu. Penuhi hati dan pikiranku dengan damai sejahtera-Mu yang melampaui segala pengertian. Amin."
        ),
        DevotionEntity(
            id = 5,
            title = "Kasih yang Sabar dan Tahan Uji",
            themeTag = "Kasih",
            bookId = 46,
            chapter = 13,
            verseStart = 4,
            verseEnd = 7,
            reflectionBody = "Kasih sejati bukan sekadar perasaan sesaat, melainkan keputusan harian untuk bersabar, murah hati, dan tidak menyimpan kesalahan. Di tengah keluarga, pekerjaan, atau pelayanan, kita sering diuji untuk tetap lembut hati. Marilah kita memohon pertolongan Roh Kudus agar kasih Kristus nyata melalui perkataan dan tindakan sederhana kita.",
            prayer = "Tuhan sumber kasih, ajar aku mengasihi dengan tulus seperti Engkau telah mengasihiku. Lembutkan hatiku agar cepat mengampuni dan sabar terhadap sesamaku. Amin."
        )
    )

    val plans: List<ReadingPlanEntity> = listOf(
        ReadingPlanEntity(
            id = "plan_peace",
            title = "5 Hari Damai di Tengah Badai",
            description = "Temukan ketenangan jiwa melalui mazmur perlindungan dan janji damai sejahtera Yesus.",
            categoryTag = "Damai & Perlindungan",
            totalDays = 5,
            displayOrder = 1
        ),
        ReadingPlanEntity(
            id = "plan_love_faith",
            title = "5 Hari Kasih, Iman & Pengharapan",
            description = "Perjalanan singkat mendalami fondasi iman Kristen dari Perjanjian Lama hingga Baru.",
            categoryTag = "Pertumbuhan Iman",
            totalDays = 5,
            displayOrder = 2
        ),
        ReadingPlanEntity(
            id = "plan_morning_wisdom",
            title = "4 Hari Doa & Hikmat Pagi",
            description = "Membangun kebiasaan teduh pagi dengan Doa Bapa Kami, Amsal, dan Yakobus.",
            categoryTag = "Saat Teduh",
            totalDays = 4,
            displayOrder = 3
        )
    )

    val planDays: List<ReadingPlanDayEntity> = listOf(
        // Plan 1: Damai di Tengah Badai
        ReadingPlanDayEntity(planId = "plan_peace", dayNumber = 1, title = "TUHAN adalah Gembalaku", bookId = 19, chapter = 23, verseStart = 1, verseEnd = 6, summaryText = "Mazmur 23:1-6"),
        ReadingPlanDayEntity(planId = "plan_peace", dayNumber = 2, title = "Diamlah dan Ketahuilah", bookId = 19, chapter = 46, verseStart = 1, verseEnd = 11, summaryText = "Mazmur 46:1-11"),
        ReadingPlanDayEntity(planId = "plan_peace", dayNumber = 3, title = "Lindungan Yang Mahatinggi", bookId = 19, chapter = 91, verseStart = 1, verseEnd = 15, summaryText = "Mazmur 91:1-15"),
        ReadingPlanDayEntity(planId = "plan_peace", dayNumber = 4, title = "Penjaga yang Tidak Terlelap", bookId = 19, chapter = 121, verseStart = 1, verseEnd = 8, summaryText = "Mazmur 121:1-8"),
        ReadingPlanDayEntity(planId = "plan_peace", dayNumber = 5, title = "Damai yang Kutinggalkan", bookId = 43, chapter = 14, verseStart = 1, verseEnd = 27, summaryText = "Yohanes 14:1-27"),

        // Plan 2: Kasih, Iman & Pengharapan
        ReadingPlanDayEntity(planId = "plan_love_faith", dayNumber = 1, title = "Kasih Allah bagi Dunia", bookId = 43, chapter = 3, verseStart = 16, verseEnd = 17, summaryText = "Yohanes 3:16-17"),
        ReadingPlanDayEntity(planId = "plan_love_faith", dayNumber = 2, title = "Lebih dari Pemenang", bookId = 45, chapter = 8, verseStart = 28, verseEnd = 39, summaryText = "Roma 8:28-39"),
        ReadingPlanDayEntity(planId = "plan_love_faith", dayNumber = 3, title = "Nyanyian tentang Kasih", bookId = 46, chapter = 13, verseStart = 1, verseEnd = 13, summaryText = "1 Korintus 13:1-13"),
        ReadingPlanDayEntity(planId = "plan_love_faith", dayNumber = 4, title = "Hakikat Iman Sejati", bookId = 58, chapter = 11, verseStart = 1, verseEnd = 6, summaryText = "Ibrani 11:1-6"),
        ReadingPlanDayEntity(planId = "plan_love_faith", dayNumber = 5, title = "Segala Sesuatu Baru", bookId = 66, chapter = 21, verseStart = 3, verseEnd = 5, summaryText = "Wahyu 21:3-5"),

        // Plan 3: Doa & Hikmat Pagi
        ReadingPlanDayEntity(planId = "plan_morning_wisdom", dayNumber = 1, title = "Percaya dengan Segenap Hati", bookId = 20, chapter = 3, verseStart = 3, verseEnd = 6, summaryText = "Amsal 3:3-6"),
        ReadingPlanDayEntity(planId = "plan_morning_wisdom", dayNumber = 2, title = "Doa Bapa Kami", bookId = 40, chapter = 6, verseStart = 9, verseEnd = 13, summaryText = "Matius 6:9-13"),
        ReadingPlanDayEntity(planId = "plan_morning_wisdom", dayNumber = 3, title = "Doa dengan Ucapan Syukur", bookId = 50, chapter = 4, verseStart = 4, verseEnd = 13, summaryText = "Filipi 4:4-13"),
        ReadingPlanDayEntity(planId = "plan_morning_wisdom", dayNumber = 4, title = "Meminta Hikmat dari Allah", bookId = 59, chapter = 1, verseStart = 2, verseEnd = 12, summaryText = "Yakobus 1:2-12")
    )
}
