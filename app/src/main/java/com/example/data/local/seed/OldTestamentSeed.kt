package com.example.data.local.seed

import com.example.data.local.BibleVerseEntity

internal fun multiVerse(
    bookId: Int,
    chapter: Int,
    verse: Int,
    tags: String,
    tb: String,
    tl: String,
    bis: String,
    kjv: String
): List<BibleVerseEntity> = listOf(
    BibleVerseEntity(versionCode = "TB", bookId = bookId, chapter = chapter, verse = verse, text = tb, topicTags = tags),
    BibleVerseEntity(versionCode = "TL", bookId = bookId, chapter = chapter, verse = verse, text = tl, topicTags = tags),
    BibleVerseEntity(versionCode = "BIS", bookId = bookId, chapter = chapter, verse = verse, text = bis, topicTags = tags),
    BibleVerseEntity(versionCode = "KJV", bookId = bookId, chapter = chapter, verse = verse, text = kjv, topicTags = tags)
)

object OldTestamentSeed {

    fun allVerses(): List<BibleVerseEntity> = buildList {
        // Kejadian 1 (bookId = 1)
        addAll(multiVerse(1, 1, 1, "penciptaan,iman,awal",
            "Pada mulanya Allah menciptakan langit dan bumi.",
            "Pada mulanya dijadikan Allah akan langit dan bumi.",
            "Pada mulanya Allah menciptakan langit dan bumi.",
            "In the beginning God created the heaven and the earth."))
        addAll(multiVerse(1, 1, 2, "penciptaan,roh",
            "Bumi belum berbentuk dan kosong; gelap gulita menutupi samudera raya, dan Roh Allah melayang-layang di atas permukaan air.",
            "Maka bumi itu lagi tiada berketentuan dan hampa adanya, dan gelap ada di atas muka tubir itu; maka Roh Allah melayang-layang di atas muka air itu.",
            "Bumi itu belum berbentuk dan kosong. Gelap gulita meliputi samudra raya, dan kuasa Allah melayang-layang di atas air.",
            "And the earth was without form, and void; and darkness was upon the face of the deep. And the Spirit of God moved upon the face of the waters."))
        addAll(multiVerse(1, 1, 3, "penciptaan,terang,harapan",
            "Berfirmanlah Allah: \"Jadilah terang.\" Lalu terang itu jadi.",
            "Maka berfirmanlah Allah: Hendaklah ada terang! Maka terang pun jadilah.",
            "Lalu Allah berkata, \"Jadilah terang!\" Maka terjadilah terang.",
            "And God said, Let there be light: and there was light."))
        addAll(multiVerse(1, 1, 4, "penciptaan,terang,kebaikan",
            "Allah melihat bahwa terang itu baik, lalu dipisahkan-Nyalah terang itu dari gelap.",
            "Maka dilihat Allah akan terang itu baik adanya, lalu diceraikan Allah terang itu dengan gelap.",
            "Allah melihat bahwa terang itu baik, lalu dipisahkan-Nya terang itu dari gelap.",
            "And God saw the light, that it was good: and God divided the light from the darkness."))
        addAll(multiVerse(1, 1, 5, "penciptaan,terang",
            "Dan Allah menamai terang itu siang, dan gelap itu malam. Jadilah petang dan jadilah pagi, itulah hari pertama.",
            "Maka dinamai Allah akan terang itu siang, dan akan gelap itu malam. Maka jadilah petang dan jadilah pagi, itulah hari yang pertama.",
            "Allah menamai terang itu \"Siang\", dan gelap itu \"Malam\". Itulah hari pertama.",
            "And God called the light Day, and the darkness he called Night. And the evening and the morning were the first day."))
        addAll(multiVerse(1, 1, 27, "penciptaan,manusia,identitas",
            "Maka Allah menciptakan manusia itu menurut gambar-Nya, menurut gambar Allah diciptakan-Nya dia; laki-laki dan perempuan diciptakan-Nya mereka.",
            "Maka dijadikan Allah akan manusia itu atas peta-Nya, maka atas peta Allah dijadikan-Nya dia; laki-laki dan perempuan dijadikan-Nya mereka itu.",
            "Maka Allah menciptakan manusia menurut gambar-Nya sendiri; laki-laki dan perempuan diciptakan-Nya mereka.",
            "So God created man in his own image, in the image of God created he him; male and female created he them."))
        addAll(multiVerse(1, 1, 31, "penciptaan,kebaikan,syukur",
            "Maka Allah melihat segala yang dijadikan-Nya itu, sungguh amat baik. Jadilah petang dan jadilah pagi, itulah hari keenam.",
            "Maka dilihat Allah akan segala sesuatu yang telah dijadikan-Nya, sesungguhnya amat baik adanya. Maka jadilah petang dan jadilah pagi, itulah hari yang keenam.",
            "Allah melihat segala yang diciptakan-Nya itu sungguh amat baik. Itulah hari keenam.",
            "And God saw every thing that he had made, and, behold, it was very good. And the evening and the morning were the sixth day."))

        // Yosua 1 (bookId = 6)
        addAll(multiVerse(6, 1, 8, "firman,hikmat,kekuatan",
            "Janganlah engkau lupa memperkatakan kitab Taurat ini, tetapi renungkanlah itu siang dan malam, supaya engkau bertindak hati-hati sesuai dengan segala yang tertulis di dalamnya, sebab dengan demikian perjalananmu akan berhasil dan engkau akan beruntung.",
            "Janganlah kitab Taurat ini lepas dari pada mulutmu, melainkan hendaklah engkau memperhatikan dia siang dan malam, supaya engkau memeliharakan segala yang tersurat dalamnya; karena demikian engkau akan menujukan jalanmu dan berbahagia.",
            "Bacalah buku hukum ini setiap hari, dan renungkanlah siang dan malam, supaya engkau menaati segala yang tertulis di dalamnya. Maka hidupmu akan berhasil dan beruntung.",
            "This book of the law shall not depart out of thy mouth; but thou shalt meditate therein day and night, that thou mayest observe to do according to all that is written therein: for then thou shalt make thy way prosperous, and then thou shalt have good success."))
        addAll(multiVerse(6, 1, 9, "kekuatan,keberanian,perlindungan,iman",
            "Bukankah telah Kuperintahkan kepadamu: kuatkan dan teguhkanlah hatimu? Janganlah kecut dan tawar hati, sebab TUHAN, Allahmu, menyertai engkau, ke manapun engkau pergi.",
            "Bukankah sudah Aku berpesan kepadamu: Kuatkanlah dan tetapkanlah hatimu! Janganlah takut dan janganlah tawar hati, karena Tuhan, Allahmu, adalah beserta dengan dikau barang ke mana pun engkau pergi.",
            "Ingatlah perintah-Ku ini: Tabahkanlah hatimu dan jangan gentar. Jangan takut atau putus asa, sebab Aku, TUHAN Allahmu, menyertai engkau ke mana saja engkau pergi.",
            "Have not I commanded thee? Be strong and of a good courage; be not afraid, neither be thou dismayed: for the Lord thy God is with thee whithersoever thou goest."))

        // Mazmur 1 (bookId = 19)
        addAll(multiVerse(19, 1, 1, "hikmat,berkat,sukacita",
            "Berbahagialah orang yang tidak berjalan menurut nasihat orang fasik, yang tidak berdiri di jalan orang berdosa, dan yang tidak duduk dalam kumpulan pencemooh,",
            "Berbahagialah orang yang tiada berjalan menurut bicara orang fasik, dan yang tiada berdiri di jalan orang berdosa, dan yang tiada duduk di tempat duduk orang pengolok-olok;",
            "Berbahagialah orang yang tidak mengikuti nasihat orang jahat, tidak meniru perbuatan orang berdosa, dan tidak bergaul dengan orang yang suka mengejek Allah.",
            "Blessed is the man that walketh not in the counsel of the ungodly, nor standeth in the way of sinners, nor sitteth in the seat of the scornful."))
        addAll(multiVerse(19, 1, 2, "firman,doa,sukacita",
            "tetapi yang kesukaannya ialah Taurat TUHAN, dan yang merenungkan Taurat itu siang dan malam.",
            "Melainkan kesukaannya dalam hukum Tuhan, dan direnungkannya hukum itu siang dan malam.",
            "Sebaliknya, ia senang akan ajaran TUHAN, dan merenungkannya siang dan malam.",
            "But his delight is in the law of the Lord; and in his law doth he meditate day and night."))
        addAll(multiVerse(19, 1, 3, "berkat,ketekunan,pengharapan",
            "Ia seperti pohon, yang ditanam di tepi aliran air, yang menghasilkan buahnya pada musimnya, dan yang tidak layu daunnya; apa saja yang diperbuatnya berhasil.",
            "Maka ia akan seperti pohon kayu yang tertanam di tepi sungai, yang memberi buahnya pada musimnya, dan daunnya pun tiada layu; maka segala sesuatu yang diperbuatnya itu akan menjadi selamat.",
            "Ia seperti pohon yang tumbuh di tepi sungai; selalu berbuah pada musimnya, dan daunnya tidak pernah layu. Segala usahanya akan berhasil.",
            "And he shall be like a tree planted by the rivers of water, that bringeth forth his fruit in his season; his leaf also shall not wither; and whatsoever he doeth shall prosper."))
        addAll(multiVerse(19, 1, 4, "hikmat",
            "Bukan demikian orang fasik: mereka seperti sekam yang ditiupkan angin.",
            "Bukannya demikian hal orang fasik, melainkan mereka itu seperti sekam yang ditiup angin.",
            "Tidak demikian dengan orang jahat; mereka seperti sekam yang diterbangkan angin.",
            "The ungodly are not so: but are like the chaff which the wind driveth away."))
        addAll(multiVerse(19, 1, 5, "kebenaran",
            "Sebab itu orang fasik tidak akan tahan dalam penghakiman, begitu pula orang berdosa dalam perkumpulan orang benar;",
            "Sebab itu tiada dapat orang fasik berdiri dalam hukum, dan orang berdosa pun tiada dalam sidang orang benar.",
            "Orang jahat tidak tahan menghadapi penghakiman Allah; orang berdosa terpisah dari umat Allah.",
            "Therefore the ungodly shall not stand in the judgment, nor sinners in the congregation of the righteous."))
        addAll(multiVerse(19, 1, 6, "kebenaran,perlindungan",
            "sebab TUHAN mengenal jalan orang benar, tetapi jalan orang fasik menuju kebinasaan.",
            "Karena Tuhan mengetahui jalan orang benar, tetapi jalan orang fasik itu akan binasa.",
            "TUHAN melindungi jalan hidup orang benar, tetapi jalan hidup orang jahat menuju kebinasaan.",
            "For the Lord knoweth the way of the righteous: but the way of the ungodly shall perish."))

        // Mazmur 23 (complete chapter)
        addAll(multiVerse(19, 23, 1, "damai,perlindungan,iman,syukur",
            "Mazmur Daud. TUHAN adalah gembalaku, takkan kekurangan aku.",
            "Mazmur Daud. Bahwa Tuhan itulah gembalaku; tiada aku akan kekurangan.",
            "Mazmur Daud. TUHAN adalah gembalaku; aku takkan kekurangan apa-apa.",
            "A Psalm of David. The Lord is my shepherd; I shall not want."))
        addAll(multiVerse(19, 23, 2, "damai,ketenangan,perlindungan",
            "Ia membaringkan aku di padang yang berumput hijau, Ia membimbing aku ke air yang tenang;",
            "Dibaringkan-Nya aku di padang yang berumput hijau; dihantarkan-Nya aku ke tepi air yang tenang.",
            "Ia membaringkan aku di padang rumput yang hijau, dan membimbing aku ke air yang tenang.",
            "He maketh me to lie down in green pastures: he leadeth me beside the still waters."))
        addAll(multiVerse(19, 23, 3, "damai,kekuatan,kebenaran",
            "Ia menyegarkan jiwaku. Ia menuntun aku di jalan yang benar oleh karena nama-Nya.",
            "Disegarkan-Nya jiwaku, dipimpin-Nya aku pada jalan kebenaran karena sebab nama-Nya.",
            "Ia memulihkan tenagaku yang lemah; Ia menuntun aku di jalan yang benar demi nama-Nya.",
            "He restoreth my soul: he leadeth me in the paths of righteousness for his name's sake."))
        addAll(multiVerse(19, 23, 4, "perlindungan,keberanian,damai,kekuatan",
            "Sekalipun aku berjalan dalam lembah kekelaman, aku tidak takut bahaya, sebab Engkau besertaku; gada-Mu dan tongkat-Mu, itulah yang menghibur aku.",
            "Jikalau aku berjalan dalam lembah bayang-bayang maut sekalipun, tiada aku takut bahaya, karena Engkau juga sertaku; bahwa gada-Mu dan tongkat-Mu itulah menghiburkan daku.",
            "Sekalipun aku berjalan melalui lembah yang gelap, aku tidak takut akan bahaya, sebab Engkau besertaku; tongkat gembala-Mu melindungi dan menghibur aku.",
            "Yea, though I walk through the valley of the shadow of death, I will fear no evil: for thou art with me; thy rod and thy staff they comfort me."))
        addAll(multiVerse(19, 23, 5, "berkat,syukur,perlindungan",
            "Engkau menyediakan hidangan bagiku, di hadapan lawanku; Engkau mengurapi kepalaku dengan minyak; pialaku penuh melimpah.",
            "Engkau juga yang menyediakan suatu meja di hadapanku di muka segala seteruku; Engkau mengurapi kepalaku dengan minyak; pialaku penuh berlimpah-limpah.",
            "Engkau menjamu aku di hadapan musuh-musuhku; Engkau menyambut aku sebagai tamu terhormat, dan mengisi penuh cawanku sampai melimpah.",
            "Thou preparest a table before me in the presence of mine enemies: thou anointest my head with oil; my cup runneth over."))
        addAll(multiVerse(19, 23, 6, "kasih,pengharapan,damai,syukur",
            "Kebajikan dan kemurahan belaka akan mengikuti aku, seumur hidupku; dan aku akan diam dalam rumah TUHAN sepanjang masa.",
            "Bahwa sesungguhnya kebajikan dan kemurahan akan mengikut daku segala hari umur hidupku, dan aku akan diam dalam rumah Tuhan sampai selama-lamanya.",
            "Kebaikan dan kasih-Mu mengikuti aku seumur hidupku; aku akan tinggal di rumah-Mu selama-lamanya.",
            "Surely goodness and mercy shall follow me all the days of my life: and I will dwell in the house of the Lord for ever."))

        // Mazmur 46 (selected complete key verses 1-11)
        addAll(multiVerse(19, 46, 1, "perlindungan,kekuatan,iman",
            "Allah itu bagi kita tempat perlindungan dan kekuatan, sebagai penolong dalam kesesakan sangat terbukti.",
            "Bahwa Allah itulah bagi kita perlindungan dan kuat, penolong yang amat sedia dalam hal kesukaran.",
            "Allah adalah tempat perlindungan dan kekuatan kita; Ia selalu siap menolong pada waktu kesusahan.",
            "God is our refuge and strength, a very present help in trouble."))
        addAll(multiVerse(19, 46, 2, "keberanian,damai,perlindungan",
            "Sebab itu kita tidak akan takut, sekalipun bumi berubah, sekalipun gunung-gunung goncang di dalam laut;",
            "Sebab itu tiada kita takut, jikalau bumi bergoncang sekalipun, dan jikalau segala gunung terjatuh ke dalam laut.",
            "Sebab itu kita takkan takut, walaupun bumi berguncang dan gunung-gunung runtuh ke dalam laut,",
            "Therefore will not we fear, though the earth be removed, and though the mountains be carried into the midst of the sea;"))
        addAll(multiVerse(19, 46, 10, "damai,ketenangan,iman",
            "\"Diamlah dan ketahuilah, bahwa Akulah Allah! Aku ditinggikan di antara bangsa-bangsa, ditinggikan di bumi!\"",
            "Diamlah kamu dan ketahuilah bahwa Akulah Allah; maka Aku akan dipermuliakan di antara segala bangsa dan dipermuliakan di atas bumi.",
            "\"Tenanglah dan ketahuilah bahwa Akulah Allah; Aku diagungkan di antara bangsa-bangsa dan di seluruh bumi.\"",
            "Be still, and know that I am God: I will be exalted among the heathen, I will be exalted in the earth."))
        addAll(multiVerse(19, 46, 11, "perlindungan,kekuatan",
            "TUHAN semesta alam menyertai kita, kota benteng kita ialah Allah Yakub. Sela",
            "Bahwa Tuhan serwa sekalian alam adalah beserta dengan kita; Allah Yakub itu menjadi kota perlindungan kita. Sela.",
            "TUHAN Yang Mahakuasa menyertai kita; Allah Yakub adalah benteng kita.",
            "The Lord of hosts is with us; the God of Jacob is our refuge. Selah."))

        // Mazmur 91 (key verses 1-16)
        addAll(multiVerse(19, 91, 1, "perlindungan,damai,iman",
            "Orang yang duduk dalam lindungan Yang Mahatinggi dan bermalam dalam naungan Yang Mahakuasa",
            "Barangsiapa yang duduk di bawah lindung Yang Mahatinggi, ia akan bermalam di bawah naung Yang Mahakuasa.",
            "Orang yang berlindung kepada Yang Mahatinggi dan tinggal dalam naungan Yang Mahakuasa,",
            "He that dwelleth in the secret place of the most High shall abide under the shadow of the Almighty."))
        addAll(multiVerse(19, 91, 2, "perlindungan,iman,keberanian",
            "akan berkata kepada TUHAN: \"Tempat perlindunganku dan kubu pertahananku, Allahku, yang kupercayai.\"",
            "Ia akan berkata kepada Tuhan: Engkaulah tempat perlindunganku dan kota bentengku, ya Allahku, kepada-Mu juga aku percaya.",
            "berkata kepada TUHAN, \"Engkaulah pelindung dan bentengku; Allahku yang kupercaya.\"",
            "I will say of the Lord, He is my refuge and my fortress: my God; in him will I trust."))
        addAll(multiVerse(19, 91, 4, "perlindungan,kasih,damai",
            "Dengan kepak-Nya Ia akan menudungi engkau, di bawah sayap-Nya engkau akan berlindung, kesetiaan-Nya ialah perisai dan pagar tembok.",
            "Dengan bulu-Nya ditudungi-Nya engkau, dan di bawah sayap-Nya engkau akan bernaung; bahwa kebenaran-Nya menjadi perisai dan keperwiraan.",
            "Ia akan melindungi engkau dengan sayap-Nya; di bawah lindungan-Nya engkau aman. Kesetiaan-Nya menjadi perisai yang melindungimu.",
            "He shall cover thee with his feathers, and under his wings shalt thou trust: his truth shall be thy shield and buckler."))
        addAll(multiVerse(19, 91, 11, "perlindungan,keamanan",
            "Sebab malaikat-malaikat-Nya akan diperintahkan-Nya kepadamu untuk menjaga engkau di segala jalanmu.",
            "Karena disuruhkan-Nya kelak malaikat-Nya kepadamu akan memeliharakan dikau pada segala jalanmu.",
            "Sebab Allah akan memerintahkan malaikat-malaikat-Nya untuk menjaga engkau ke mana pun engkau pergi.",
            "For he shall give his angels charge over thee, to keep thee in all thy ways."))
        addAll(multiVerse(19, 91, 15, "doa,perlindungan,pengharapan",
            "Bila ia berseru kepada-Ku, Aku akan menjawab, Aku akan menyertai dia dalam kesesakan, Aku akan meluputkannya dan memuliakannya.",
            "Apabila ia berseru kepada-Ku, maka Aku akan menyahut akan dia; Aku akan beserta dengan dia dalam kesesakan; Aku akan melepaskan dia dan memuliakan dia.",
            "Kalau ia berseru kepada-Ku, Aku akan menjawabnya; Aku akan menyertainya waktu ia susah, lalu membebaskan dan menghormatinya.",
            "He shall call upon me, and I will answer him: I will be with him in trouble; I will deliver him, and honour him."))

        // Mazmur 121 (complete chapter 1-8)
        addAll(multiVerse(19, 121, 1, "pengharapan,doa,perlindungan",
            "Nyanyian ziarah. Aku melayangkan mataku ke gunung-gunung; dari manakah akan datang pertolonganku?",
            "Nyanyian ziarah. Aku mengangkat mataku ke gunung-gunung; dari manakah gerangan datang pertolonganku?",
            "Nyanyian ziarah. Aku memandang ke gunung-gunung; dari manakah datangnya pertolonganku?",
            "A Song of degrees. I will lift up mine eyes unto the hills, from whence cometh my help."))
        addAll(multiVerse(19, 121, 2, "perlindungan,iman,penciptaan",
            "Pertolonganku ialah dari TUHAN, yang menjadikan langit dan bumi.",
            "Bahwa pertolonganku datang dari pada Tuhan, yang telah menjadikan langit dan bumi.",
            "Pertolonganku datang dari TUHAN, yang menciptakan langit dan bumi.",
            "My help cometh from the Lord, which made heaven and earth."))
        addAll(multiVerse(19, 121, 3, "perlindungan,kekuatan",
            "Ia takkan membiarkan kakimu goyah, Penjagamu tidak akan terlelap.",
            "Tiada akan dibiarkan-Nya kakimu tergelincir, dan Penjagamu pun tiada akan mengantuk.",
            "Ia tidak akan membiarkan engkau jatuh; Penjagamu tidak pernah mengantuk.",
            "He will not suffer thy foot to be moved: he that keepeth thee will not slumber."))
        addAll(multiVerse(19, 121, 4, "perlindungan,iman",
            "Sesungguhnya tidak terlelap dan tidak tertidur Penjaga Israel.",
            "Sesungguhnya tiada mengantuk dan tiada tertidur Penjaga Israel itu.",
            "Sungguh, Penjaga umat Israel tidak pernah mengantuk atau tidur.",
            "Behold, he that keepeth Israel shall neither slumber nor sleep."))
        addAll(multiVerse(19, 121, 5, "perlindungan,damai",
            "TUHANlah Penjagamu, TUHANlah naunganmu di sebelah tangan kananmu.",
            "Tuhanlah Penjagamu; Tuhanlah naunganmu pada sebelah tangan kananmu.",
            "TUHAN sendiri yang menjagamu; Ia berada di sampingmu untuk melindungimu.",
            "The Lord is thy keeper: the Lord is thy shade upon thy right hand."))
        addAll(multiVerse(19, 121, 6, "perlindungan",
            "Matahari tidak menyakiti engkau pada waktu siang, atau bulan pada waktu malam.",
            "Matahari tiada akan menyakiti engkau pada siang hari, dan bulan pun tiada pada malam hari.",
            "Engkau takkan disakiti oleh panas matahari di siang hari atau sinar bulan di malam hari.",
            "The sun shall not smite thee by day, nor the moon by night."))
        addAll(multiVerse(19, 121, 7, "perlindungan,damai",
            "TUHAN akan menjaga engkau terhadap segala kecelakaan; Ia akan menjaga nyawamu.",
            "Tuhan akan memeliharakan dikau dari pada segala kejahatan; dipeliharakan-Nya juga jiwamu.",
            "TUHAN menjaga engkau dari segala bahaya; Ia melindungi hidupmu.",
            "The Lord shall preserve thee from all evil: he shall preserve thy soul."))
        addAll(multiVerse(19, 121, 8, "perlindungan,pengharapan,damai",
            "TUHAN akan menjaga keluar masukmu, dari sekarang sampai selama-lamanya.",
            "Tuhan akan memeliharakan keluar masukmu dari sekarang sampai selama-lamanya.",
            "TUHAN menjaga engkau ke mana pun engkau pergi, sekarang dan sampai selama-lamanya.",
            "The Lord shall preserve thy going out and thy coming in from this time forth, and even for evermore."))

        // Amsal 3 (bookId = 20)
        addAll(multiVerse(20, 3, 3, "kasih,kebenaran,keluarga",
            "Janganlah kiranya kasih dan setia meninggalkan engkau! Kalungkanlah itu pada lehermu, tuliskanlah itu pada loh hatimu,",
            "Janganlah kemurahan dan kebenaran meninggalkan dikau; tambatkanlah dia pada lehermu, dan suratkanlah dia pada loh hatimu.",
            "Janganlah pernah berhenti mengasihi dan bersikap setia. Jadikanlah itu kalung di lehermu, dan tulislah di dalam hatimu.",
            "Let not mercy and truth forsake thee: bind them about thy neck; write them upon the table of thine heart:"))
        addAll(multiVerse(20, 3, 5, "iman,hikmat,pengharapan",
            "Percayalah kepada TUHAN dengan segenap hatimu, dan janganlah bersandar kepada pengertianmu sendiri.",
            "Haraplah kepada Tuhan dengan segenap hatimu, dan janganlah bersandar kepada akalmu sendiri.",
            "Percayalah kepada TUHAN dengan sepenuh hatimu; janganlah mengandalkan pengertianmu sendiri.",
            "Trust in the Lord with all thine heart; and lean not unto thine own understanding."))
        addAll(multiVerse(20, 3, 6, "hikmat,iman,bimbingan",
            "Akuilah Dia dalam segala lakumu, maka Ia akan meluruskan jalanmu.",
            "Dalam segala jalanmu kenalilah Dia, maka Ia juga akan meluruskan segala jalanmu.",
            "Ingatlah akan Dia dalam segala hal yang kaulakukan, maka Ia akan menunjukkan jalan yang benar kepadamu.",
            "In all thy ways acknowledge him, and he shall direct thy paths."))

        // Yesaya 40 & 41 (bookId = 23)
        addAll(multiVerse(23, 40, 29, "kekuatan,pengharapan",
            "Dia memberi kekuatan kepada yang lelah dan menambah semangat kepada yang tiada berdaya.",
            "Ialah yang memberi kuat kepada orang yang lemah, dan memperbanyakkan daya kepada orang yang tiada berkuasa.",
            "Ia menguatkan orang yang lelah dan memberi tenaga kepada orang yang lemah.",
            "He giveth power to the faint; and to them that have no might he increaseth strength."))
        addAll(multiVerse(23, 40, 31, "kekuatan,pengharapan,ketekunan",
            "tetapi orang-orang yang menanti-nantikan TUHAN mendapat kekuatan baru: mereka seumpama rajawali yang naik terbang dengan kekuatan sayapnya; mereka berlari dan tidak menjadi lesu, mereka berjalan dan tidak menjadi lelah.",
            "Tetapi segala orang yang menantikan Tuhan itu akan memperbarui kuatnya; mereka itu akan terbang naik dengan sayap seperti burung rajawali; mereka itu akan berlari-lari dan tiada akan lesu; mereka itu akan berjalan dan tiada akan penat.",
            "Tetapi orang yang berharap kepada TUHAN akan mendapat kekuatan baru; mereka terbang tinggi seperti burung rajawali. Mereka berlari tanpa menjadi lesu, berjalan tanpa menjadi lelah.",
            "But they that wait upon the Lord shall renew their strength; they shall mount up with wings as eagles; they shall run, and not be weary; and they shall walk, and not faint."))
        addAll(multiVerse(23, 41, 10, "keberanian,kekuatan,perlindungan,damai",
            "janganlah takut, sebab Aku menyertai engkau, janganlah bimbang, sebab Aku ini Allahmu; Aku akan meneguhkan, bahkan akan menolong engkau; Aku akan memegang engkau dengan tangan kanan-Ku yang membawa kemenangan.",
            "Janganlah engkau takut, karena Aku adalah sertamu; janganlah bimbang, karena Akulah Allahmu; maka Aku menguatkan dikau, bahkan, Aku menolong engkau, dan Aku menyokong engkau dengan tangan kanan kebenaran-Ku.",
            "Jangan takut, sebab Aku menyertai engkau; jangan cemas, sebab Akulah Allahmu. Aku menguatkan dan menolong engkau; tangan-Ku yang membawa kemenangan menopang engkau.",
            "Fear thou not; for I am with thee: be not dismayed; for I am thy God: I will strengthen thee; yea, I will help thee; yea, I will uphold thee with the right hand of my righteousness."))

        // Yeremia 29 (bookId = 24)
        addAll(multiVerse(24, 29, 11, "pengharapan,damai,rencana,iman",
            "Sebab Aku ini mengetahui rancangan-rancangan apa yang ada pada-Ku mengenai kamu, demikianlah firman TUHAN, yaitu rancangan damai sejahtera dan bukan rancangan kecelakaan, untuk memberikan kepadamu hari depan yang penuh harapan.",
            "Karena Aku mengetahui segala niat yang Kuniati atas kamu, demikianlah firman Tuhan, yaitu niat selamat dan bukan niat celaka, hendak mengaruniakan kepadamu kesudahan yang kamu harapkan.",
            "Sebab Aku sendirilah yang mengetahui rencana-rencana-Ku bagi kamu, demikian kata TUHAN. Itu adalah rencana untuk mendatangkan kesejahteraan dan bukan bencana, untuk memberi masa depan penuh harapan.",
            "For I know the thoughts that I think toward you, saith the Lord, thoughts of peace, and not of evil, to give you an expected end."))
        addAll(multiVerse(24, 29, 12, "doa,pengharapan",
            "Dan apabila kamu berseru dan datang untuk berdoa kepada-Ku, maka Aku akan mendengarkan kamu;",
            "Maka kamu akan berseru kepada-Ku dan pergi berdoa kepada-Ku, maka Aku akan mendengar akan kamu.",
            "Lalu kamu akan berseru dan datang berdoa kepada-Ku, dan Aku akan mendengarkan kamu.",
            "Then shall ye call upon me, and ye shall go and pray unto me, and I will hearken unto you."))
        addAll(multiVerse(24, 29, 13, "doa,iman,pengharapan",
            "apabila kamu mencari Aku, kamu akan menemukan Aku; apabila kamu menanyakan Aku dengan segenap hati,",
            "Maka kamu akan mencari Aku dan mendapat Aku, apabila kamu mencahari Aku dengan segenap hatimu.",
            "Apabila kamu mencari Aku dengan sepenuh hatimu, kamu akan menemukan Aku.",
            "And ye shall seek me, and find me, when ye shall search for me with all your heart."))

        // Ratapan 3 (bookId = 25)
        addAll(multiVerse(25, 3, 22, "kasih,syukur,pengharapan",
            "Tak berkesudahan kasih setia TUHAN, tak habis-habisnya rahmat-Nya,",
            "Bahwa oleh kemurahan Tuhan tiada kita dibinasakan, karena tiada habis segala rahmat-Nya.",
            "Kasih setia TUHAN tak pernah berkesudahan; rahmat-Nya tidak pernah habis.",
            "It is of the Lord's mercies that we are not consumed, because his compassions fail not."))
        addAll(multiVerse(25, 3, 23, "kasih,syukur,pagi,pengharapan",
            "selalu baru tiap pagi; besar kesetiaan-Mu!",
            "Maka baharu juga ia pada tiap-tiap pagi; amat besarlah setia-Mu.",
            "Rahmat-Nya selalu baru setiap pagi; sungguh besar kesetiaan-Mu!",
            "They are new every morning: great is thy faithfulness."))
        addAll(multiVerse(25, 3, 24, "pengharapan,iman",
            "\"TUHAN adalah bagianku,\" kata jiwaku, oleh sebab itu aku berharap kepada-Nya.",
            "Tuhanlah bahagianku, demikianlah kata jiwaku; sebab itu aku harap akan Dia.",
            "TUHAN adalah satu-satunya milikku; karena itu aku menaruh harapanku kepada-Nya.",
            "The Lord is my portion, saith my soul; therefore will I hope in him."))
    }
}
