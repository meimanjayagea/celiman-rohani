package com.example.data.local.seed

import com.example.data.local.BibleVerseEntity

private fun regionalVerse(
    bookId: Int,
    chapter: Int,
    verse: Int,
    tags: String,
    nias: String,
    jawa: String,
    sunda: String,
    batak: String
): List<BibleVerseEntity> = listOf(
    BibleVerseEntity(versionCode = "NIAS", bookId = bookId, chapter = chapter, verse = verse, text = nias, topicTags = "$tags,nias,li niha"),
    BibleVerseEntity(versionCode = "JAWA", bookId = bookId, chapter = chapter, verse = verse, text = jawa, topicTags = "$tags,jawa,jawi"),
    BibleVerseEntity(versionCode = "SUNDA", bookId = bookId, chapter = chapter, verse = verse, text = sunda, topicTags = "$tags,sunda"),
    BibleVerseEntity(versionCode = "BATAK", bookId = bookId, chapter = chapter, verse = verse, text = batak, topicTags = "$tags,batak,toba")
)

/**
 * Multi-language Indonesian regional (Bahasa Daerah Nusantara) scripture seed:
 * - NIAS: Li Niha (Suku Nias / Soera Ni'amoni'ö)
 * - JAWA: Basa Jawa
 * - SUNDA: Basa Sunda
 * - BATAK: Hata Batak Toba
 */
object RegionalLanguagesSeed {

    fun allVerses(): List<BibleVerseEntity> = buildList {
        // Kejadian 1
        addAll(regionalVerse(1, 1, 1, "penciptaan,iman,awal",
            "Ba mböröta, i'owölö'ö Lowalangi mbanua si yaw̃a ba ulidanö.",
            "Ing wiwitan Gusti Allah nitahake langit lan bumi.",
            "Dina mimitina Allah nyiptakeun langit jeung bumi.",
            "Di mulana i ditompa Debata langit dohot tano on."))
        addAll(regionalVerse(1, 1, 3, "penciptaan,terang,harapan",
            "Ba imane Lowalangi: Ya'ira haga! Ba so haga.",
            "Gusti Allah banjur ngandika: \"Anaa padhang!\" Tumuli ana padhang.",
            "Allah ngadawuh: \"Kudu aya caang!\" Breng bae aya caang.",
            "Dung i mangkuling ma Debata: Jadi ma na tiur! Jadi tutu ma na tiur."))

        // Yosua 1:9
        addAll(regionalVerse(6, 1, 9, "kekuatan,keberanian,perlindungan,iman",
            "Hadia lö ufaehagö khöu: Oya'ö dödöu ba abölö-bölö! Böi ata'u ba böi aila dödöu, me So'aya Lowalangiu fao khöu gofu heza möi'ö.",
            "Apa ora wus Dhawuhku marang sira: Sing tatag lan kendel atimu! Aja wedi lan aja semplah, amarga Pangeran Yehuwah, Gusti Allahmu, nunggil karo kowe menyang ngendi wae paranmu.",
            "Pan Kami geus parentah ka hidep: sing kuat jeung sing gede hate! Ulah sieun jeung ulah leutik hate, sabab PANGERAN Allah hidep nyarengan ka mana bae hidep indit.",
            "Nda nunga hudok tu ho: Pir ma tondim jala marsihohot! Unang ho mabiar, jala unang tahuton, ai donganan ni Jahowa Debatam do ho manang tu dia ho laho."))

        // Mazmur 1:1-3
        addAll(regionalVerse(19, 1, 1, "hikmat,berkat,sukacita",
            "Ya'ahowu niha si lö mofanö ba wangalui lala niha si lö sökhi, ba si lö musösö ba lala niha si fasala.",
            "Rahayu wong kang ora lumaku manut rancangane wong duraka, lan ora ngadeg ana ing dalane wong dosa.",
            "Bagja pisan jalma anu henteu nurut kana nasehat jalma jahat, henteu nangtung di jalan jalma dosa.",
            "Martua ma halak na so olo mangihuthon tahi ni angka parjahat, jala na so olo jongjong tu dalan ni angka pardosa."))
        addAll(regionalVerse(19, 1, 2, "firman,doa,sukacita",
            "Hiza, omasi ia ba goroisa So'aya, ba i'angeraigö da'ö ma'ö-ma'ökhö ba bongi.",
            "Nanging kang dadi kasenengane iku angger-anggering Pangeran Yehuwah, lan tansah ginagas rina lan wengi.",
            "Sabalikna, karesepna kana ajaran PANGERAN, sarta diulik siang jeung peuting.",
            "Alai patik ni Jahowa do lomo ni rohana, jala i do dipingkiri rohana arian dohot borngin."))
        addAll(regionalVerse(19, 1, 3, "berkat,ketekunan,pengharapan",
            "Hulö eu nifaza ba zinga nungo nidanö ia, samua bua ba ginötönia, ba lö mate mbulunia.",
            "Dheweke bakal kaya wit kang ditandur ana ing pinggire kali, kang metokake wohe ing mangsane, lan godhonge ora tau alum.",
            "Manehna lir tangkal kai anu dipelak di sisi walungan, buahna leubeut dina usumna, daunna henteu layu.",
            "Tudos ma ibana tu hau, na sinuan di topi ni batang aek, na marparbuehon parbuena di tingkina, jala na so olo malos bulungna."))

        // Mazmur 23 (lengkap 1-6)
        addAll(regionalVerse(19, 23, 1, "damai,perlindungan,iman,syukur",
            "Sinunö Dawido. So'aya no kubalogu, lö ambö-ambö khögu.",
            "Jabure Dawud. Pangeran Yehuwah iku pangonku, aku ora bakal kekurangan.",
            "Jabur Daud. PANGERAN teh pangangon kaula, kaula moal kakurangan.",
            "Ende sian si Daud. Jahowa do Siparmahan ahu, ndang tagamon hurangan ahu."))
        addAll(regionalVerse(19, 23, 2, "damai,ketenangan,perlindungan",
            "Iföröndu'ö ndra'o ba mba'a du'u si owuge'e; ifasao ndra'o ba zinga nidanö si lö mangokö.",
            "Aku diengon ana ing ara-ara suket ijo; aku dituntun menyang ing banyu kang anteng.",
            "Anjeunna ngagolerkeun kaula di sampalan jukut hejo; kaula diaping ka cai anu tenang.",
            "Dipatongon do ahu tu jampalan angka na lomak, ditogihon do ahu tu lambung aek na tio."))
        addAll(regionalVerse(19, 23, 3, "damai,kekuatan,kebenaran",
            "Ifa'abölö dödögu. Ifatudu khögu lala si sökhi börö döinia.",
            "Nyawaku dipulihake. Aku dituntun ana ing dalaning kabeneran marga saka asmane.",
            "Anjeunna mulihkeun kakuatan jiwa kaula. Kaula ditungtun dina jalan anu bener ku karana jenengan-Na.",
            "Dipasabam do tondingku, ditogu do ahu di dalan hatigoran ala ni goarna."))
        addAll(regionalVerse(19, 23, 4, "perlindungan,keberanian,damai,kekuatan",
            "He na mofanö ndra'o ba ndraso si ogömi-gömi fa'amate, lö ata'u ndra'o, me fao Ndra'ugö khögu; si'o-Mu ba toka-Mu zamatua dödögu.",
            "Sanadyan aku lumaku ing jurang kang peteng dedet, aku ora wedi bilai, awit Paduka nganthi kawula; teken saha gada Paduka punika ingkang nglipur kawula.",
            "Sanajan kaula leumpang dina lebak anu poek mongkleng, kaula moal sieun ku bahaya, sabab Anjeun nyarengan; iteuk jeung gada Anjeun ngalilipur kaula.",
            "Ai nang pe mardalan ahu di rura linggoman ni hamatean, ndang huhabiari parmaraan, ai ho do mandongani ahu, tungkotmu dohot batahim mangapuli ahu."))
        addAll(regionalVerse(19, 23, 5, "berkat,syukur,perlindungan",
            "Ö'asogö khögu naha wemanga ba zanehe udúgu; Öbayoini högögu fanikha; afönu mako-gu irugi moluaha.",
            "Paduka nyawisake meja dhahar wonten ing ngajeng kawula, ing sangajenging mengsah kawula; sirah kawula Paduka jebadi lisah, tuwung kawula luber.",
            "Anjeun nyayagikeun jamuan pikeun kaula di hareupeun musuh; sirah kaula diolesan minyak, cangkir kaula pinuh luber.",
            "Ho do mangarade meja di jolo ni angka alongku; dimiahi Ho do ulungku, suksuk do panginumanhu."))
        addAll(regionalVerse(19, 23, 6, "kasih,pengharapan,damai,syukur",
            "Ha fa'asökhi ba fa'ahakhö dödö zolo'ö ya'o sagötö fa'aurigu, ba toröi ndra'o ba nomo So'aya irugi zlö aetu.",
            "Saestu kabecikan lan sih-kadarman badhe ngampingi kawula salaminipun gesang, sarta kawula badhe manggen wonten ing dalemipun Pangeran Yehuwah ing salaminipun.",
            "Sae sareng kanyaah Anjeun pasti marengan kaula saumur hirup; kaula bakal matuh di bumina PANGERAN salilana.",
            "Tongon do denggan basa dohot asi ni roha mangihuthon ahu saleleng ahu mangolu, jala mulak do ahu sogot tu bagas ni Jahowa salelenglelengna."))

        // Mazmur 46:1,10
        addAll(regionalVerse(19, 46, 1, "perlindungan,kekuatan,iman",
            "Lowalangi no naha wolauni ba fa'abölö khöda, sanolo si lö faröi ba ginötö wamakao.",
            "Gusti Allah iku dadi pangungsen lan kekuwatan kita, kang tansah paring pitulungan ing sajroning karubedan.",
            "Allah teh tempat panyalindungan jeung kakuatan urang; Anjeunna salawasna sayagi nulungan dina waktu kasusahan.",
            "Debata do haporusanta dohot hagogoonta, pangurupi situtu di angka hagogotan."))
        addAll(regionalVerse(19, 46, 10, "damai,ketenangan,iman",
            "\"Högö-högö ba aboto ba dödömi, wa Ya'o Lowalangi!\"",
            "\"Padha menenga lan sumurupa, yen Ingsun iki Gusti Allah!\"",
            "\"Reureuh jeung kanyahokeun, yen Kami teh Allah!\"",
            "\"Pasohot hamu jala tanda hamu, Ahu do Debata!\""))

        // Mazmur 91:1-2, 4
        addAll(regionalVerse(19, 91, 1, "perlindungan,damai,iman",
            "Niha si toröi ba lömö Lowalangi si Yaŵa sibai, lö mamalö toröi ia ba lumö-lumö Zokhö fa'abölö.",
            "Wong kang manggon ing pangayomane Kang Mahaluhur, bakal lerem ana ing ayang-ayange Kang Mahakwasa.",
            "Jalma anu nyalindung ka Nu Maha Agung, bakal cicing di handapeun iyuhna Nu Maha Kawasa.",
            "Manang ise na maringan di pangondingan ni Natumimbul i, marborngin ma ibana di linggoman ni Pargogo na so hatudosan."))
        addAll(regionalVerse(19, 91, 2, "perlindungan,iman,keberanian",
            "Imane khö So'aya: \"Naha wolaunigu ba bentenggu, Lowalangigu si lö faröi khögu.\"",
            "Aku arep matur marang Pangeran Yehuwah: \"Paduka pangungsen lan beteng kawula, Gusti Allah kawula ingkang kawula pitados.\"",
            "Kaula bakal nyebut ka PANGERAN: \"Anjeun benteng sareng panyalindungan kaula; Allah anu ku kaula dipercaya.\"",
            "Ningon do ahu tu Jahowa: Haporusanku dohot partanobatoanku, Debatangku, na huhaposi!"))
        addAll(regionalVerse(19, 91, 4, "perlindungan,kasih,damai",
            "I'orifi ndra'ugö ba gafinia, ba barö gafinia ösöndra wolumö.",
            "Panjenengane bakal ngungkuli kowe kalawan elare, lan ing sangisoring swiwine kowe bakal oleh pangayoman.",
            "Anjeunna bakal ngalindungan hidep ku jangjang-Na; di handapeun panangtayungan-Na hidep bakal aman.",
            "Linggomanna do ho marhitehite habongna, jala marhaporusan tu toru ni habongna do ho."))

        // Mazmur 121:1-2, 8
        addAll(regionalVerse(19, 121, 1, "pengharapan,doa,perlindungan",
            "U'andrö hörögu ba hili-hili; heza moroi wanolo khögu?",
            "Mripatku tumenga marang ing gunung-gunung; saka ngendi tekane pitulunganku?",
            "Kaula neuteup ka gunung-gunung; ti mana datangna pitulung pikeun kaula?",
            "Manaili do mataku tu angka dolok: sian dia ulaning ro pangurupion di ahu?"))
        addAll(regionalVerse(19, 121, 2, "perlindungan,iman,penciptaan",
            "Moroi khö So'aya wanolo khögu, sangowölö'ö banua si yaw̃a ba ulidanö.",
            "Pitulunganku iku saka Pangeran Yehuwah, kang nitahake langit lan bumi.",
            "Pitulung pikeun kaula datang ti PANGERAN, anu nyiptakeun langit jeung bumi.",
            "Sian Jahowa, Sitompa langit dohot tano on, do ro pangurupion di ahu."))
        addAll(regionalVerse(19, 121, 8, "perlindungan,pengharapan,damai",
            "Irörögö So'aya we'amöiu ba we'auli-möi, i'otarai da'a irugi zilö aetu.",
            "Pangeran Yehuwah bakal njaga metu lan mlebune lakumu, wiwit saiki nganti salawase.",
            "PANGERAN bakal ngajaga ka mana bae hidep indit jeung mulang, ti ayeuna nepi ka salilana.",
            "Sai ramotan ni Jahowa do lahom dohot mulakmu, olat ni on ro di salelenglelengna."))

        // Amsal 3:5-6
        addAll(regionalVerse(20, 3, 5, "iman,hikmat,pengharapan",
            "Faduhu'ö dödöu khö So'aya si fao fefu dödöu, ba böi be'e dötönaföu ba wa'atua-tuau samösa.",
            "Kumandela marang Pangeran Yehuwah kalawan gumolonging atimu, lan aja ngendelake kawicaksananmu dhewe.",
            "Sing percaya ka PANGERAN kalawan sapinuh hate; ulah ngandelkeun akal sorangan.",
            "Haposi ma Jahowa sian nasa roham, jala unang marpangunsandean ho tu pingkiranmu sandiri."))
        addAll(regionalVerse(20, 3, 6, "hikmat,iman,bimbingan",
            "Börögö ia ba ngawalö lalamu, ba Ia zangodödögö lalamu.",
            "Ing sakehing lakumu diakoni, temah Panjenengane kang bakal nglencengake dalanmu.",
            "Inget ka Anjeunna dina sakur lampah hidep, tangtu Anjeunna bakal nuduhkeun jalan nu bener.",
            "Sai tanda Ibana di nasa dalanmu, asa Ibana patigor angka dalanmu."))

        // Yesaya 40:31 & 41:10
        addAll(regionalVerse(23, 40, 31, "kekuatan,pengharapan,ketekunan",
            "Ba niha samolala khö So'aya, lasöndra wa'abölö si bohou; la'oroma'ö gafi hulö moyo si yaw̃a.",
            "Nanging wong kang nganti-anti marang Pangeran Yehuwah bakal kaparingan kekuwatan anyar, bakal mumbul kaya manuk garudha.",
            "Tapi jalma-jalma anu ngarep-ngarep ka PANGERAN bakal meunang tanaga anyar, ngapung luhur kawas heulang.",
            "Alai angka na marhaposan tu Jahowa maruli hagogoon mardapotdapot, marhabonghabong do nasida songon lali."))
        addAll(regionalVerse(23, 41, 10, "keberanian,kekuatan,perlindungan,damai",
            "Böi ata'u, me fao Ndra'o khöu; böi aila dödöu, me Ya'o Lowalangiu. U'abölö'ö ndra'ugö ba utolo ndra'ugö.",
            "Aja wedi, amarga Ingsun nunggil karo kowe; aja semplah, amarga Ingsun iki Gusti Allahmu. Ingsun bakal nyantosakake lan mitulungi kowe.",
            "Ulah sieun, sabab Kami nyarengan; ulah geumpeur, sabab Kami teh Allah hidep. Kami bakal nguatkeun sarta nulungan hidep.",
            "Unang ho mabiar, ai ahu do donganmu! Unang biahaton ho, ai ahu do Debatam! Ahu margogoihon ho huhut mangurupi ho."))

        // Yeremia 29:11
        addAll(regionalVerse(24, 29, 11, "pengharapan,damai,rencana,iman",
            "Me aboto ba dödögu ngawalö zöndra-Gu khömi, imane So'aya: söndra wa'ohahau dödö, lö fa'acilaka, ba wame'e khömi dötönafö si sökhi.",
            "Amarga Ingsun nguningani rancangan-Ku tumrap kowe, mangkono pangandikane Pangeran Yehuwah, yaiku rancangan tentrem-rahayu lan dudu bilai, supaya kowe duwe pangarep-arep.",
            "Sabab Kami apal kana rarancang Kami pikeun hidep, dawuh PANGERAN, nyaeta rarancang kasalametan lain kacilakaan, sangkan hidep boga mangsa hareup anu pinuh harepan.",
            "Ai nunga huboto angka sangkap na husangkapi taringot tu hamu, ninna Jahowa, sangkap hasonangan do ndada sangkap hamagoan, asa hubahen di hamu ari sogot na marhaposan."))

        // Ratapan 3:22-23
        addAll(regionalVerse(25, 3, 22, "kasih,syukur,pengharapan",
            "Lö aetu wa'omasi So'aya, ba lö tebulö wa'ahakhö dödö-Nia.",
            "Sih-kadarmane Pangeran Yehuwah ora tau entek, lan kawelasane ora tau sirna.",
            "Kanyaah PANGERAN teu aya tungtungna, welas asih-Na henteu pernah beak.",
            "Asi ni roha ni Jahowa do na so olo mansadi, ndang marujung angka denggan basana."))
        addAll(regionalVerse(25, 3, 23, "kasih,syukur,pagi,pengharapan",
            "Sihulö ibohouni ero ma'ökhö ba zihulöwongi; ebua sibai wa'alöfaröi-U!",
            "Tansah anyar saben esuk; agung temen kasetyan Paduka!",
            "Salawasna anyar unggal isuk; agung pisan kasatiaan Anjeun!",
            "Maimbaru do i ganup sogot, godang do habonaronmu!"))

        // Matius 5:3, 9, 14
        addAll(regionalVerse(40, 5, 3, "sukacita,rendah hati,berkat",
            "Ya'ahowu niha si numana ba dödö, me ya'ira zokhö banua si yaw̃a.",
            "Rahayu wong kang miskin ing roh, amarga iku kang nduweni Kratoning Swarga.",
            "Bagja jalma anu rumaosa butuh ka Allah, sabab maranehna anu boga Karajaan Sawarga.",
            "Martua ma na pogos tondi, ai di nasida do harajaon banua ginjang i!"))
        addAll(regionalVerse(40, 5, 9, "damai,kasih,keluarga",
            "Ya'ahowu niha samazökhi fa'atulö, me lafotöi ira ono Lowalangi.",
            "Rahayu wong kang ngrukunake, amarga iku bakal disebut putraning Allah.",
            "Bagja jalma anu ngahudangkeun karukunan, sabab maranehna bakal disebut putra-putra Allah.",
            "Martua ma sibahen dame, ai goaron do nasida anak ni Debata!"))
        addAll(regionalVerse(40, 5, 14, "terang,kasih,hikmat",
            "Ya'ami haga gulidanö. Banua si so ba hili lö tola mutabini.",
            "Kowe iku pepadhanging jagad. Kutha kang ana ing pucuking gunung ora bisa ndhelik.",
            "Aranjeun teh caangna dunya. Kota anu diadegkeun di luhur gunung moal bisa nyumput.",
            "Hamu do panondang ni portibi on! Ndang tarondingi huta na di atas dolok."))

        // Matius 6:9, 33-34
        addAll(regionalVerse(40, 6, 9, "doa,iman,syukur",
            "Börö da'ö, mi'angandrö simane da'a: Ama-ma ba zorugo, ya'amoni'ö döi-U.",
            "Mulane padha ndedongaa mangkene: Dhuh Rama kawula ingkang wonten ing swarga, asma Paduka mugi kasucekaken.",
            "Jadi kudu kieu ngadoa teh: Rama kaula nu di sawarga, mugi jenengan Anjeun disucikeun.",
            "Songon on ma tangiangmuna: Ale Amanami na di banua ginjang! Sai pinarbadia ma goarmu!"))
        addAll(regionalVerse(40, 6, 33, "iman,kebenaran,berkat",
            "Mi'alui si'oföna mbanua Lowalangi ba fa'atulö-Nia, ba fefu da'ö la'ono-ono khömi.",
            "Nanging goleka dhisik Kratoning Allah lan kabenerane, temah kabeh mau bakal diparingake marang kowe.",
            "Utamakeun heula Karajaan Allah jeung kabeneran-Na, tangtu sagala rupa eta oge bakal ditambahkeun ka aranjeun.",
            "Alai jumolo ma lului hamu harajaon ni Debata dohot hatigoranna, dung i tambahononna do sude angka ondeng tu hamuna!"))
        addAll(regionalVerse(40, 6, 34, "damai,ketenangan,pengharapan",
            "Börö da'ö böi aila dödömi ba zimahemolu; abönö wa'afökhö ma'ökhö ba zi ma'ökhö.",
            "Mulane aja padha sumelang ing bab dina sesuk, awit dina sesuk duwe kasusahan dhewe.",
            "Ku sabab eta ulah hariwang kana poe isuk, da poe isuk ge boga kanyeri sorangan.",
            "Antong, unang holsoan hamu taringot tu ari marsogot, ai sarihonon ni ari marsogot do na ringkot disi."))

        // Matius 11:28
        addAll(regionalVerse(40, 11, 28, "damai,ketenangan,kekuatan,pengharapan",
            "Mi'ae khö-Gu, ya'ami fefu si erege tödö ba si abua noro, ba Ube'e khömi wa'ahono dödö.",
            "Padha mrenea, he kowe kabeh kang sayah lan kamomotan abot, Ingsun bakal paring tentrem marang kowe.",
            "Cing ka Kami, sakabeh anu capek jeung beurat tanggungan, Kami bakal mere katenangan ka aranjeun.",
            "Ro ma hamu tu Ahu, hamu angka na loja jala na sorat, asa hupasonang hamu!"))

        // Yohanes 1:1, 5, 14
        addAll(regionalVerse(43, 1, 1, "firman,kebenaran,awal",
            "Ba mböröta no so Daroma Li; ba Daroma Li andrö fao khö Lowalangi, ba Lowalangi Daroma Li andrö.",
            "Ing wiwitan wus ana Sang Sabda; Sang Sabda iku nunggil karo Gusti Allah, lan Sang Sabda iku Gusti Allah.",
            "Dina mimitina geus aya Firman. Firman teh nyarengan Allah, jeung Firman teh Allah.",
            "Di mulana i nunga adong Hata i, jala saor tu Debata do Hata i, jala Debata do Hata i."))
        addAll(regionalVerse(43, 1, 5, "terang,pengharapan,kekuatan",
            "Ba haga andrö muhaga ba zogömi-gömi, ba lö ilau ya'ia ogömi-gömi.",
            "Pepadhang iku sumunar ing sajroning pepeteng, lan pepeteng ora bisa nyirep.",
            "Caang teh nyaangan di nu poek, sarta kapeok henteu bisa mareumanana.",
            "Na marsinondang do Panondang i di bagasan na holom, alai ndang dijangkon na holom i."))
        addAll(regionalVerse(43, 1, 14, "firman,kasih,kebenaran",
            "Ba Daroma Li andrö tobali niha, ba toröi Ia ba gotaluada, afönu fa'omasi ba fa'aduhu.",
            "Sang Sabda wus manjalma dadi manungsa, sarta dedalem ing antarane kita, kebak sih-rahmat lan kayekten.",
            "Firman teh geus jadi manusa, sarta linggih di antara urang, pinuh ku kurnia jeung bebeneran.",
            "Gabe daging ma Hata i jala maringanan di tongatonga ni hita on, gok asi ni roha dohot hasintongan."))

        // Yohanes 3:16-17
        addAll(regionalVerse(43, 3, 16, "kasih,iman,pengharapan,keselamatan",
            "Me si manö wa'omasi Lowalangi ba gulidanö, irege Ibe'e Nononia si ha sambua, ena'ö dozi samati khö-Nia lö tekiko, ena'ö lasöndra wa'auri si lö aetu.",
            "Awitdene Gusti Allah anggone ngasihi marang jagad iku nganti masrahake Putrane kang ontang-anting, supaya saben wong kang pracaya marang Panjenengane aja nganti nemu karusakan, nanging nduwenana urip langgeng.",
            "Sabab sakitu nyaahna Allah ka alam dunya, nepi ka maparinkeun Putra-Na anu tunggal, supaya sakur anu percaya ka Anjeunna ulah binasa, tapi meunang hirup anu langgeng.",
            "Ai songon on do holong ni roha ni Debata di portibi on, pola do Anakna na sasada i dilehon, asa unang mago ganup na porsea di Ibana, asa hangoluan na salelenglelengna di ibana."))
        addAll(regionalVerse(43, 3, 17, "kasih,keselamatan,pengampunan",
            "Me tenga ba wanguhuku gulidanö Ifatenge Nononia Lowalangi, hiza ena'ö te'orifi gulidanö ba khö-Nia.",
            "Awit Gusti Allah anggone ngutus Putrane marang jagad iku ora kanggo ngadili jagad, nanging supaya jagad slamet lantaran Panjenengane.",
            "Sabab Allah ngutus Putra-Na ka dunya teh lain pikeun ngahukum dunya, tapi pikeun nyalametkeun dunya ku jalan Anjeunna.",
            "Ai ndang na laho manguhumi portibi on umbahen na disuru Debata Anakna tu portibi on; naeng paluaonna portibi on marhite sian Ibana, umbahen na disuru."))

        // Yohanes 14:1, 6, 27
        addAll(regionalVerse(43, 14, 1, "damai,iman,pengharapan",
            "\"Böi abu dödömi; mamati ami khö Lowalangi, ba mamati göi ami khö-Gu.\"",
            "\"Atimu aja nganti goreg; padha pracayaa marang Gusti Allah, lan pracayaa marang Aku uga.\"",
            "\"Hate aranjeun ulah ngarasa bingung; sing percaya ka Allah, sarta percaya oge ka Kami.\"",
            "\"Unang ma bonsa rohamuna! Porsea ma hamu di Debata, jala porsea ma hamu di Ahu!\""))
        addAll(regionalVerse(43, 14, 6, "kebenaran,iman,kehidupan",
            "Imane Yesu khönia: \"Ya'o lala ba fa'aduhu ba fa'auri.\"",
            "Gusti Yesus ngandika: \"Aku iki dalan lan kayekten sarta urip.\"",
            "Yesus ngadawuh: \"Kami teh jalan, bebeneran, jeung kahirupan.\"",
            "Didok Jesus ma tu ibana: \"Ahu do dalan i dohot hasintongan dohot hangoluan!\""))
        addAll(regionalVerse(43, 14, 27, "damai,ketenangan,keberanian",
            "Fa'ohahau dödö Uröi khömi; fa'ohahau dödö-Gu Ube'e khömi. Böi abu dödömi ba böi ata'u.",
            "Tentrem-rahayu Daktinggalake marang kowe; tentrem-rahayu-Ku Dakparingake marang kowe. Atimu aja goreg lan aja wedi.",
            "Katengtreman Kami tinggalkeun pikeun aranjeun; katengtreman Kami sorangan dibikeun ka aranjeun. Ulah bingung jeung ulah sieun.",
            "Dame do hutinggalhon di hamu; dame na di Ahu i do hulehon di hamu. Unang ma bonsa rohamuna jala unang ma mabiar!"))

        // Roma 8:28, 31, 39
        addAll(regionalVerse(45, 8, 28, "pengharapan,iman,kasih",
            "Aboto ba dödöda, wa Lowalangi zolau ngawalö hadia ia tobali fa'asökhi ba niha sangomasi Ia.",
            "Kita padha sumurup, yen Gusti Allah tumindak ing samubarang kabeh kanggo kabecikane wong kang padha tresna marang Panjenengane.",
            "Urang nyaho yen dina sagala hal Allah damel pikeun kahadean jalma-jalma anu mikanyaah Anjeunna.",
            "Alai taboto do, saluhutna do manumpak tu na denggan di angka na marholong ni roha di Debata."))
        addAll(regionalVerse(45, 8, 31, "keberanian,kekuatan,perlindungan",
            "Na fao Lowalangi khöda, ha niha zomasi mandöfa khöda?",
            "Yen Gusti Allah ana ing pihak kita, sapa ta kang wani nglawan kita?",
            "Lamun Allah aya di pihak urang, saha anu bakal bisa ngalawan urang?",
            "Ia molo Debata donganta, ise ma alonta?"))
        addAll(regionalVerse(45, 8, 39, "kasih,pengharapan,keselamatan",
            "Lö hadia ia zi tola mamabali ya'ita moroi ba wa'omasi Lowalangi si so ba khö Keriso Yesu, So'aya ya'ita.",
            "Ora ana barang siji wae kang bisa misahake kita saka sihe Gusti Allah kang ana ing Sang Kristus Yesus, Gusti kita.",
            "Taya hiji oge anu sanggup misahkeun urang tina kanyaah Allah anu aya dina Kristus Yesus, Gusti urang.",
            "Ndang tarbahen manang aha mangarampas hita sian holong ni roha ni Debata, na di bagasan Kristus Jesus, Tuhanta i."))

        // 1 Korintus 13:4, 7, 13
        addAll(regionalVerse(46, 13, 4, "kasih,kesabaran,rendah hati",
            "Fa'omasi andrö sabara ba sökhi tödö; lö fahöli ia, lö isura-sura ia ba lö faya.",
            "Katresnan iku sabar lan becik atine; katresnan iku ora meri lan ora gumunggung.",
            "Kanyaah teh sabar sarta hade hate; henteu sirik, henteu sombong, henteu adigung.",
            "Na lambas do roha ni haholongon i jala na sortali, ndang mangiburu haholongon i, ndang tenga, ndang dipaburnangburnang dirina."))
        addAll(regionalVerse(46, 13, 7, "kasih,ketekunan,pengharapan,iman",
            "I'olo'ö fefu, ifatugu dödönia ba ngawalö, itötöna ngawalö, ba sabara ia ba ngawalö.",
            "Nyamadhi samubarang kabeh, pracaya marang samubarang kabeh, ngarep-arep samubarang kabeh, sabar nyangga samubarang kabeh.",
            "Daek nanggung sagala perkara, percaya kana sagala hal, salawasna ngarep-ngarep, jeung sabar nyanghareupan naon bae.",
            "Saluhut do ditanom rohana, saluhut do dihaporseai, saluhut do dihirimi, saluhut do ditaon."))
        addAll(regionalVerse(46, 13, 13, "kasih,iman,pengharapan",
            "Börö da'ö toröi zi tölu andre: famati, fanötöna, ba fa'omasi; ba si fondrege sebua ya'ia fa'omasi.",
            "Dadi kang tetep iku telung prakara iki, yaiku pangandel, pangarep-arep lan katresnan; nanging kang gedhe dhewe iku katresnan.",
            "Jadi anu tetep langgeng teh aya tilu: iman, pangharepan, jeung kanyaah. Tapi anu pangagungna nyaeta kanyaah.",
            "Asa tolu do na hot: i ma haporseaon, pangkirimon dohot haholongon; alai haholongon do na umbalga i."))

        // Galatia 5:22-23
        addAll(regionalVerse(48, 5, 22, "kasih,sukacita,damai,kesabaran",
            "Hiza bua Geheha andrö: fa'omasi, fa'omuso dödö, fa'ohahau dödö, fa'asabara, fa'asökhi tödö, fa'alöfaröi.",
            "Nanging wohing Roh iku: katresnan, kabungahan, tentrem-rahayu, kasabaran, kamurahan, kabecikan, kasetyan.",
            "Sabalikna, buahna Roh teh: kanyaah, kabungahan, katengtreman, kasabaran, kahadean, kasaenan, kasatiaan.",
            "Alai angka on do parbue ni Tondi: holong ni roha, las ni roha, dame, lambas ni roha, habasaron, habasaon, haporseaon."))

        // Filipi 4:4, 6-7, 13
        addAll(regionalVerse(50, 4, 4, "sukacita,syukur",
            "Mi'omusoi'ö dödömi ba khö So'aya sagötö fa'auri! Uwa'ö zui: Mi'omusoi'ö dödömi!",
            "Padha bungaha ana ing Gusti ing salawase! Aku kandha maneh: Padha bungaha!",
            "Sing bungah salawasna dina Gusti! Sakali deui disebutkeun: Sing bungah!",
            "Marlas ni roha ma hamu tongtong di bagasan Tuhan i! Huulahi ma mandok: Marlas ni roha ma hamu!"))
        addAll(regionalVerse(50, 4, 6, "doa,syukur,damai,ketenangan",
            "Böi abu dödömi ba ngawalö hadia ia, hiza ba ngawalö mi'andrö khö Lowalangi ba wangandrö si fao fangandrö saohagölö.",
            "Aja padha kuwatir bab apa-apa, nanging ing samubarang prakara panyuwunmu lairna marang Gusti Allah sarana pandonga lan panuwun.",
            "Ulah hariwang kana naon bae; dina sagala hal, pasrahkeun pamenta aranjeun ka Allah dina doa kalawan rasa sukur.",
            "Unang holsohon hamu agia aha; alai sandok pabotohon hamu ma tu Debata pangidoanmuna marhitehite tangiang dohot elehelek mardongan mauliate!"))
        addAll(regionalVerse(50, 4, 7, "damai,ketenangan,perlindungan",
            "Ba fa'ohahau dödö Lowalangi si töra moroi ba gera-era niha, irörögö dödömi ba era-erami ba khö Keriso Yesu.",
            "Temah tentrem-rahayuning Allah kang ngungkuli sakehing akal bakal rumeksa ati lan pikiranmu ana ing Sang Kristus Yesus.",
            "Tangtu katengtreman Allah anu ngaleuwihan sagala akal manusa, bakal ngajaga hate jeung pikiran aranjeun dina Kristus Yesus.",
            "Jala dame ni Debata na sumurung sian saluhut roha, i ma mangaramoti angka ateate dohot pingkiranmuna di bagasan Kristus Jesus!"))
        addAll(regionalVerse(50, 4, 13, "kekuatan,iman,keberanian",
            "Fefu ngawalö tola utahögö ba khö-Nia samena fa'abölö khögu.",
            "Samubarang kabeh bisa daklakoni ana ing Panjenengane kang paring kekuwatan marang aku.",
            "Sagala hal bisa ku kaula disanghareupan ku karana Kristus anu nguatkeun kaula.",
            "Saluhutna do tarpatupa ahu marhitehite Ibana, na margogoihon ahu!"))

        // Ibrani 11:1 & Yakobus 1:5
        addAll(regionalVerse(58, 11, 1, "iman,pengharapan",
            "Famati andrö ya'ia dane-dane ngawalö nitötöna ba tandra ngawalö si lö oroma.",
            "Iman iku dhasare samubarang kang diarep-arep, lan buktinipun prakara-prakara kang ora katon.",
            "Iman teh kapercayaan kana sagala hal anu dipiharep, jeung bukti kana perkara anu henteu katingali.",
            "Alai anggo haporseaon i, i do pos ni roha di angka sihirimon, jala pamotoan na tontu taringot tu na so niida."))
        addAll(regionalVerse(59, 1, 5, "hikmat,doa,iman",
            "Na so ba gotaluami zambö fa'atua-tua, ya'i'andrö khö Lowalangi same'e si fao fa'omasi ba lö famaeri.",
            "Menawa ing antaramu ana kang kekurangan kawicaksanan, nyuwuna marang Gusti Allah kang maringi kanthi loma.",
            "Upama di antara aranjeun aya nu kurang hikmat, geura penta ka Allah anu maparin kalawan berehan.",
            "Alai molo adong di hamu na hurangan bisuk, dipangido ma tu Debata, na buas mangalehon tu saluhut."))

        // Wahyu 21:4-5
        addAll(regionalVerse(66, 21, 4, "pengharapan,damai,sukacita,keselamatan",
            "Ba I'osö fefu idanö hörö moroi ba höröra, ba lö sa'e fa'amate, lö fa'abu dödö, ba lö fe'e.",
            "Panjenengane bakal ngusap sakehing luh saka ing mripate, lan pati bakal ora ana maneh, uga susah lan tangis bakal sirna.",
            "Anjeunna bakal ngusap sakabeh cimata tina panonna; moal aya deui maot, kasedih, ceurik, atawa kanyeri.",
            "Jadi apusan ni Debata ma nasa iluilunasida sian matanasida: ndang adong be hamatean nang arsak ni roha; nang anggukangguk nang na hansit ndang adong be."))
        addAll(regionalVerse(66, 21, 5, "pengharapan,penciptaan,kebenaran",
            "Ba Imane Si dadao ba nahia wa'arazo: \"Hiza, Ubohouni fefu ngawalö!\"",
            "Sang Pinundhi kang lenggah ing dhampar banjur ngandika: \"Lah, samubarang kabeh Dakgawe anyar!\"",
            "Anjeunna anu linggih dina tahta ngadawuh: \"Tingali, Kami ngajadikeun sagala hal jadi anyar!\"",
            "Dung i didok na hundul di habangsa i ma: \"Ida ma, saluhutna do hupaimbaru!\""))
    }
}
