package com.example.data.local.seed

import com.example.data.local.BibleVerseEntity

object NewTestamentSeed {

    fun allVerses(): List<BibleVerseEntity> = buildList {
        // Matius 5 (bookId = 40) - Ucapan Bahagia & Terang Dunia
        addAll(multiVerse(40, 5, 3, "sukacita,rendah hati,berkat",
            "\"Berbahagialah orang yang miskin di hadapan Allah, karena merekalah yang empunya Kerajaan Sorga.",
            "Berbahagialah segala orang yang miskin hatinya, karena merekalah yang empunya kerajaan surga.",
            "\"Berbahagialah orang yang merasa butuh akan Allah, karena merekalah anggota umat Allah.",
            "Blessed are the poor in spirit: for theirs is the kingdom of heaven."))
        addAll(multiVerse(40, 5, 4, "pengharapan,damai,sukacita",
            "Berbahagialah orang yang berdukacita, karena mereka akan dihibur.",
            "Berbahagialah segala orang yang berdukacita, karena mereka itu akan dihiburkan.",
            "Berbahagialah orang yang bersedih hati, karena Allah akan menghibur mereka.",
            "Blessed are they that mourn: for they shall be comforted."))
        addAll(multiVerse(40, 5, 6, "kebenaran,iman",
            "Berbahagialah orang yang lapar dan haus akan kebenaran, karena mereka akan dipuaskan.",
            "Berbahagialah segala orang yang lapar dan dahaga akan kebenaran, karena mereka itu akan dikenyangkan.",
            "Berbahagialah orang yang rindu melakukan kehendak Allah, karena Allah akan memuaskan mereka.",
            "Blessed are they which do hunger and thirst after righteousness: for they shall be filled."))
        addAll(multiVerse(40, 5, 9, "damai,kasih,keluarga",
            "Berbahagialah orang yang membawa damai, karena mereka akan disebut anak-anak Allah.",
            "Berbahagialah segala orang yang membawa damai, karena mereka itu akan disebut anak-anak Allah.",
            "Berbahagialah orang yang mengusahakan perdamaian, karena Allah akan mengakui mereka sebagai anak-anak-Nya.",
            "Blessed are the peacemakers: for they shall be called the children of God."))
        addAll(multiVerse(40, 5, 14, "terang,kasih,hikmat",
            "Kamu adalah terang dunia. Kota yang terletak di atas gunung tidak mungkin tersembunyi.",
            "Kamulah terang dunia. Tiada dapat disembunyikan sebuah negeri yang terletak di atas gunung.",
            "Kalian adalah terang bagi dunia. Kota yang dibangun di atas bukit tidak dapat disembunyikan.",
            "Ye are the light of the world. A city that is set on an hill cannot be hid."))
        addAll(multiVerse(40, 5, 16, "terang,syukur,kebenaran",
            "Demikianlah hendaknya terangmu bercahaya di depan orang, supaya mereka melihat perbuatanmu yang baik dan memuliakan Bapamu yang di sorga.\"",
            "Demikianlah hendaknya terangmu bercahaya di hadapan orang, supaya dilihatnya perbuatanmu yang baik itu, lalu memuliakan Bapamu yang di surga.",
            "Begitu juga hendaknya terangmu bersinar di hadapan orang, supaya mereka melihat perbuatanmu yang baik dan memuji Bapamu yang di surga.\"",
            "Let your light so shine before men, that they may see your good works, and glorify your Father which is in heaven."))

        // Matius 6 - Doa Bapa Kami & Ketenangan
        addAll(multiVerse(40, 6, 9, "doa,iman,syukur",
            "Karena itu berdoalah demikian: Bapa kami yang di sorga, Dikuduskanlah nama-Mu,",
            "Sebab itu hendaklah kamu berdoa demikian: Ya Bapa kami yang di surga, dipermuliakanlah kiranya nama-Mu.",
            "Sebab itu, berdoalah demikian: Bapa kami yang di surga, semoga Engkau disembah dan dihormati.",
            "After this manner therefore pray ye: Our Father which art in heaven, Hallowed be thy name."))
        addAll(multiVerse(40, 6, 10, "doa,pengharapan",
            "datanglah Kerajaan-Mu, jadilah kehendak-Mu di bumi seperti di sorga.",
            "Datanglah kerajaan-Mu; jadilah kehendak-Mu di atas bumi seperti di dalam surga.",
            "Semoga Engkau memerintah di bumi ini seperti di surga, dan kehendak-Mu ditaati.",
            "Thy kingdom come. Thy will be done in earth, as it is in heaven."))
        addAll(multiVerse(40, 6, 11, "doa,syukur,berkat",
            "Berikanlah kami pada hari ini makanan kami yang secukupnya",
            "Berilah kami pada hari ini makanan kami yang secukupnya.",
            "Berikanlah kepada kami pada hari ini makanan yang kami perlukan.",
            "Give us this day our daily bread."))
        addAll(multiVerse(40, 6, 12, "doa,pengampunan,kasih",
            "dan ampunilah kami akan kesalahan kami, seperti kami juga mengampuni orang yang bersalah kepada kami;",
            "Dan ampunilah kiranya kepada kami segala kesalahan kami, seperti kami pun mengampuni orang yang bersalah kepada kami.",
            "Ampunilah kesalahan kami seperti kami juga mengampuni orang yang bersalah kepada kami.",
            "And forgive us our debts, as we forgive our debtors."))
        addAll(multiVerse(40, 6, 13, "doa,perlindungan,syukur",
            "dan janganlah membawa kami ke dalam pencobaan, tetapi lepaskanlah kami dari pada yang jahat. Karena Engkaulah yang empunya Kerajaan dan kuasa dan kemuliaan sampai selama-lamanya. Amin.",
            "Dan janganlah membawa kami kepada pencobaan, melainkan lepaskanlah kami dari pada yang jahat; karena Engkaulah yang empunya kerajaan dan kuasa dan kemuliaan sampai selama-lamanya. Amin.",
            "Jangan biarkan kami tergoda untuk berdosa, melainkan lepaskan kami dari yang jahat. Karena Engkaulah Raja yang berkuasa dan mulia selama-lamanya. Amin.",
            "And lead us not into temptation, but deliver us from evil: For thine is the kingdom, and the power, and the glory, for ever. Amen."))
        addAll(multiVerse(40, 6, 33, "iman,kebenaran,berkat",
            "Tetapi carilah dahulu Kerajaan Allah dan kebenarannya, maka semuanya itu akan ditambahkan kepadamu.",
            "Tetapi carilah dahulu kerajaan Allah dan kebenaran-Nya, maka sekalian itu juga akan ditambahkan kepadamu.",
            "Utamakanlah supaya Allah memerintah dalam hidupmu dan taatilah kehendak-Nya, maka semua itu akan diberikan pula kepadamu.",
            "But seek ye first the kingdom of God, and his righteousness; and all these things shall be added unto you."))
        addAll(multiVerse(40, 6, 34, "damai,ketenangan,pengharapan",
            "Sebab itu janganlah kamu kuatir akan hari besok, karena hari besok mempunyai kesusahannya sendiri. Kesusahan sehari cukuplah untuk sehari.\"",
            "Sebab itu janganlah kamu kuatir akan hari esok, karena hari esok itu akan kuatir akan dirinya sendiri. Cukuplah bagi sehari kejahatannya sendiri.",
            "Jadi janganlah cemas tentang hari esok, karena hari esok mempunyai kecemasannya sendiri. Kesusahan hari ini cukuplah untuk hari ini.\"",
            "Take therefore no thought for the morrow: for the morrow shall take thought for the things of itself. Sufficient unto the day is the evil thereof."))

        // Matius 11
        addAll(multiVerse(40, 11, 28, "damai,ketenangan,kekuatan,pengharapan",
            "Marilah kepada-Ku, semua yang letih lesu dan berbeban berat, Aku akan memberi kelegaan kepadamu.",
            "Marilah kepada-Ku, hai kamu sekalian yang lelah dan yang menanggung berat, maka Aku akan memberi sentosa kepadamu.",
            "Marilah kepada-Ku, hai kalian semua yang lelah dan berbeban berat; Aku akan memberi kelegaan kepadamu.",
            "Come unto me, all ye that labour and are heavy laden, and I will give you rest."))

        // Yohanes 1 (bookId = 43)
        addAll(multiVerse(43, 1, 1, "firman,kebenaran,awal",
            "Pada mulanya adalah Firman; Firman itu bersama-sama dengan Allah dan Firman itu adalah Allah.",
            "Pada mulanya adalah Firman, dan Firman itu bersama-sama dengan Allah, dan Firman itu ialah Allah.",
            "Pada mulanya sudah ada Firman. Firman itu bersama-sama dengan Allah, dan Firman itu adalah Allah.",
            "In the beginning was the Word, and the Word was with God, and the Word was God."))
        addAll(multiVerse(43, 1, 4, "terang,kehidupan",
            "Dalam Dia ada hidup dan hidup itu adalah terang manusia.",
            "Di dalam Dia adalah hidup, dan hidup itu menjadi terang segala manusia.",
            "Firman itu adalah sumber hidup, dan hidup itu menjadi terang bagi manusia.",
            "In him was life; and the life was the light of men."))
        addAll(multiVerse(43, 1, 5, "terang,pengharapan,kekuatan",
            "Terang itu bercahaya di dalam kegelapan dan kegelapan itu tidak menguasainya.",
            "Maka terang itu bercahaya di dalam gelap, dan gelap itu tiada menerimanya.",
            "Terang itu bersinar di dalam kegelapan, dan kegelapan tidak dapat memadamkannya.",
            "And the light shineth in darkness; and the darkness comprehended it not."))
        addAll(multiVerse(43, 1, 12, "iman,keluarga,kasih",
            "Tetapi semua orang yang menerima-Nya diberi-Nya kuasa supaya menjadi anak-anak Allah, yaitu mereka yang percaya dalam nama-Nya;",
            "Tetapi seberapa banyak orang yang menerima Dia, kepada mereka itu diberi-Nya hak menjadi anak-anak Allah, yaitu segala orang yang percaya akan nama-Nya;",
            "Tetapi kepada semua orang yang menerima-Nya dan percaya kepada-Nya, Ia memberi hak menjadi anak-anak Allah.",
            "But as many as received him, to them gave he power to become the sons of God, even to them that believe on his name:"))
        addAll(multiVerse(43, 1, 14, "firman,kasih,kebenaran",
            "Firman itu telah menjadi manusia, dan diam di antara kita, dan kita telah melihat kemuliaan-Nya, yaitu kemuliaan yang diberikan kepada-Nya sebagai Anak Tunggal Bapa, penuh kasih karunia dan kebenaran.",
            "Maka Firman itu pun menjadi daging, lalu diam di antara kita (dan kita sudah memandang kemuliaan-Nya, yaitu kemuliaan seperti Anak tunggal yang dari pada Bapa), penuh dengan anugerah dan kebenaran.",
            "Firman itu menjadi manusia dan tinggal di antara kita. Kami melihat kemuliaan-Nya sebagai Anak tunggal Bapa, penuh kasih karunia dan kebenaran.",
            "And the Word was made flesh, and dwelt among us, (and we beheld his glory, the glory as of the only begotten of the Father,) full of grace and truth."))

        // Yohanes 3
        addAll(multiVerse(43, 3, 16, "kasih,iman,pengharapan,keselamatan",
            "Karena begitu besar kasih Allah akan dunia ini, sehingga Ia telah mengaruniakan Anak-Nya yang tunggal, supaya setiap orang yang percaya kepada-Nya tidak binasa, melainkan beroleh hidup yang kekal.",
            "Karena demikianlah Allah mengasihi isi dunia ini, sehingga dikaruniakan-Nya Anak-Nya yang tunggal itu, supaya barangsiapa yang percaya akan Dia jangan binasa, melainkan beroleh hidup yang kekal.",
            "Begitu besar kasih Allah akan manusia di dunia ini, sehingga Ia memberikan Anak-Nya yang tunggal, supaya setiap orang yang percaya kepada-Nya tidak binasa, melainkan mendapat hidup sejati dan kekal.",
            "For God so loved the world, that he gave his only begotten Son, that whosoever believeth in him should not perish, but have everlasting life."))
        addAll(multiVerse(43, 3, 17, "kasih,keselamatan,pengampunan",
            "Sebab Allah mengutus Anak-Nya ke dalam dunia bukan untuk menghakimi dunia, melainkan untuk menyelamatkannya oleh Dia.",
            "Karena bukannya Allah menyuruhkan Anak-Nya ke dalam dunia ini akan menghukumkan isi dunia, melainkan supaya isi dunia ini diselamatkan oleh Dia.",
            "Allah mengutus Anak-Nya ke dunia bukan untuk menghukum dunia, melainkan untuk menyelamatkan dunia melalui Dia.",
            "For God sent not his Son into the world to condemn the world; but that the world through him might be saved."))

        // Yohanes 14
        addAll(multiVerse(43, 14, 1, "damai,iman,pengharapan",
            "\"Janganlah gelisah hatimu; percayalah kepada Allah, percayalah juga kepada-Ku.",
            "Janganlah hatimu terkejut; percayalah kepada Allah, dan percayalah juga kepada-Ku.",
            "\"Janganlah gelisah! Percayalah kepada Allah dan percayalah juga kepada-Ku.",
            "Let not your heart be troubled: ye believe in God, believe also in me."))
        addAll(multiVerse(43, 14, 6, "kebenaran,iman,kehidupan",
            "Kata Yesus kepadanya: \"Akulah jalan dan kebenaran dan hidup. Tidak ada seorangpun yang datang kepada Bapa, kalau tidak melalui Aku.",
            "Maka kata Yesus kepadanya: Akulah jalan, dan kebenaran, dan hidup; seorang pun tiada datang kepada Bapa, melainkan dengan Aku.",
            "Yesus menjawab, \"Akulah jalan, kebenaran, dan hidup. Tidak seorang pun dapat datang kepada Bapa tanpa melalui Aku.",
            "Jesus saith unto him, I am the way, the truth, and the life: no man cometh unto the Father, but by me."))
        addAll(multiVerse(43, 14, 27, "damai,ketenangan,keberanian",
            "Damai sejahtera Kutinggalkan bagimu. Damai sejahtera-Ku Kuberikan kepadamu, dan apa yang Kuberikan tidak seperti yang diberikan oleh dunia kepadamu. Janganlah gelisah dan gentar hatimu.",
            "Sejahtera Kutinggalkan kepadamu, sejahtera-Ku sendiri Kuberikan kepadamu; bukan seperti dunia memberi, Aku memberi kepadamu. Janganlah hatimu terkejut dan jangan takut.",
            "Aku meninggalkan damai sejahtera bagi kamu; damai-Ku sendiri Kuberikan kepadamu. Apa yang Kuberikan berbeda dari pemberian dunia. Janganlah gelisah dan takut.",
            "Peace I leave with you, my peace I give unto you: not as the world giveth, give I unto you. Let not your heart be troubled, neither let it be afraid."))

        // Roma 8 (bookId = 45)
        addAll(multiVerse(45, 8, 28, "pengharapan,iman,kasih",
            "Kita tahu sekarang, bahwa Allah turut bekerja dalam segala sesuatu untuk mendatangkan kebaikan bagi mereka yang mengasihi Dia, yaitu bagi mereka yang terpanggil sesuai dengan rencana Allah.",
            "Maka kita ketahui bahwa segala sesuatu turut bekerja bagi kebaikan segala orang yang mengasihi Allah, yaitu mereka yang terpanggil menurut maksud-Nya.",
            "Kita tahu bahwa dalam segala sesuatu Allah bekerja untuk kebaikan orang-orang yang mengasihi-Nya, yang telah dipanggil sesuai rencana-Nya.",
            "And we know that all things work together for good to them that love God, to them who are the called according to his purpose."))
        addAll(multiVerse(45, 8, 31, "keberanian,kekuatan,perlindungan",
            "Sebab itu apakah yang akan kita katakan tentang semuanya itu? Jika Allah di pihak kita, siapakah yang akan melawan kita?",
            "Apakah lagi hendak kita katakan tentang perkara itu? Jikalau Allah di pihak kita, siapakah lawan kita?",
            "Jadi apa yang harus kita katakan mengenai semuanya itu? Jika Allah berada di pihak kita, siapakah yang dapat melawan kita?",
            "What shall we then say to these things? If God be for us, who can be against us?"))
        addAll(multiVerse(45, 8, 37, "kekuatan,kasih,pengharapan",
            "Tetapi dalam semuanya itu kita lebih dari pada orang-orang yang menang, oleh Dia yang telah mengasihi kita.",
            "Tetapi dalam segala perkara ini kita terlebih dari pada orang yang menang, oleh sebab Dia yang mengasihi kita.",
            "Dalam semuanya itu kita memperoleh kemenangan yang sempurna melalui Dia yang mengasihi kita.",
            "Nay, in all these things we are more than conquerors through him that loved us."))
        addAll(multiVerse(45, 8, 38, "kasih,iman,pengharapan",
            "Sebab aku yakin, bahwa baik maut, maupun hidup, baik malaikat-malaikat, maupun pemerintah-pemerintah, baik yang ada sekarang, maupun yang akan datang, atau kuasa-kuasa,",
            "Karena yakinlah aku bahwa baik maut, atau hidup, atau malaikat, atau segala kuasa, atau perkara yang ada sekarang, atau yang akan datang,",
            "Sebab aku yakin bahwa tidak ada apa pun yang dapat memisahkan kita dari kasih Allah: baik kematian maupun kehidupan, baik masa kini maupun masa depan,",
            "For I am persuaded, that neither death, nor life, nor angels, nor principalities, nor powers, nor things present, nor things to come,"))
        addAll(multiVerse(45, 8, 39, "kasih,pengharapan,keselamatan",
            "baik yang di atas, maupun yang di bawah, ataupun sesuatu makhluk lain, tidak akan dapat memisahkan kita dari kasih Allah, yang ada dalam Kristus Yesus, Tuhan kita.",
            "atau tinggi, atau rendah, atau barang sesuatu makhluk lain pun, tiada dapat menceraikan kita dari pada kasih Allah yang di dalam Kristus Yesus, Tuhan kita.",
            "tidak ada kuasa di atas langit atau di bawah bumi, tidak ada makhluk lain mana pun yang sanggup memisahkan kita dari kasih Allah di dalam Kristus Yesus, Tuhan kita.",
            "Nor height, nor depth, nor any other creature, shall be able to separate us from the love of God, which is in Christ Jesus our Lord."))

        // 1 Korintus 13 (bookId = 46) - Lengkap tentang Kasih
        addAll(multiVerse(46, 13, 1, "kasih",
            "Sekalipun aku dapat berkata-kata dengan semua bahasa manusia dan bahasa malaikat, tetapi jika aku tidak mempunyai kasih, aku sama dengan gong yang berkumandang dan canang yang gemerincing.",
            "Jikalau aku berkata-kata dengan bahasa segala manusia dan malaikat sekalipun, tetapi tiada aku menaruh kasih, maka jadilah aku seperti tembaga yang berbunyi dan canang yang gemerincing.",
            "Biarpun aku pandai berbicara dalam segala bahasa manusia dan malaikat, tetapi tidak mempunyai kasih, aku hanyalah seperti gong yang berdentang atau lonceng yang berbunyi nyaring.",
            "Though I speak with the tongues of men and of angels, and have not charity, I am become as sounding brass, or a tinkling cymbal."))
        addAll(multiVerse(46, 13, 4, "kasih,kesabaran,rendah hati",
            "Kasih itu sabar; kasih itu murah hati; ia tidak cemburu. Ia tidak memegahkan diri dan tidak sombong.",
            "Kasih itu sabar adanya dan murah hati; kasih itu tiada berdengki; kasih itu tiada memegahkan dirinya, dan tiada sombong;",
            "Orang yang mengasihi itu sabar dan baik hati. Ia tidak iri hati, tidak sombong, dan tidak membanggakan diri.",
            "Charity suffereth long, and is kind; charity envieth not; charity vaunteth not itself, is not puffed up,"))
        addAll(multiVerse(46, 13, 5, "kasih,pengampunan,ketenangan",
            "Ia tidak melakukan yang tidak sopan dan tidak mencari keuntungan diri sendiri. Ia tidak pemarah dan tidak menyimpan kesalahan orang lain.",
            "tiada berbuat barang yang tiada senonoh, dan tiada mencari faedah dirinya sendiri; tiada ia lekas marah, dan tiada ia menaruh dendam;",
            "Ia tidak kasar, tidak mementingkan diri sendiri, tidak cepat marah, dan tidak menyimpan dendam.",
            "Doth not behave itself unseemly, seeketh not her own, is not easily provoked, thinketh no evil;"))
        addAll(multiVerse(46, 13, 6, "kasih,kebenaran",
            "Ia tidak bersukacita karena ketidakadilan, tetapi karena kebenaran.",
            "tiada ia bersukacita karena sebab kejahatan, melainkan bersukacita karena kebenaran;",
            "Ia tidak senang akan perbuatan jahat, melainkan bergembira karena kebenaran.",
            "Rejoiceth not in iniquity, but rejoiceth in the truth;"))
        addAll(multiVerse(46, 13, 7, "kasih,ketekunan,pengharapan,iman",
            "Ia menutupi segala sesuatu, percaya segala sesuatu, mengharapkan segala sesuatu, sabar menanggung segala sesuatu.",
            "segala perkara ditanggungnya, segala perkara dipercayanya, segala perkara diharapnya, segala perkara dideritanya.",
            "Ia rela menanggung segala sesuatu, percaya dalam segala hal, selalu berharap, dan sabar menghadapi apa pun.",
            "Beareth all things, believeth all things, hopeth all things, endureth all things."))
        addAll(multiVerse(46, 13, 8, "kasih,kekal",
            "Kasih tidak berkesudahan; nubuat akan berakhir; bahasa roh akan berhenti; pengetahuan akan lenyap.",
            "Kasih itu tiada pernah binasa; tetapi segala nubuat itu akan lenyap, segala bahasa pun akan berhenti, dan segala pengetahuan pun akan hapus.",
            "Kasih itu abadi. Karunia bernubuat, berbahasa roh, dan pengetahuan akan berlalu.",
            "Charity never faileth: but whether there be prophecies, they shall fail; whether there be tongues, they shall cease; whether there be knowledge, it shall vanish away."))
        addAll(multiVerse(46, 13, 13, "kasih,iman,pengharapan",
            "Demikianlah tinggal ketiga hal ini, yaitu iman, pengharapan dan kasih, dan yang paling besar di antaranya ialah kasih.",
            "Maka sekarang tinggallah iman, dan pengharapan, dan kasih, ketiga perkara itu; tetapi yang terlebih besar di antaranya itulah kasih.",
            "Demikianlah tiga hal yang tetap ada: iman, pengharapan, dan kasih. Dan yang paling besar di antara ketiganya ialah kasih.",
            "And now abideth faith, hope, charity, these three; but the greatest of these is charity."))

        // Galatia 5 (bookId = 48)
        addAll(multiVerse(48, 5, 22, "kasih,sukacita,damai,kesabaran",
            "Tetapi buah Roh ialah: kasih, sukacita, damai sejahtera, kesabaran, kemurahan, kebaikan, kesetiaan,",
            "Tetapi buah Roh itu ialah kasih, sukacita, sejahtera, panjang hati, kemurahan, kebajikan, iman,",
            "Sebaliknya, Roh Allah menghasilkan: kasih, kegembiraan, kedamaian, kesabaran, kemurahan hati, kebaikan, kesetiaan,",
            "But the fruit of the Spirit is love, joy, peace, longsuffering, gentleness, goodness, faith,"))
        addAll(multiVerse(48, 5, 23, "rendah hati,penguasaan diri",
            "kelemahlembutan, penguasaan diri. Tidak ada hukum yang menentang hal-hal itu.",
            "lemah lembut, dan tahan nafsu; tiadalah hukum yang melawan perkara yang demikian itu.",
            "kelemahlembutan, dan pengendalian diri. Tidak ada hukum yang melarang hal-hal seperti itu.",
            "Meekness, temperance: against such there is no law."))

        // Efesus 6 (bookId = 49)
        addAll(multiVerse(49, 6, 10, "kekuatan,iman,keberanian",
            "Akhirnya, hendaklah kamu kuat di dalam Tuhan, di dalam kekuatan kuasa-Nya.",
            "Akhirnya hendaklah kamu menjadi kuat di dalam Tuhan dan di dalam kuasa gagah-Nya.",
            "Akhir kata, hendaklah kamu menjadi kuat dalam persatuan dengan Tuhan melalui kuasa-Nya yang besar.",
            "Finally, my brethren, be strong in the Lord, and in the power of his might."))

        // Filipi 4 (bookId = 50)
        addAll(multiVerse(50, 4, 4, "sukacita,syukur",
            "Bersukacitalah senantiasa dalam Tuhan! Sekali lagi kukatakan: Bersukacitalah!",
            "Bersukacitalah kamu senantiasa di dalam Tuhan; aku berkata pula: Bersukacitalah kamu!",
            "Bersukacitalah selalu karena bersatu dengan Tuhan! Sekali lagi kukatakan: Bersukacitalah!",
            "Rejoice in the Lord alway: and again I say, Rejoice."))
        addAll(multiVerse(50, 4, 6, "doa,syukur,damai,ketenangan",
            "Janganlah hendaknya kamu kuatir tentang apapun juga, tetapi nyatakanlah dalam segala hal keinginanmu kepada Allah dalam doa dan permohonan dengan ucapan syukur.",
            "Janganlah kamu kuatir barang sesuatu pun, melainkan dalam segala perkara biarlah segala permintaanmu itu dinyatakan kepada Allah oleh doa dan permintaan dengan ucapan syukur.",
            "Janganlah cemas tentang apa pun. Dalam segala hal, berdoalah dan sampaikanlah permohonanmu kepada Allah dengan hati yang bersyukur.",
            "Be careful for nothing; but in every thing by prayer and supplication with thanksgiving let your requests be made known unto God."))
        addAll(multiVerse(50, 4, 7, "damai,ketenangan,perlindungan",
            "Damai sejahtera Allah, yang melampaui segala akal, akan memelihara hati dan pikiranmu dalam Kristus Yesus.",
            "Maka sejahtera Allah yang mengatasi segala akal itu akan memeliharakan hatimu dan pikiranmu di dalam Kristus Yesus.",
            "Maka damai sejahtera Allah, yang melampaui segala akal manusia, akan menjaga hati dan pikiranmu dalam persatuan dengan Kristus Yesus.",
            "And the peace of God, which passeth all understanding, shall keep your hearts and minds through Christ Jesus."))
        addAll(multiVerse(50, 4, 8, "hikmat,kebenaran,ketenangan",
            "Jadi akhirnya, saudara-saudara, semua yang benar, semua yang mulia, semua yang adil, semua yang suci, semua yang manis, semua yang sedap didengar, semua yang disebut kebajikan dan patut dipuji, pikirkanlah semuanya itu.",
            "Akhirnya, hai saudara-saudaraku, barang apa yang benar, barang apa yang hormat, barang apa yang adil, barang apa yang suci, barang apa yang manis, barang apa yang baik disebut orang, jikalau ada sesuatu kebajikan dan jikalau ada sesuatu pujian, pikirkanlah perkara-perkara itu.",
            "Akhirnya saudara-saudara, isilah pikiranmu dengan hal-hal yang baik dan patut dipuji: yang benar, mulia, adil, murni, manis, dan terhormat.",
            "Finally, brethren, whatsoever things are true, whatsoever things are honest, whatsoever things are just, whatsoever things are pure, whatsoever things are lovely, whatsoever things are of good report; if there be any virtue, and if there be any praise, think on these things."))
        addAll(multiVerse(50, 4, 13, "kekuatan,iman,keberanian",
            "Segala perkara dapat kutanggung di dalam Dia yang memberi kekuatan kepadaku.",
            "Segala perkara dapat kutanggung di dalam Dia yang memberi kuat kepadaku.",
            "Aku dapat menghadapi segala keadaan berkat kuasa yang diberikan Kristus kepadaku.",
            "I can do all things through Christ which strengtheneth me."))

        // Ibrani 11 (bookId = 58)
        addAll(multiVerse(58, 11, 1, "iman,pengharapan",
            "Iman adalah dasar dari segala sesuatu yang kita harapkan dan bukti dari segala sesuatu yang tidak kita lihat.",
            "Adapun iman itu ialah keyakinan akan segala perkara yang diharapkan, dan bukti dari pada segala perkara yang tiada kelihatan.",
            "Beriman berarti merasa yakin bahwa apa yang kita harapkan akan terjadi, meskipun sekarang belum kita lihat.",
            "Now faith is the substance of things hoped for, the evidence of things not seen."))
        addAll(multiVerse(58, 11, 6, "iman,doa,pengharapan",
            "Tetapi tanpa iman tidak mungkin orang berkenan kepada Allah. Sebab barangsiapa berpaling kepada Allah, ia harus percaya bahwa Allah ada, dan bahwa Allah memberi upah kepada orang yang sungguh-sungguh mencari Dia.",
            "Tetapi tanpa iman tiadalah mungkin orang berkenan kepada Allah; karena barangsiapa yang menghampiri Allah, wajiblah ia percaya bahwa Allah ada, dan Ialah yang membalas segala orang yang mencari Dia.",
            "Tanpa iman, tak seorang pun dapat menyenangkan hati Allah. Siapa yang datang kepada Allah harus percaya bahwa Allah ada dan bahwa Ia memberi balasan kepada mereka yang mencari-Nya.",
            "But without faith it is impossible to please him: for he that cometh to God must believe that he is, and that he is a rewarder of them that diligently seek him."))

        // Yakobus 1 (bookId = 59)
        addAll(multiVerse(59, 1, 2, "sukacita,ketekunan,iman",
            "Saudara-saudaraku, anggaplah sebagai suatu kebahagiaan, apabila kamu jatuh ke dalam berbagai-bagai pencobaan,",
            "Hai saudara-saudaraku, hendaklah kamu bilang itu suatu kesukaan besar, apabila kamu kena berbagai-bagai pencobaan,",
            "Saudara-saudaraku, bergembiralah apabila kalian mengalami berbagai macam pencobaan.",
            "My brethren, count it all joy when ye fall into divers temptations;"))
        addAll(multiVerse(59, 1, 5, "hikmat,doa,iman",
            "Tetapi apabila di antara kamu ada yang kekurangan hikmat, hendaklah ia memintakannya kepada Allah, — yang memberikan kepada semua orang dengan murah hati dan dengan tidak membangkit-bangkit —, maka hal itu akan diberikan kepadanya.",
            "Tetapi jikalau di antara kamu ada orang yang kurang hikmat, hendaklah ia memintanya kepada Allah, yang mengaruniakan kepada segala orang dengan limpahnya dan tiada dengan mengungkit-ungkit, maka akan dikaruniakan kepadanya.",
            "Jika ada di antaramu yang kurang bijaksana, mintalah kebijaksanaan kepada Allah, karena Ia memberi dengan murah hati tanpa mencela siapa pun.",
            "If any of you lack wisdom, let him ask of God, that giveth to all men liberally, and upbraideth not; and it shall be given him."))
        addAll(multiVerse(59, 1, 12, "ketekunan,kasih,pengharapan",
            "Berbahagialah orang yang bertahan dalam pencobaan, sebab apabila ia sudah tahan uji, ia akan menerima mahkota kehidupan yang dijanjikan Allah kepada barangsiapa yang mengasihi Dia.",
            "Berbahagialah orang yang menderita pencobaan; karena setelah ia tahan uji, ia akan menerima makota kehidupan, yang dijanjikan Allah kepada segala orang yang mengasihi Dia.",
            "Berbahagialah orang yang tetap tabah menghadapi pencobaan; setelah lulus ujian itu, ia akan menerima hadiah berupa hidup yang dijanjikan Allah kepada orang yang mengasihi-Nya.",
            "Blessed is the man that endureth temptation: for when he is tried, he shall receive the crown of life, which the Lord hath promised to them that love him."))

        // Wahyu 21 (bookId = 66)
        addAll(multiVerse(66, 21, 3, "pengharapan,damai,kasih",
            "Lalu aku mendengar suara yang nyaring dari takhta itu berkata: \"Lihatlah, kemah Allah ada di tengah-tengah manusia dan Ia akan diam bersama-sama dengan mereka. Mereka akan menjadi umat-Nya dan Ia akan menjadi Allah mereka.",
            "Lalu aku mendengar suatu suara yang nyaring dari takhta itu berkata: Tengoklah, kemah Allah ada di antara manusia, dan Ia pun akan diam bersama-sama dengan mereka itu; maka mereka itu akan menjadi kaum-Nya, dan Allah sendiri akan menyertai mereka itu dan menjadi Allah mereka itu.",
            "Lalu aku mendengar suara lantang dari takhta itu berkata, \"Lihat, sekarang Allah tinggal bersama manusia! Ia akan hidup bersama mereka, dan mereka menjadi umat-Nya.",
            "And I heard a great voice out of heaven saying, Behold, the tabernacle of God is with men, and he will dwell with them, and they shall be his people, and God himself shall be with them, and be their God."))
        addAll(multiVerse(66, 21, 4, "pengharapan,damai,sukacita,keselamatan",
            "Dan Ia akan menghapus segala air mata dari mata mereka, dan maut tidak akan ada lagi; tidak akan ada lagi perkabungan, atau ratap tangis, atau dukacita, sebab segala sesuatu yang lama itu telah berlalu.\"",
            "Maka Ia akan menyapu segala air mata dari pada matanya; dan maut pun tiada akan ada lagi, dan lagi tiada akan ada dukacita atau tangis atau kesakitan pun, karena segala perkara yang dahulu itu sudah lalu.",
            "Ia akan menghapus segala air mata dari mata mereka. Kematian tidak ada lagi; takkan ada lagi kesedihan, tangisan, atau kesakitan. Segala sesuatu yang lama sudah berlalu.\"",
            "And God shall wipe away all tears from their eyes; and there shall be no more death, neither sorrow, nor crying, neither shall there be any more pain: for the former things are passed away."))
        addAll(multiVerse(66, 21, 5, "pengharapan,penciptaan,kebenaran",
            "Ia yang duduk di atas takhta itu berkata: \"Lihatlah, Aku menjadikan segala sesuatu baru!\" Dan firman-Nya: \"Tuliskanlah, karena segala perkataan ini adalah tepat dan benar.\"",
            "Maka kata Dia yang duduk di atas takhta itu: Tengoklah, Aku menjadikan segala sesuatu baharu. Dan firman-Nya: Suratkanlah, karena segala perkataan ini benar dan tentu.",
            "Lalu Ia yang duduk di atas takhta itu berkata, \"Lihat, Aku membuat segala sesuatu menjadi baru!\" Kemudian Ia berfirman kepadaku, \"Tuliskanlah ini, sebab kata-kata ini benar dan dapat dipercaya.\"",
            "And he that sat upon the throne said, Behold, I make all things new. And he said unto me, Write: for these words are true and faithful."))
    }
}
