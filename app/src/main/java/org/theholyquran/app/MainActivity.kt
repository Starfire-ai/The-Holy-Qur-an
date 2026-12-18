package org.theholyquran.app
import android.graphics.Bitmap
import android.Manifest
import android.content.Intent
import android.content.SharedPreferences
import android.media.MediaPlayer
import android.media.AudioAttributes
import android.media.MediaRecorder
import android.net.Uri
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebSettings
import android.graphics.pdf.PdfRenderer
import android.os.Bundle
import android.os.Build
import android.os.ParcelFileDescriptor
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.io.File
import org.json.JSONArray
import java.time.LocalDate
private val navy=Color(0xFF102D63)
private val blue=Color(0xFF1746A2)
private val alislamReciters=setOf("Maulana Feroz Alam","Aiman Almaliki","Qari Muhammad Ashiq")
private val reciterNames=listOf("Maulana Feroz Alam","Aiman Almaliki","Qari Muhammad Ashiq")
private data class DailyVerse(val arabic:String,val translation:String,val reference:String)
private val dailyVerses=listOf(
 DailyVerse("الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ","All praise belongs to Allah, Lord of all the worlds,","Al-Fatihah 1:2"),
 DailyVerse("الرَّحْمَٰنِ الرَّحِيمِ","The Gracious, the Merciful,","Al-Fatihah 1:3"),
 DailyVerse("مَالِكِ يَوْمِ الدِّينِ","Master of the Day of Judgment.","Al-Fatihah 1:4"),
 DailyVerse("إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ","Thee alone do we worship and Thee alone do we implore for help.","Al-Fatihah 1:5"),
 DailyVerse("اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ","Guide us in the right path-","Al-Fatihah 1:6"),
 DailyVerse("صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ","The path of those on whom Thou hast bestowed Thy blessings, those who have not incurred Thy displeasure, and those who have not gone astray.","Al-Fatihah 1:7")
)
private data class Edition(val title:String,val detail:String,val asset:String)
private val editions=listOf(
 Edition("The Holy Qur’an — English","Arabic text and English translation · Maulawi Sher Ali","quran/source/Holy-Quran-English-Sher-Ali.pdf"),
 Edition("The Holy Qur’an — Arabic Only","Arabic text · Yassarnal Qur’an style · 608 pages","quran/source/Holy-Quran-Arabic-Only.pdf"),
 Edition("Kur’aan Kronkron No — Asante Twi","Arabek Atwerɛnsɛm ne Asante Nkyerɛaseɛ · Yusuf Ahmad Edusei","quran/source/Holy-Quran-Asante-Twi.pdf"))
private data class SurahEntry(val number:Int,val name:String,val printedPage:Int)
private val surahs = """Al-Fatihah|1
Al-Baqarah|2
Al-e-'Imran|67
An-Nisa'|105
Al-Ma'idah|146
Al-An'am|175
Al-A'raf|207
Al-Anfal|243
At-Taubah|257
Yunus|284
Hud|305
Yusuf|326
Ar-Ra'd|346
Ibrahim|355
Al-Hijr|365
An-Nahl|375
Bani Isra'il|396
Al-Kahf|413
Maryam|431
Ta Ha|442
Al-Anbiya'|458
Al-Hajj|473
Al-Mu'minun|487
An-Nur|500
Al-Furqan|515
Ash-Shu'ara'|526
An-Naml|543
Al-Qasas|557
Al-'Ankabut|573
Ar-Rum|585
Luqman|595
As-Sajdah|601
Al-Ahzab|606
Saba'|621
Fatir|631
Ya Sin|640
As-Saffat|650
Sad|663
Az-Zumar|673
Al-Mu'min|686
Ha Mim As-Sajdah|700
Ash-Shura|710
Az-Zukhruf|720
Ad-Dukhan|731
Al-Jathiyah|736
Al-Ahqaf|742
Muhammad|749
Al-Fath|756
Al-Hujurat|763
Qaf|767
Adh-Dhariyat|772
At-Tur|778
An-Najm|783
Al-Qamar|788
Ar-Rahman|793
Al-Waqi'ah|799
Al-Hadid|806
Al-Mujadalah|813
Al-Hashr|818
Al-Mumtahanah|823
As-Saff|827
Al-Jumu'ah|830
Al-Munafiqun|832
At-Taghabun|835
At-Talaq|838
At-Tahrim|842
Al-Mulk|845
Al-Qalam|849
Al-Haqqah|854
Al-Ma'arij|859
Nuh|863
Al-Jinn|867
Al-Muzzammil|871
Al-Muddaththir|874
Al-Qiyamah|878
Ad-Dahr|881
Al-Mursalat|885
An-Naba'|889
An-Nazi'at|892
'Abasa|895
At-Takwir|898
Al-Infitar|900
At-Tatfif|902
Al-Inshiqaq|905
Al-Buruj|907
At-Tariq|909
Al-A'la|910
Al-Ghashiyah|912
Al-Fajr|914
Al-Balad|917
Ash-Shams|919
Al-Lail|921
Ad-Duha|923
Al-Inshirah|924
At-Tin|925
Al-Alaq|926
Al-Qadr|928
Al-Bayyinah|929
Az-Zilzal|931
Al-Adiyat|932
Al-Qari'ah|933
At-Takathur|934
Al-Asr|935
Al-Humazah|936
Al-Fil|937
Quraish|937
Al-Ma'un|938
Al-Kauthar|938
Al-Kafirun|939
An-Nasr|939
Al-Lahab|940
Al-Ikhlas|940
Al-Falaq|941
An-Nas|941""".lines().mapIndexed { i,line -> val v=line.split("|"); SurahEntry(i+1,v[0],v[1].toInt()) }
private val juzPages = listOf(1,29,56,84,111,138,165,194,222,249,275,306,335,365,396,425,458,487,518,551,580,611,642,678,707,742,774,813,845,889)

internal data class Lesson(val source:String,val reference:String,val guide:String)
private data class SourceBook(val title:String,val pages:Int,val status:String)
private val onlineReferences=listOf(
 "Alislam Digital Library — The Holy Qur’an, Arabic Only (Yassarnal Qur’an style; 608 pages)",
 "Alislam Digital Library — The Holy Qur’an, Arabic text and English translation by Maulawi Sher Ali",
 "Alislam Digital Library — The Holy Qur’an with Five Volume Commentary (Volumes 1–5)",
 "Alislam Digital Library — Qā‘idah Yassarnal-Qur’an",
 "Alislam Digital Library — Introduction to Qur’anic Script",
 "Alislam Digital Library — Dictionary of the Holy Qur’an",
 "Alislam Digital Library — Message of the Holy Qur’an",
 "Alislam Digital Library — Essence of the Holy Qur’an",
 "Alislam Quran Search — Arabic text, chapter/verse selection and search documentation",
 "Alislam Multimedia — Tilawat Holy Qur’an audio/video archive", "Alislam Digital Library — Qaida Tartil-ul-Qur’an (34 lessons)", "Alislam Digital Library — Talim-ul-Qur’an", "Alislam Digital Library — An Outline of Early Islamic History (N. R. A. G. Soofi)", "Alislam Digital Library — An Outline of Early Islamic History", "Alislam Digital Library — Qaida Tartil-ul-Qur’an (34 lessons)", "Alislam Digital Library — Talim-ul-Qur’an", "Alislam Digital Library — An Outline of Early Islamic History (N. R. A. G. Soofi)", "Alislam Digital Library — An Outline of Early Islamic History"
).distinct()
private val sourceBooks=listOf(
 SourceBook("Dictionary of the Holy Qur’an",880,"Reference title catalogued; full text not bundled"),SourceBook("English Qaida: Tarteel-ul-Qur’an",128,"Source introduction inspected; one attributed recitation guide integrated; full book not bundled"),SourceBook("Essence of Islam, Volume I",543,"Text extracted; distinct from Essence of the Holy Qur’an"),SourceBook("Essence of the Holy Qur’an",190,"Source inspected; two attributed Surah-study guides integrated; full book not bundled"),
 SourceBook("Five-Volume Commentary, Volume 1",817,"Reference title catalogued; full text not bundled"),SourceBook("Five-Volume Commentary, Volume 2",782,"Source inspected; two attributed study guides integrated; full book not bundled"),SourceBook("Five-Volume Commentary, Volume 3",729,"Contents and method inspected; no separate verse lesson integrated yet; full book not bundled"),SourceBook("Five-Volume Commentary, Volume 4",999,"Contents and Surah Maryam opening inspected; one attributed commentary guide integrated; full book not bundled"),SourceBook("Five-Volume Commentary, Volume 5",718,"Contents and subject index inspected; index-navigation lesson integrated; full book not bundled"),
 SourceBook("Holy Qur’an Arabic — Arabic Only",608,"Packaged offline · Yassarnal Qur’an style · Alislam Digital Library copy verified byte-for-byte against supplied PDF"),SourceBook("Holy Qur’an Asante",749,"Packaged offline · Asante Twi edition · supplied PDF"),SourceBook("Holy Qur’an English",1028,"Packaged offline · Maulawi Sher Ali edition · supplied PDF"),SourceBook("Holy Qur’an English by Muhammad Zafrulla Khan",732,"Alternative translation; not selected Sher Ali edition"),
 SourceBook("Introduction to the Study of the Holy Qur’an",346,"Reference title catalogued; full text not bundled"),SourceBook("Introduction to Qur’anic Script",178,"Academic source; indexing pending"),SourceBook("The Light of the Holy Qur’an (Nurul-Qur’an) I & II",208,"Source inspected; one attributed study guide integrated; full book not bundled"),SourceBook("Message of the Holy Qur’an",622,"Subject index inspected; one attributed study guide integrated; full book not bundled"),SourceBook("Q Read: Understanding Tajweed, Book 2",52,"External supplementary reference; Alislam Qaida and Talim are primary"),SourceBook("Split-Word Urdu-English Qur’an",363,"Reference title catalogued; full text not bundled"),SourceBook("Tajweed Rules of the Qur’an Kareema",317,"Reference listed; lesson extraction pending"),SourceBook("Tajweed Rules of the Qur’an, Part 3",131,"Reference listed; lesson extraction pending"),SourceBook("Talim-ul-Qur’an",278,"Source inspected; three Arabic grammar study guides integrated; full book not bundled"),SourceBook("Qā‘idah Yassarnal-Qur’an, English 2025",112,"Source inspected; two reading-rule study guides integrated; full book not bundled"),SourceBook("Ajrumiyyah: Arabic Language Instruction",37,"Supplementary grammar reference; Alislam Talim-ul-Qur’an is primary"))
private val lessons=mapOf(
"Qur’anic Arabic Vocabulary" to Lesson("Dictionary of the Holy Qur’an — Malik Ghulam Farid","Alphabetical entries; Qur’anic references and explanations","Look up the headword or root, compare its explanation with cited verses, and read each verse in context."),
"Arabic Grammar: Foundations" to Lesson("Talim-ul-Qur’an — Dr. Karimullah Zirvi, Alislam Digital Library","Book objectives, p. 9: basic Arabic grammar, correct recitation, split-word translation and commentary study","Begin with the basic Arabic grammar material in Talim-ul-Qur’an, then connect it to the book’s split-word translation exercises. The supplied Ajrumiyyah translation is supplementary reading."),
"Qā‘idah Yassarnal-Qur’an" to Lesson("Qā‘idah Yassarnal-Qur’an — Hadrat Pir Manzoor Muhammad","2025 English edition","Work through the Qa‘idah in order and practise each printed example."),
"Stopping Signs and Waqf" to Lesson("Qaida Tartil-ul-Qur’an — Alislam Digital Library","Lesson 30: ways of stoppage; Lesson 34: waqf, waqfah, saktah and punctuation signs","Study where and how to stop, pause and resume. Practise the printed examples and observe the punctuation signs as explained in the book."),
"Pronunciation and Fluency" to Lesson("Qaida Tartil-ul-Qur’an — Alislam Digital Library","Lessons 1, 2, 11 and 15B","Follow the sequence for letter recognition, compound forms, vowel marks and pronunciation refinement. Complete the revision exercises before moving on."),
"Noon Sakin and Tanween" to Lesson("Qaida Tartil-ul-Qur’an — Alislam Digital Library","Lessons 18–21 and 25–26: tanwin, clarity and suppression of nunation, collective practice and merging","Follow the Qaida’s own sequence and terminology. Practise each example before moving to the collective exercises."),
"Five-Volume Tafsir and Commentary" to Lesson("The Holy Qur’an with English Translation and Commentary","Vol. 1 Al-Fatihah–Al-Baqarah; Vol. 2 Al-e-‘Imran–At-Taubah; Vol. 3 Yunus–Al-Kahf; Vol. 4 Maryam–Al-Jathiyah; Vol. 5 Al-Ahqaf–An-Nas","Select the volume covering the Surah. Read it alongside the Sher Ali translation and footnotes."),
"Surah-by-Surah Themes" to Lesson("Essence of the Holy Qur’an — Malik Ghulam Farid","Surah entries beginning with Al-Fatihah","Choose a Surah, read its thematic entry, and compare it with the Qur’anic text."),
"Qur’anic Guidance by Subject" to Lesson("Message of the Holy Qur’an — Syed Tanwir Mujtaba","Indexed headings A–Z; subject index p. 592","Find a subject in the index, then read the referenced verses in their Surah context."),
"Sermons and Scholarly Commentary" to Lesson("The Light of the Holy Qur’an (Nurul-Qur’an) Numbers I & II — Hadrat Mirza Ghulam Ahmad","English translation of Numbers I and II","Keep the original authorship and translation attribution visible. Distinguish commentary from Qur’anic translation."))

private val moreLessons=mapOf(
"Tarteel-ul-Qur’an Qaida" to Lesson("Recite the Qur’an Properly: Qaida — Hafiz Burhan Muhammad Khan","Contents: Arabic alphabet; short and long vowels; compound letters; vowel marks; joining letters; prolongation; tanwin; tashdid; merging; stopping; Qur’anic practice","A step-by-step Qaida sequence. Practise the alphabet, vowel marks, joining and prolongation in the order set out by the book."),
"Talim-ul-Qur’an: Recitation and Translation" to Lesson("Talim-ul-Qur’an — Dr. Karimullah Zirvi","Contents: Qur’an structure and compilation; recitation etiquette; isti‘adhah and Bismillah; sajdah; alphabet; Tajwid; vowels; makharij; stop signs; grammar; split-word translation; vocabulary; prayers","This self-study book covers correct recitation and translation. Its contents progress from Qur’an structure and recitation etiquette to Tajwid, Arabic grammar, split-word translation and Qur’anic vocabulary."),
"Difficult Qur’anic Words" to Lesson("Meaning of the Difficult Words of the Holy Qur’an — Bashir Ahmad Qamar; English translation by Tahir Mahmood Ahmad","Urdu and English word meanings with Qur’anic references","Use this companion reference to investigate difficult Qur’anic words, then return to the verse and its surrounding context."),
"Tajweed Rules Reference" to Lesson("Tajweed Rules of the Qur’an — supplied reference volumes","Scanned reference PDFs; OCR and page-level verification still required","These scanned references are catalogued for further lesson extraction. Do not treat this placeholder as a completed lesson until its pages have been transcribed and checked."))

private val addedLessons=mapOf(
"Pronunciation and Fluency" to Lesson("Qaida Tartil-ul-Qur’an — Alislam Digital Library","Lessons 1, 2, 11 and 15B","Follow the book’s sequence for letter recognition, compound forms, vowel marks and pronunciation refinement. Complete its revision exercises before moving on."),
"Qur’anic Script and Letter Forms" to Lesson("Introduction to Qur’anic Script — Syed Barakat Ahmad","Lessons 1–18 begin on pp. 5–70; later lessons continue through the book","Study the Arabic letters in the book’s order. Its sequence introduces consonants, vowel signs, sukun, doubled letters, diphthongs, nunnation, non-connecting letters, hamzah and waw. Practise identifying letters in their different positions before reading connected words."),
"Arabic Grammar: Foundations" to Lesson("Ajrumiyyah: Arabic Language Instruction — translation by Abu Amina Afdhal","Contents pp. 7–40: types of speech, inflection, grammatical cases and verbs","Begin with the text’s classification of speech, then study inflection and the signs used to identify grammatical cases. This is a grammar orientation, not a complete Arabic course."),
"Qā‘idah Yassarnal-Qur’an: 40 Lessons" to Lesson("Qā‘idah Yassarnal-Qur’an — Hadrat Pir Manzoor Muhammad; 2025 English edition","40 lessons; 112 pages","Follow the printed lesson order. The early lessons introduce letter recognition and sounds; later lessons develop reading through vowel marks, connected letters, lengthening, shaddah, tanwin and practice passages. Use the source book for the exact examples and exercises."),
"Stopping Signs and Qur’anic Divisions" to Lesson("Qaida Tartil-ul-Qur’an — Alislam Digital Library","Lessons 30 and 34; ways of stoppage, waqf, waqfah, saktah and punctuation signs","Learn to recognise the stopping signs shown in the source, then study its explanation of sajdah markings and Qur’anic divisions. Follow the printed examples rather than assuming all marks carry the same instruction."),
"Makharij and Sifaat of Letters" to Lesson("Qaida Tartil-ul-Qur’an — Alislam Digital Library","Makharij pp. 15–19; Huruf ‘ul Muqatta‘at p. 20; Sifaat al-Huroof pp. 24–25","The source introduces general points of articulation, then letters associated with the lips, tongue and throat. Study its diagrams while listening to a qualified reciter; text alone cannot teach exact pronunciation."),
"Ghunnah" to Lesson("Qaida Tartil-ul-Qur’an — Alislam Digital Library","Ghunnah p. 26 and its practice material","The source locates the nasal sound at the nasal passage and explains its duration in the recitation rules presented there. Practise with the book’s examples and a qualified reciter."),
"Nun Sakin and Tanween" to Lesson("Qaida Tartil-ul-Qur’an — Alislam Digital Library","Lessons 18–21 and 25–26: tanwin, clarity and suppression of nunation, collective practice and merging","Follow the Qaida’s own sequence and terminology. Practise each example before moving to the collective exercises."),
"Meem Sakin, Qalqalah, Laam and Raa" to Lesson("Qaida Tartil-ul-Qur’an — Alislam Digital Library","Meem Sakin p. 41; Qalqalah p. 43; Laam p. 45; Raa p. 46","Study each rule separately in the source’s order. Compare the written rule with its printed examples and practise aloud with a teacher or reliable recitation recording.")
)
private val historicalLessons=mapOf(
"Compilation and Arrangement of the Qur’an" to Lesson("Introduction to the Study of the Holy Qur’an — Hazrat Mirza Bashir-ud-Din Mahmud Ahmad","The Compilation of the Qur’an, p. 259; Arrangement of Chapters and Verses, p. 269","Read the author’s account of compilation and arrangement in sequence. Keep its historical and theological framing intact; distinguish it from external academic reconstructions."),
"Life of the Holy Prophet" to Lesson("Introduction to the Study of the Holy Qur’an — Hazrat Mirza Bashir-ud-Din Mahmud Ahmad","The Holy Prophet—A Life Sketch, p. 98 onwards","Follow the source’s account of Arabia before the mission, first revelation, early call, migration, events in Madinah, return to Makkah and the Prophet’s character. Retain the source’s Ahmadiyya perspective and attribution."),
"Qur’anic Prophecies and Teachings" to Lesson("Introduction to the Study of the Holy Qur’an — Hazrat Mirza Bashir-ud-Din Mahmud Ahmad","Some Prophecies of the Qur’an, p. 271; Characteristics of Quranic Teachings, p. 276","Read these sections in order and note the Qur’anic references cited by the author. Present the discussion as the author’s interpretation, not as a replacement for the Qur’anic text."),
"Study a Surah by Its Themes" to Lesson("Essence of the Holy Qur’an — Malik Ghulam Farid","Surah-by-Surah entries; Al-Fatihah begins p. 1","Read a Surah, then consult its thematic entry. Record the main themes and references and compare them with the verses and Sher Ali translation. This is a thematic guide, not a verse-by-verse translation."),
"Study the Qur’an by Subject" to Lesson("Message of the Holy Qur’an — compiled and edited by Syed Tanwir Mujtaba","Alphabetical headings A–Z; subject index p. 592","Use the headings and index to locate verses. Read each cited verse in its Surah context and compare related passages before drawing a conclusion. An index is a finding aid, not a complete commentary."),
"Five-Volume Commentary: How to Use It" to Lesson("The Holy Qur’an with English Translation and Commentary — Five Volume Commentary","Five volumes; consult the volume covering the Surah and its verse references","Read the Arabic text and translation first, then consult commentary and footnotes. Keep verse references visible. This is an Ahmadiyya interpretive source, distinct from the Arabic Qur’anic text."),
"Light of the Holy Qur’an" to Lesson("The Light of the Holy Qur’an (Nurul-Qur’an), Numbers I and II — Hazrat Mirza Ghulam Ahmad","Supplied English translation; follow original section and page references","Treat this as commentary and religious exposition, not as a Qur’an translation. Preserve author and translator attribution, and compare quotations with the Sher Ali edition.")
)
private val categories=linkedMapOf(
 "Arabic Language" to listOf("Qur’anic Arabic Vocabulary","Difficult Qur’anic Words","Qur’anic Script and Letter Forms","Arabic Grammar: Foundations","Arabic Letters — Part 1","Arabic Letters — Part 2","Arabic Letters — Part 3","Arabic Letters — Part 4","Letter Forms — Beginning","Letter Forms — Middle","Letter Forms — End","Arabic Vowels 1 — Short Vowels","Arabic Vowels 2 — Tanwin","Sukun","Shadda","Long Vowels (Madd)","Joining Letters — Part 1","Joining Letters — Part 2","Arabic Transliteration","Reading Qur’anic Words","Arabic Roots: The Three Radical Letters","Arabic Verb Forms and Pronouns","Arabic Prepositions and the Genitive Case","Using the Dictionary of the Holy Qur’an"),
 "Qur’an Reading" to listOf("Qā‘idah Yassarnal-Qur’an","Qā‘idah Yassarnal-Qur’an: 40 Lessons","Tarteel-ul-Qur’an Qaida","Talim-ul-Qur’an: Recitation and Translation","Stopping Signs and Waqf","Pronunciation and Fluency","Nun Sakin and Tanween","Tajweed Rules Reference","Rules of Tajweed 1","Rules of Tajweed 2","Tanwin: The Three Double-Vowel Marks","Recognising Silent Letters in Qur’anic Words","Qur’anic Recitation Through Arabic Syllables"),
 "History" to listOf("Life of the Holy Prophet","Compilation and Arrangement of the Qur’an","Compilation and Preservation of the Qur’an","Arrangement of Surahs and Verses","Qur’anic Prophecies and Teachings"),
 "Qur’an Study and Understanding" to listOf("Five-Volume Tafsir and Commentary","Five-Volume Commentary: How to Use It","Surah-by-Surah Themes","Study a Surah by Its Themes","Qur’anic Guidance by Subject","Study the Qur’an by Subject","Light of the Holy Qur’an","Sermons and Scholarly Commentary","The Purpose of Studying the Qur’an","The Qur’an and Earlier Scriptures","Qur’anic Guidance in Public and Social Life","Reading a Surah Summary","Al-Fatihah: Names and Central Themes","Al-Fatihah: An Introduction to the Qur’an","Bismillah: Beginning in the Name of Allah","The Qur’an’s Claim and Its Proofs","How the Five Volume Commentary Explains a Verse","Al-e-‘Imran 3:134–136 — Restraining Anger and Repentance","Message of the Holy Qur’an: Justice and Fair Dealing","Tracing Qur’anic Themes with the Commentary Index","Surah Maryam: The Opening Letters and Its Theme"),
 "Hadith and Sunnah" to listOf("Hadith and Sunnah — Introduction","Hadith Collections and References","Sahih al-Bukhari — English Edition","Gardens of the Righteous","How to Study a Hadith"),
 "Daily Islamic Practice" to listOf("Salat — The Muslim Prayer","Duas and Daily Prayers","Prayer Times and Qibla — Study Guide","Hijri Calendar — Study Guide"))

class MainActivity:ComponentActivity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);window.statusBarColor=android.graphics.Color.rgb(16,45,99);setContent { MaterialTheme(colorScheme=lightColorScheme(primary=blue,secondary=navy,background=Color(0xFFF6F8FC),surface=Color.White)){QuranApp()} }}
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun QuranApp(){
 val ctx=LocalContext.current
 val prefs=remember{ctx.getSharedPreferences("quran_local",0)}
 var tab by remember{mutableIntStateOf(0)}
 var edition by remember{mutableStateOf<Edition?>(null)}
 var detail by remember{mutableStateOf<String?>(null)}
 var setting by remember{mutableStateOf<String?>(null)}
 var searchOpen by remember{mutableStateOf(false)}
 var language by remember{mutableStateOf(prefs.getString("language","English")?:"English")}
 var note by remember{mutableStateOf(prefs.getString("note","")?:"")}
 var saved by remember{mutableStateOf(prefs.getStringSet("saved",emptySet())?.toSet()?:emptySet())}
 var lastPage by remember(edition?.asset){mutableIntStateOf(prefs.getInt("lastPage_${edition?.asset ?: "default"}",0))}
 var readerTargetPage by remember{mutableIntStateOf(-1)}
 if(edition!=null){PdfReader(edition!!,lastPage,if(readerTargetPage>=0)readerTargetPage else null,{p->lastPage=p;prefs.edit().putInt("lastPage_${edition?.asset ?: "default"}",p).apply()},{edition=null;readerTargetPage=-1});return}
 if(setting!=null){SettingPage(setting!!,language,{language=it;prefs.edit().putString("language",it).apply()},{setting=it},{setting=null});return}
 if(detail!=null){TopicPage(detail!!,{detail=null},{saved=saved+it;prefs.edit().putStringSet("saved",saved).apply()});return}
 if(searchOpen){
  var query by remember{mutableStateOf("")}
  val index=categories.flatMap{(section,topics)->topics.map{ "$section · $it" }}+saved.map{"Saved Topics · $it"}+listOf("Notes")
  val matches=if(query.isBlank()) emptyList() else index.filter{it.contains(query,true)}
  AlertDialog(onDismissRequest={searchOpen=false},title={Text("Search")},text={Column(Modifier.heightIn(max=380.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){
   OutlinedTextField(value=query,onValueChange={query=it},modifier=Modifier.fillMaxWidth(),singleLine=true,label={Text("Search topics and saved items")})
   if(query.isNotBlank()&&matches.isEmpty())Text("No matching topic or saved item.",color=Color.Gray)
   matches.forEach{item->TextButton(onClick={searchOpen=false;detail=item.substringAfter(" · ")}){Text(item,Modifier.fillMaxWidth())}}
   Text("Full-text Qur’an and lesson search will be enabled when the verified text index is integrated.",fontSize=12.sp,color=Color.Gray)
  }},confirmButton={TextButton(onClick={searchOpen=false}){Text("Close")}})
 }
 Scaffold(topBar={TopAppBar(title={Text("THE HOLY QUR’AN",fontWeight=FontWeight.Bold,color=navy,letterSpacing=1.sp)},actions={if(tab==0)IconButton(onClick={searchOpen=true}){Icon(Icons.Default.Search,"Search",tint=navy)};IconButton(onClick={setting="Settings"}){Icon(Icons.Default.Settings,"Settings",tint=navy)}})},
 bottomBar={NavigationBar(containerColor=Color.White){listOf("Home","Quran","Recitation","Learning","Library").forEachIndexed{i,n->NavigationBarItem(selected=tab==i,onClick={tab=i},icon={Icon(listOf(Icons.Default.Home,Icons.Default.MenuBook,Icons.Default.Headphones,Icons.Default.School,Icons.Default.CollectionsBookmark)[i],n)},label={Text(n)})}}}
 ){pad->Column(Modifier.fillMaxSize().padding(pad).verticalScroll(rememberScrollState()).padding(horizontal=18.dp,vertical=14.dp),verticalArrangement=Arrangement.spacedBy(14.dp)){
 when(tab){
 0->{val verse=dailyVerses[(LocalDate.now().dayOfYear-1)%dailyVerses.size];Text("Assalamu Alaikum",fontSize=14.sp,color=Color.Gray);Text("The Holy Qur’an",fontSize=29.sp,fontWeight=FontWeight.Bold,color=navy)
 Card(colors=CardDefaults.cardColors(containerColor=navy),shape=RoundedCornerShape(20.dp),modifier=Modifier.fillMaxWidth()){Column(Modifier.padding(20.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){Text("Continue Reading",color=Color.White,fontSize=18.sp,fontWeight=FontWeight.SemiBold);Text("Resume your offline Qur’an reading.",color=Color.White.copy(alpha=.8f));Button(onClick={edition=editions[0]},colors=ButtonDefaults.buttonColors(containerColor=Color.White,contentColor=navy)){Text("Open English edition")}}}
 Card(Modifier.fillMaxWidth(),shape=RoundedCornerShape(18.dp),colors=CardDefaults.cardColors(containerColor=Color(0xFFF0F4FB))){Column(Modifier.padding(18.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){Text("Daily Qur’an Verse",fontSize=16.sp,fontWeight=FontWeight.SemiBold,color=navy);Text(verse.arabic,fontSize=25.sp,color=navy,textAlign=TextAlign.End,modifier=Modifier.fillMaxWidth());Text(verse.translation,fontSize=15.sp,color=Color.DarkGray);Text("${verse.reference} · Maulawi Sher Ali",fontSize=12.sp,color=Color.Gray)}};SectionTitle("Available editions");editions.forEach{EditionCard(it){edition=it}};SectionTitle("Your study");Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){QuickCard("Learning"){tab=3};QuickCard("Recitation"){tab=2};QuickCard("Library"){tab=4}}}
 1->{SectionTitle("Qur’an");QuranBrowse{page->readerTargetPage=page;edition=editions[0]};Spacer(Modifier.height(12.dp));SectionTitle("Available editions");editions.forEach{EditionCard(it){readerTargetPage=-1;edition=it}}}
 2->{RecitationPage(prefs)}
 3->{SectionTitle("Learning");categories.forEach{(name,topics)->Card(Modifier.fillMaxWidth(),shape=RoundedCornerShape(16.dp)){Column(Modifier.padding(16.dp)){Text(name,fontWeight=FontWeight.SemiBold,fontSize=17.sp,color=navy);Spacer(Modifier.height(8.dp));if(name=="Quran Reading"){Button(onClick={edition=editions[0]},colors=ButtonDefaults.buttonColors(containerColor=navy)){Text("Open Qur’an Reader")};Spacer(Modifier.height(8.dp));AssessmentRecorder(prefs)};topics.forEach{t->TextButton(onClick={detail=t}){Text(t,Modifier.fillMaxWidth())}}}}}}
 4->{SectionTitle("Library");SectionTitle("Saved Topics");if(saved.isEmpty())Text("No saved topics yet.",color=Color.Gray)else saved.sorted().forEach{TextButton(onClick={detail=it}){Text(it)}}
 SectionTitle("Notes");OutlinedTextField(value=note,onValueChange={note=it;prefs.edit().putString("note",it).apply()},modifier=Modifier.fillMaxWidth().heightIn(min=130.dp),label={Text("Personal notes")},placeholder={Text("Write and keep notes on this device…")})
 SectionTitle("Source Books");Text("The source register lists the books used to prepare the study guides. The three Qur’an reading editions are packaged as full PDFs; other works are attributed references, not bundled full-text books in this build.",fontSize=12.sp,color=Color.Gray);sourceBooks.forEach{b->Card(Modifier.fillMaxWidth()){Column(Modifier.padding(12.dp)){Text(b.title,fontWeight=FontWeight.SemiBold,color=navy);Text("${b.pages} pages · ${b.status}",fontSize=12.sp,color=Color.Gray)}}};SectionTitle("Online references researched");Text("Official Alislam digital resources and reference catalogues checked during this build. The app remains offline; this list records sources, not live links or a claim that every online book has been copied into the app.",fontSize=12.sp,color=Color.Gray);onlineReferences.forEach{ref->Card(Modifier.fillMaxWidth()){Text(ref,Modifier.padding(12.dp),fontSize=13.sp,color=navy)}}
 SectionTitle("Downloads");Text("No additional audio or study downloads are installed.",color=Color.Gray)}
 }
 }}
}
@Composable private fun QuranBrowse(openPage:(Int)->Unit){
 var selected by remember{mutableIntStateOf(0)}
 Column(verticalArrangement=Arrangement.spacedBy(8.dp)){
  TabRow(selectedTabIndex=selected){Tab(selected==0,{selected=0},text={Text("Surah")});Tab(selected==1,{selected=1},text={Text("Juz")})}
  if(selected==0) surahs.forEach{entry->Card(onClick={openPage(entry.printedPage+16)},modifier=Modifier.fillMaxWidth(),shape=RoundedCornerShape(12.dp)){Row(Modifier.padding(horizontal=14.dp,vertical=11.dp),verticalAlignment=Alignment.CenterVertically){Text(entry.number.toString().padStart(3,'0'),color=blue,fontWeight=FontWeight.Bold,modifier=Modifier.width(42.dp));Column(Modifier.weight(1f)){Text(entry.name,fontWeight=FontWeight.Medium,color=navy);Text("Surah ${entry.number}",fontSize=11.sp,color=Color.Gray)};Text("p. ${entry.printedPage}",fontSize=12.sp,color=Color.Gray)}}}
  else juzPages.forEachIndexed{index,page->Card(onClick={openPage(page+16)},modifier=Modifier.fillMaxWidth(),shape=RoundedCornerShape(12.dp)){Row(Modifier.padding(15.dp),verticalAlignment=Alignment.CenterVertically){Text("Juz ${index+1}",fontWeight=FontWeight.SemiBold,color=navy,modifier=Modifier.weight(1f));Text("Page $page",fontSize=12.sp,color=Color.Gray)}}}
 }
}
@Composable private fun SectionTitle(t:String){Text(t,fontSize=21.sp,fontWeight=FontWeight.Bold,color=navy)}
@Composable private fun EditionCard(e:Edition,click:()->Unit){Card(onClick=click,modifier=Modifier.fillMaxWidth(),shape=RoundedCornerShape(15.dp)){Column(Modifier.padding(17.dp)){Text(e.title,fontWeight=FontWeight.SemiBold,color=navy,fontSize=16.sp);Spacer(Modifier.height(4.dp));Text(e.detail,fontSize=12.sp,color=Color.Gray);Text("Open offline edition  →",fontSize=12.sp,color=blue,modifier=Modifier.padding(top=8.dp))}}}
@Composable private fun QuickCard(t:String,click:()->Unit){Card(onClick=click,modifier=Modifier.width(104.dp),shape=RoundedCornerShape(14.dp)){Box(Modifier.padding(vertical=20.dp).fillMaxWidth(),contentAlignment=Alignment.Center){Text(t,color=navy,fontWeight=FontWeight.SemiBold)}}}
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun SettingPage(title:String,language:String,setLanguage:(String)->Unit,openSetting:(String)->Unit,back:()->Unit){
 Scaffold(topBar={TopAppBar(title={Text(title)},navigationIcon={IconButton(onClick=back){Icon(Icons.Default.ArrowBack,"Back")}})}){p->Column(Modifier.fillMaxSize().padding(p).verticalScroll(rememberScrollState()).padding(18.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
 if(title=="Settings"){listOf("Personalisation" to listOf("Appearance","App Language"),"Reading & Recitation" to listOf("Quran Display","Recitation Settings"),"Learning" to listOf("Learning Settings"),"Notifications" to listOf("Notifications"),"App Information" to listOf("Privacy and Security","Help and Support","About")).forEach{(group,items)->Column(verticalArrangement=Arrangement.spacedBy(7.dp)){Text(group,fontWeight=FontWeight.Bold,color=navy,fontSize=15.sp);items.forEach{item->Card(onClick={openSetting(item)},modifier=Modifier.fillMaxWidth()){Text(item,Modifier.padding(16.dp),fontWeight=FontWeight.Medium)}}}}}
 else when(title){
 "App Language"->{Text("Choose the app language");listOf("English","Asante Twi").forEach{Row(verticalAlignment=Alignment.CenterVertically){RadioButton(selected=language==it,onClick={setLanguage(it)});Text(it)}}}
 "Privacy and Security"->Text("Internet access is used only for Qur’an recitation streaming. Qur’an editions, learning content, notes, reading position and assessment recordings remain on this device. No accounts, analytics or telemetry are included; personal study data is not uploaded.")
 "About"->Text("THE HOLY QUR’AN\nQur’an editions and learning content are stored on this device. Recitation audio streams when an internet connection is available.")
 "Appearance"->Text("Royal blue theme is active.")
 "Quran Display"->Text("The selected edition is displayed from the included offline PDF.")
 "Recitation Settings"->Text("Recitation audio is streamed from the selected Alislam sources. An internet connection is required for streaming; Qur’an text and study content remain available offline.")
 "Learning Settings"->Text("Learning includes source-attributed study guides prepared from verified Alislam publications. Full source books are not bundled unless explicitly marked as included in the Library.")
 "Notifications"->Text("No notification service is enabled.")
 "Backup and Restore"->Text("Notes and saved topics are stored locally. Export and restore are not available yet.")
 "Help and Support"->Text("THE HOLY QUR’AN — offline Qur’an reading and learning, with online recitation streaming.")
 else->Text("These preferences are stored locally on this device.")
 }
 }}
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun TopicPage(title:String,back:()->Unit,save:(String)->Unit){
 val lesson=lessons[title] ?: moreLessons[title] ?: addedLessons[title] ?: historicalLessons[title] ?: LearningCatalog.lessons[title]
 Scaffold(topBar={TopAppBar(title={Text(title,maxLines=1)},navigationIcon={IconButton(onClick=back){Icon(Icons.Default.ArrowBack,"Back")}})}){p->Column(Modifier.fillMaxSize().padding(p).verticalScroll(rememberScrollState()).padding(20.dp),verticalArrangement=Arrangement.spacedBy(14.dp)){
 Text(title,fontSize=23.sp,fontWeight=FontWeight.Bold,color=navy)
 if(lesson==null) Text("This topic is not yet mapped to a verified source.",color=Color.Gray) else {
 Text("SOURCE",fontSize=11.sp,fontWeight=FontWeight.Bold,color=blue)
 Text(lesson.source,fontWeight=FontWeight.SemiBold,color=navy)
 Text(lesson.reference,fontSize=12.sp,color=Color.Gray)
 HorizontalDivider()
 Text("Study guide",fontWeight=FontWeight.Bold,color=navy,fontSize=18.sp)
 Text(lesson.guide,fontSize=15.sp,lineHeight=22.sp)
 Text("Source note: This is an orientation to the cited book. Consult the original source for its full explanations and examples.",fontSize=12.sp,color=Color.Gray)
 }
 OutlinedButton(onClick={save(title)}){Icon(Icons.Default.BookmarkAdd,null);Text(" Save topic")}
 }}
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun PdfReader(doc:Edition,lastPage:Int,initialPage:Int?,savePage:(Int)->Unit,back:()->Unit){
 val ctx=LocalContext.current
 var count by remember(doc){mutableIntStateOf(0)}
 var error by remember(doc){mutableStateOf<String?>(null)}
 val startPage=(initialPage ?: lastPage).coerceAtLeast(0)
 val listState= rememberLazyListState(initialFirstVisibleItemIndex=startPage)
 LaunchedEffect(doc){
  try {
   count=withContext(Dispatchers.IO){
    val f=File(ctx.cacheDir,doc.asset.substringAfterLast('/'))
    if(!f.exists())ctx.assets.open(doc.asset).use{a->f.outputStream().use{a.copyTo(it)}}
    PdfRenderer(ParcelFileDescriptor.open(f,ParcelFileDescriptor.MODE_READ_ONLY)).use{it.pageCount}
   }
  }catch(e:Exception){error=e.message ?: "Unable to open this offline edition."}
 }
 LaunchedEffect(doc,count,listState){
  snapshotFlow{listState.firstVisibleItemIndex}.collect{visiblePage->if(count>0)savePage(visiblePage)}
 }
 Scaffold(topBar={TopAppBar(title={Text(doc.title,maxLines=1)},navigationIcon={IconButton(onClick=back){Icon(Icons.Default.ArrowBack,"Back")}})}){padding->
  if(count>0){
   LazyColumn(
    state=listState,
    modifier=Modifier.fillMaxSize().padding(padding),
    contentPadding=PaddingValues(bottom=18.dp),
    verticalArrangement=Arrangement.spacedBy(8.dp)
   ){
    items(count){index->PdfPage(doc=doc,pageIndex=index)}
   }
  }else Box(Modifier.fillMaxSize().padding(padding),contentAlignment=Alignment.Center){Text(error ?: "Opening offline edition…",color=if(error==null)Color.Gray else MaterialTheme.colorScheme.error)}
 }
}

@Composable private fun PdfPage(doc:Edition,pageIndex:Int){
 val ctx=LocalContext.current
 var bitmap by remember(doc,pageIndex){mutableStateOf<Bitmap?>(null)}
 var zoom by remember(doc,pageIndex){mutableFloatStateOf(1f)}
 var pan by remember(doc,pageIndex){mutableStateOf(Offset.Zero)}
 LaunchedEffect(doc,pageIndex){
  bitmap=withContext(Dispatchers.IO){
   val file=File(ctx.cacheDir,doc.asset.substringAfterLast('/'))
   if(!file.exists())ctx.assets.open(doc.asset).use{input->file.outputStream().use{input.copyTo(it)}}
   PdfRenderer(ParcelFileDescriptor.open(file,ParcelFileDescriptor.MODE_READ_ONLY)).use{renderer->
    if(pageIndex !in 0 until renderer.pageCount) null else renderer.openPage(pageIndex).use{page->
     val width=1200
     val height=(width.toFloat()*page.height/page.width).toInt().coerceAtLeast(1)
     Bitmap.createBitmap(width,height,Bitmap.Config.ARGB_8888).also{page.render(it,null,null,PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)}
    }
   }
  }
 }
 if(bitmap!=null){
  Image(
   bitmap!!.asImageBitmap(),null,
   Modifier.fillMaxWidth()
    .pointerInput(doc,pageIndex){detectTransformGestures{_,gesturePan,gestureZoom,_->
     zoom=(zoom*gestureZoom).coerceIn(1f,4f)
     pan=if(zoom==1f)Offset.Zero else pan+gesturePan
    }}
    .graphicsLayer(scaleX=zoom,scaleY=zoom,translationX=pan.x,translationY=pan.y),
   contentScale=androidx.compose.ui.layout.ContentScale.FillWidth
  )
 }else Box(Modifier.fillMaxWidth().height(240.dp),contentAlignment=Alignment.Center){CircularProgressIndicator()}
}

private data class InstalledTrack(val id:String,val reciter:String,val title:String,val uri:String)

private data class StreamingTrack(val title:String,val url:String)

@Composable private fun RecitationPage(prefs:SharedPreferences){
 val ctx=LocalContext.current
 var selected by remember{mutableStateOf(prefs.getString("reciter",reciterNames.first())?:reciterNames.first())}
 var search by remember{mutableStateOf("")}
 var tracks by remember{mutableStateOf(emptyList<StreamingTrack>())}
 var selectedTrack by remember{mutableStateOf<StreamingTrack?>(null)}
 var player by remember{mutableStateOf<MediaPlayer?>(null)}
 var loading by remember{mutableStateOf(false)}
 var playing by remember{mutableStateOf(false)}
 var duration by remember{mutableIntStateOf(0)}
 var position by remember{mutableIntStateOf(0)}
 var error by remember{mutableStateOf<String?>(null)}
 var menu by remember{mutableStateOf(false)}
 LaunchedEffect(Unit){
  runCatching{
   val json=ctx.assets.open("recitation/qari_tracks.json").bufferedReader().use{it.readText()}
   val arr=JSONArray(json)
   tracks=(0 until arr.length()).map{idx->val row=arr.getJSONObject(idx);StreamingTrack(row.getString("title"),row.getString("url"))}
  }.onFailure{error="The Alislam audio catalogue could not be loaded."}
 }
 DisposableEffect(player){onDispose{runCatching{player?.release()}}}
 LaunchedEffect(player,playing){
  while(player!=null&&playing){
   position=runCatching{player?.currentPosition?:0}.getOrDefault(position)
   delay(500)
  }
 }
 LaunchedEffect(selected){
  if(selected!="Qari Muhammad Ashiq"){
   runCatching{player?.release()};player=null;selectedTrack=null;playing=false;loading=false;duration=0;position=0;error=null
  }
 }
 fun startTrack(track:StreamingTrack){
  runCatching{player?.release()}
  selectedTrack=track;loading=true;playing=false;duration=0;position=0;error=null
  val mp=MediaPlayer()
  player=mp
  mp.setAudioAttributes(AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA).setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).build())
  mp.setOnPreparedListener{prepared->duration=prepared.duration;position=0;loading=false;prepared.start();playing=true}
  mp.setOnCompletionListener{playing=false;position=duration}
  mp.setOnErrorListener{_,_,_->loading=false;playing=false;error="This audio stream could not be played. Check your connection and try again.";true}
  runCatching{mp.setDataSource(track.url);mp.prepareAsync()}.onFailure{loading=false;error="Unable to connect to the Alislam audio stream.";runCatching{mp.release()};player=null}
 }
 fun formatTime(ms:Int):String{val total=(ms/1000).coerceAtLeast(0);return "%02d:%02d".format(total/60,total%60)}
 val filteredTracks=remember(tracks,search){if(search.isBlank())tracks else tracks.filter{it.title.contains(search,true)}}
 Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
  Text("Recitation",fontSize=25.sp,fontWeight=FontWeight.Bold,color=navy)
  Text("Stream official Al Islam Audio recitations. Internet is required; audio is not downloaded.",fontSize=13.sp,color=Color.Gray)
  Box{
   OutlinedButton(onClick={menu=true},modifier=Modifier.fillMaxWidth()){
    Text(selected,Modifier.weight(1f),textAlign=TextAlign.Start);Icon(Icons.Default.ExpandMore,"Choose reciter")
   }
   DropdownMenu(expanded=menu,onDismissRequest={menu=false}){
    reciterNames.forEach{name->DropdownMenuItem(text={Text(name)},onClick={selected=name;menu=false;prefs.edit().putString("reciter",name).apply()})}
   }
  }
  if(selected=="Maulana Feroz Alam"||selected=="Aiman Almaliki"){
   val playlist=if(selected=="Maulana Feroz Alam")"https://w.soundcloud.com/player/?url=https%3A%2F%2Fsoundcloud.com%2Falislam%2Fsets%2Fholy-quran&auto_play=false&hide_related=true&show_comments=false&show_user=true&show_reposts=false&visual=true" else "https://w.soundcloud.com/player/?url=https%3A%2F%2Fsoundcloud.com%2Falislam%2Fsets%2Fquran&auto_play=false&hide_related=true&show_comments=false&show_user=true&show_reposts=false&visual=true"
   val webView=remember(selected){WebView(ctx).apply{
    settings.javaScriptEnabled=true;settings.domStorageEnabled=true;settings.mediaPlaybackRequiresUserGesture=false;settings.cacheMode=WebSettings.LOAD_NO_CACHE
    clearCache(true);webViewClient=WebViewClient();loadUrl(playlist)
   }}
   DisposableEffect(webView){onDispose{runCatching{webView.stopLoading();webView.destroy()}}}
   Card(Modifier.fillMaxWidth(),shape=RoundedCornerShape(16.dp)){
    Column(Modifier.padding(12.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){
     Text(if(selected=="Maulana Feroz Alam")"English translation · 30 parts" else "Recitation only · 30 parts",fontWeight=FontWeight.SemiBold,color=navy)
     AndroidView(factory={webView},modifier=Modifier.fillMaxWidth().height(430.dp))
     Text("Official Al Islam Audio playlist · SoundCloud",fontSize=11.sp,color=Color.Gray)
    }
   }
  }else{
   Text("Qari Muhammad Ashiq",fontWeight=FontWeight.SemiBold,color=navy,fontSize=17.sp)
   Text("English audio · Alislam Digital Library · ${tracks.size} chapter and Ruku tracks",fontSize=12.sp,color=Color.Gray)
   OutlinedTextField(value=search,onValueChange={search=it},modifier=Modifier.fillMaxWidth(),singleLine=true,label={Text("Search Surah or Ruku")},leadingIcon={Icon(Icons.Default.Search,"Search")})
   if(selectedTrack!=null){
    Card(Modifier.fillMaxWidth(),shape=RoundedCornerShape(16.dp),colors=CardDefaults.cardColors(containerColor=Color(0xFFF0F4FB))){
     Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){
      Text("NOW PLAYING",fontSize=10.sp,fontWeight=FontWeight.Bold,color=blue)
      Text(selectedTrack!!.title,fontWeight=FontWeight.SemiBold,color=navy)
      Slider(value=position.coerceIn(0,maxOf(duration,1)).toFloat(),onValueChange={v->position=v.toInt();runCatching{player?.seekTo(position)}},valueRange=0f..maxOf(duration,1).toFloat(),enabled=duration>0)
      Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){Text(formatTime(position),fontSize=11.sp,color=Color.Gray);Text(formatTime(duration),fontSize=11.sp,color=Color.Gray)}
      Row(horizontalArrangement=Arrangement.spacedBy(10.dp),verticalAlignment=Alignment.CenterVertically){
       Button(onClick={if(loading){}else if(playing){runCatching{player?.pause()};playing=false}else if(player!=null&&duration>0){runCatching{player?.start()};playing=true}else selectedTrack?.let{startTrack(it)}},enabled=!loading){Icon(if(playing)Icons.Default.Pause else Icons.Default.PlayArrow,null);Text(if(loading)"Loading…" else if(playing)"Pause" else "Play")}
       Text("Alislam MP3 stream",fontSize=11.sp,color=Color.Gray)
      }
      if(error!=null)Text(error!!,color=MaterialTheme.colorScheme.error,fontSize=12.sp)
     }
    }
   }
   Text("${filteredTracks.size} tracks",fontSize=12.sp,color=Color.Gray)
   LazyColumn(Modifier.fillMaxWidth().height(430.dp),verticalArrangement=Arrangement.spacedBy(4.dp)){
    items(filteredTracks,key={it.url}){track->
     TextButton(onClick={startTrack(track)},modifier=Modifier.fillMaxWidth()){
      Column(Modifier.fillMaxWidth()){
       Text(track.title,color=if(selectedTrack?.url==track.url)blue else navy,fontWeight=if(selectedTrack?.url==track.url)FontWeight.Bold else FontWeight.Normal)
       if(selectedTrack?.url==track.url)Text(if(playing)"Playing" else if(loading)"Loading" else "Selected",fontSize=10.sp,color=blue)
      }
     }
    }
   }
   if(error!=null&&selectedTrack==null)Text(error!!,color=MaterialTheme.colorScheme.error,fontSize=12.sp)
  }
 }
}

@Composable private fun AssessmentRecorder(prefs:SharedPreferences){
 val ctx=LocalContext.current
 var recorder by remember{mutableStateOf<MediaRecorder?>(null)}
 var reviewPlayer by remember{mutableStateOf<MediaPlayer?>(null)}
 var recording by remember{mutableStateOf(false)}
 var path by remember{mutableStateOf(prefs.getString("assessment_last_file",null))}
 var notes by remember{mutableStateOf(prefs.getString("assessment_notes","")?: "")}
 var error by remember{mutableStateOf<String?>(null)}
 val reviewCriteria=listOf(
  "Recognise Arabic letters and their sounds" to "Qā‘idah Yassarnal-Qur’an, p. 6",
  "Read tanwin marks with their n-sound" to "Qā‘idah Yassarnal-Qur’an, p. 41",
  "Observe the silent-letter examples" to "Qā‘idah Yassarnal-Qur’an, p. 45",
  "Maintain correct Arabic syllables and accent" to "Qaida Tartil-ul-Qur’an, p. 2"
 )
 var reviewChecks by remember{mutableStateOf(reviewCriteria.indices.map{prefs.getBoolean("assessment_check_$it",false)})}
 val begin:()->Unit={
  val file=File(ctx.filesDir,"quran_recitation_"+System.currentTimeMillis()+".m4a")
  val r=if(Build.VERSION.SDK_INT>=31)MediaRecorder(ctx) else MediaRecorder()
  try{
   r.setAudioSource(MediaRecorder.AudioSource.MIC)
   r.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
   r.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
   r.setOutputFile(file.absolutePath)
   r.prepare();r.start();recorder=r;path=file.absolutePath;recording=true;error=null;reviewChecks=List(reviewCriteria.size){false};prefs.edit().apply{reviewCriteria.indices.forEach{putBoolean("assessment_check_$it",false)}}.apply()
  }catch(e:Exception){r.release();error=e.message?: "Recording could not start."}
 }
 val permission=rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()){granted->if(granted)begin() else error="Microphone permission is needed to record a recitation."}
 DisposableEffect(Unit){onDispose{if(recording)runCatching{recorder?.stop()};recorder?.release();reviewPlayer?.release()}}
 Card(Modifier.fillMaxWidth(),shape=RoundedCornerShape(16.dp)){
  Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(9.dp)){
   Text("Qur’an Reading Assessment",fontWeight=FontWeight.SemiBold,color=navy,fontSize=16.sp)
   Text("Record a recitation and review it on this device. The recording is stored locally and is not uploaded.",fontSize=12.sp,color=Color.Gray)
   Row(horizontalArrangement=Arrangement.spacedBy(8.dp)){
    Button(onClick={if(recording){runCatching{recorder?.stop()};recorder?.release();recorder=null;recording=false;path?.let{prefs.edit().putString("assessment_last_file",it).apply()}}else{if(ctx.checkSelfPermission(Manifest.permission.RECORD_AUDIO)==android.content.pm.PackageManager.PERMISSION_GRANTED)begin() else permission.launch(Manifest.permission.RECORD_AUDIO)}},colors=ButtonDefaults.buttonColors(containerColor=if(recording)Color(0xFF9D2424)else navy)){Text(if(recording)"Stop recording" else "Start recording")}
    if(!recording&&path!=null) OutlinedButton(onClick={runCatching{reviewPlayer?.release();reviewPlayer=MediaPlayer().apply{setDataSource(path);setOnCompletionListener{it.release();reviewPlayer=null};prepare();start()}}.onFailure{error=it.message}}){Text("Play review")}
   }
   if(recording)Text("Recording in progress",color=Color(0xFF9D2424),fontWeight=FontWeight.SemiBold)
   if(path!=null)Text("A local recording is saved for review.",fontSize=12.sp,color=Color.Gray)
   Text("Manual review checklist",fontWeight=FontWeight.SemiBold,color=navy,fontSize=14.sp)
   Text("Use these source-based checks while replaying your recording. Mark an item only after you have reviewed it.",fontSize=12.sp,color=Color.Gray)
   reviewCriteria.forEachIndexed{index,item->
    Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(6.dp)){
     Checkbox(checked=reviewChecks[index],onCheckedChange={checked->
      reviewChecks=reviewChecks.toMutableList().also{it[index]=checked}
      prefs.edit().putBoolean("assessment_check_$index",checked).apply()
     },colors=CheckboxDefaults.colors(checkedColor=navy))
     Column(Modifier.weight(1f)){
      Text(item.first,fontSize=13.sp,color=Color(0xFF202633))
      Text(item.second,fontSize=10.sp,color=Color.Gray)
     }
    }
   }
   OutlinedTextField(value=notes,onValueChange={notes=it;prefs.edit().putString("assessment_notes",it).apply()},modifier=Modifier.fillMaxWidth(),label={Text("Review notes")},placeholder={Text("Write corrections or feedback after listening…")},minLines=2)
   Text("Automatic live mistake detection and red word-highlighting are not yet available offline. This checklist supports manual review only; it does not detect errors or assign a score. Ask a qualified teacher to confirm articulation and Tajweed.",fontSize=12.sp,color=Color(0xFF9D2424))
   if(error!=null)Text(error!!,fontSize=12.sp,color=MaterialTheme.colorScheme.error)
  }
 }
}
