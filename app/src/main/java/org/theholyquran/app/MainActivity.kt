package org.theholyquran.app
import android.graphics.Bitmap
import android.graphics.pdf.PdfRenderer
import android.os.Bundle
import android.os.ParcelFileDescriptor
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.ui.unit.*
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
private val navy=Color(0xFF102D63)
private val blue=Color(0xFF1746A2)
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

private data class Lesson(val source:String,val reference:String,val guide:String)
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
 "Alislam Multimedia — Tilawat Holy Qur’an audio/video archive"
)
private val sourceBooks=listOf(
 SourceBook("Dictionary of the Holy Qur’an",880,"Text extracted; verification pending"),SourceBook("English Qaida: Tarteel-ul-Qur’an",128,"Scanned; OCR required"),SourceBook("Essence of Islam, Volume I",543,"Text extracted; distinct from Essence of the Holy Qur’an"),SourceBook("Essence of the Holy Qur’an",190,"Text extracted; verification pending"),
 SourceBook("Five-Volume Commentary, Volume 1",817,"Text extracted; verification pending"),SourceBook("Five-Volume Commentary, Volume 2",782,"Text extracted; verification pending"),SourceBook("Five-Volume Commentary, Volume 3",729,"Text extracted; verification pending"),SourceBook("Five-Volume Commentary, Volume 4",999,"Text extracted; verification pending"),SourceBook("Five-Volume Commentary, Volume 5",718,"Text extracted; verification pending"),
 SourceBook("Holy Qur’an Arabic — Arabic Only",608,"Packaged offline · Yassarnal Qur’an style · Alislam Digital Library copy verified byte-for-byte against supplied PDF"),SourceBook("Holy Qur’an Asante",749,"PDF recovered; indexing pending"),SourceBook("Holy Qur’an English",1028,"PDF recovered; indexing pending"),SourceBook("Holy Qur’an English by Muhammad Zafrulla Khan",732,"Alternative translation; not selected Sher Ali edition"),
 SourceBook("Introduction to the Study of the Holy Qur’an",346,"Text extracted; verification pending"),SourceBook("Introduction to Qur’anic Script",178,"Academic source; indexing pending"),SourceBook("The Light of the Holy Qur’an (Nurul-Qur’an) I & II",208,"Text extracted; verification pending"),SourceBook("Message of the Holy Qur’an",622,"Text extracted; verification pending"),SourceBook("Q Read: Understanding Tajweed, Book 2",52,"Text extracted; verification pending"),SourceBook("Split-Word Urdu-English Qur’an",363,"PDF recovered; indexing pending"),SourceBook("Tajweed Rules of the Qur’an Kareema",317,"Reference extraction requires verification"),SourceBook("Tajweed Rules of the Qur’an, Part 3",131,"Reference extraction requires verification"),SourceBook("Talim-ul-Qur’an",278,"Scanned; OCR required"),SourceBook("Qā‘idah Yassarnal-Qur’an, English 2025",112,"Text extracted; verification pending"),SourceBook("Ajrumiyyah: Arabic Language Instruction",37,"Text extracted; verification pending"))
private val lessons=mapOf(
"Qur’anic Arabic Vocabulary" to Lesson("Dictionary of the Holy Qur’an — Malik Ghulam Farid","Alphabetical entries; Qur’anic references and explanations","Look up the headword or root, compare its explanation with cited verses, and read each verse in context."),
"Arabic Grammar: Foundations" to Lesson("Towards Instruction of Arabic by Adherence to the Ajrumiyyah — Abu Amina Afdhal","Types of Speech; Inflection; Nominative; Accusative; Genitive; Jussive; Verbs","Follow the source sequence from types of speech to inflection, grammatical cases and verbs."),
"Qā‘idah Yassarnal-Qur’an" to Lesson("Qā‘idah Yassarnal-Qur’an — Hadrat Pir Manzoor Muhammad","2025 English edition","Work through the Qa‘idah in order and practise each printed example."),
"Stopping Signs and Qur’anic Divisions" to Lesson("Q Read: Understanding Tajweed, Book 2","pp. 3–14","Study Arabic numbers, stopping signs, sajdah of tilawat, Qur’anic divisions and the sample page."),
"Makharij, Sifaat and Ghunnah" to Lesson("Q Read: Understanding Tajweed, Book 2","pp. 15–27","Study lip, tongue and throat makharij, letter qualities (sifaat) and ghunnah using the source examples."),
"Noon Sakin and Tanween" to Lesson("Q Read: Understanding Tajweed, Book 2","pp. 28–40","Study idghaam, idh-haar, iqlab/qalb and ikhfa separately, then complete the source exercises."),
"Five-Volume Tafsir and Commentary" to Lesson("The Holy Qur’an with English Translation and Commentary","Vol. 1 Al-Fatihah–Al-Baqarah; Vol. 2 Al-e-‘Imran–At-Taubah; Vol. 3 Yunus–Al-Kahf; Vol. 4 Maryam–Al-Jathiyah; Vol. 5 Al-Ahqaf–An-Nas","Select the volume covering the Surah. Read it alongside the Sher Ali translation and footnotes."),
"Surah-by-Surah Themes" to Lesson("Essence of the Holy Qur’an — Malik Ghulam Farid","Surah entries beginning with Al-Fatihah","Choose a Surah, read its thematic entry, and compare it with the Qur’anic text."),
"Qur’anic Guidance by Subject" to Lesson("Message of the Holy Qur’an — Syed Tanwir Mujtaba","Indexed headings A–Z; subject index p. 592","Find a subject in the index, then read the referenced verses in their Surah context."),
"Sermons and Scholarly Commentary" to Lesson("The Light of the Holy Qur’an (Nurul-Qur’an) Numbers I & II — Hadrat Mirza Ghulam Ahmad","English translation of Numbers I and II","Keep the original authorship and translation attribution visible. Distinguish commentary from Qur’anic translation."))

private val moreLessons=mapOf(
"Tarteel-ul-Qur’an Qaida" to Lesson("Recite the Qur’an Properly: Qaida — Hafiz Burhan Muhammad Khan","Contents: Arabic alphabet; short and long vowels; compound letters; vowel marks; joining letters; prolongation; tanwin; tashdid; merging; stopping; Qur’anic practice","A step-by-step Qaida sequence. Practise the alphabet, vowel marks, joining and prolongation in the order set out by the book."),
"Talim-ul-Qur’an: Recitation and Translation" to Lesson("Talim-ul-Qur’an — Dr. Karimullah Zirvi","Contents: Qur’an structure and compilation; recitation etiquette; isti‘adhah and Bismillah; sajdah; alphabet; Tajwid; vowels; makharij; stop signs; grammar; split-word translation; vocabulary; prayers","This self-study book covers correct recitation and translation. Its contents progress from Qur’an structure and recitation etiquette to Tajwid, Arabic grammar, split-word translation and Qur’anic vocabulary."),
"Difficult Qur’anic Words" to Lesson("Meaning of the Difficult Words of the Holy Qur’an — Bashir Ahmad Qamar; English translation by Tahir Mahmood Ahmad","Urdu and English word meanings with Qur’anic references","Use this companion reference to investigate difficult Qur’anic words, then return to the verse and its surrounding context."),
"Tajweed Rules Reference" to Lesson("Tajweed Rules of the Qur’an — supplied reference volumes","Scanned reference PDFs; OCR and page-level verification still required","These scanned references are catalogued for further lesson extraction. Do not treat this placeholder as a completed lesson until its pages have been transcribed and checked."))

private val categories=linkedMapOf("Arabic Language" to listOf("Qur’anic Arabic Vocabulary","Difficult Qur’anic Words","Arabic Grammar: Foundations"),"Qur’an Reading" to listOf("Qā‘idah Yassarnal-Qur’an","Tarteel-ul-Qur’an Qaida","Talim-ul-Qur’an: Recitation and Translation","Stopping Signs and Qur’anic Divisions","Makharij, Sifaat and Ghunnah","Noon Sakin and Tanween","Tajweed Rules Reference"),"History" to listOf("Background and Historical Context"),"Qur’an Study and Understanding" to listOf("Five-Volume Tafsir and Commentary","Surah-by-Surah Themes","Qur’anic Guidance by Subject","Sermons and Scholarly Commentary"))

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
 0->{Text("Assalamu Alaikum",fontSize=14.sp,color=Color.Gray);Text("The Holy Qur’an",fontSize=29.sp,fontWeight=FontWeight.Bold,color=navy)
 Card(colors=CardDefaults.cardColors(containerColor=navy),shape=RoundedCornerShape(20.dp),modifier=Modifier.fillMaxWidth()){Column(Modifier.padding(20.dp),verticalArrangement=Arrangement.spacedBy(10.dp)){Text("Continue Reading",color=Color.White,fontSize=18.sp,fontWeight=FontWeight.SemiBold);Text("Resume your offline Qur’an reading.",color=Color.White.copy(alpha=.8f));Button(onClick={edition=editions[0]},colors=ButtonDefaults.buttonColors(containerColor=Color.White,contentColor=navy)){Text("Open English edition")}}}
 SectionTitle("Available editions");editions.forEach{EditionCard(it){edition=it}};SectionTitle("Your study");Row(horizontalArrangement=Arrangement.spacedBy(10.dp)){QuickCard("Learning"){tab=3};QuickCard("Recitation"){tab=2};QuickCard("Library"){tab=4}}}
 1->{SectionTitle("Qur’an");QuranBrowse{page->readerTargetPage=page;edition=editions[0]};Spacer(Modifier.height(12.dp));SectionTitle("Available editions");editions.forEach{EditionCard(it){readerTargetPage=-1;edition=it}}}
 2->{SectionTitle("Recitation");Text("Recitation audio and listening features are scheduled for a later update.",color=Color.Gray);Spacer(Modifier.height(8.dp));Text("No audio is downloaded, streamed or played in this version.",fontSize=13.sp,color=Color.Gray)}
 3->{SectionTitle("Learning");categories.forEach{(name,topics)->Card(Modifier.fillMaxWidth(),shape=RoundedCornerShape(16.dp)){Column(Modifier.padding(16.dp)){Text(name,fontWeight=FontWeight.SemiBold,fontSize=17.sp,color=navy);Spacer(Modifier.height(8.dp));if(name=="Quran Reading"){Button(onClick={edition=editions[0]},colors=ButtonDefaults.buttonColors(containerColor=navy)){Text("Open Qur’an Reader")};Spacer(Modifier.height(4.dp))};topics.forEach{t->TextButton(onClick={detail=t}){Text(t,Modifier.fillMaxWidth())}}}}}}
 4->{SectionTitle("Library");SectionTitle("Saved Topics");if(saved.isEmpty())Text("No saved topics yet.",color=Color.Gray)else saved.sorted().forEach{TextButton(onClick={detail=it}){Text(it)}}
 SectionTitle("Notes");OutlinedTextField(value=note,onValueChange={note=it;prefs.edit().putString("note",it).apply()},modifier=Modifier.fillMaxWidth().heightIn(min=130.dp),label={Text("Personal notes")},placeholder={Text("Write and keep notes on this device…")})
 SectionTitle("Source Books");Text("24 PDFs recovered from your supplied archives. Status below distinguishes packaged books from text awaiting OCR or verification.",fontSize=12.sp,color=Color.Gray);sourceBooks.forEach{b->Card(Modifier.fillMaxWidth()){Column(Modifier.padding(12.dp)){Text(b.title,fontWeight=FontWeight.SemiBold,color=navy);Text("${b.pages} pages · ${b.status}",fontSize=12.sp,color=Color.Gray)}}};SectionTitle("Online references researched");Text("Official Alislam digital resources and reference catalogues checked during this build. The app remains offline; this list records sources, not live links or a claim that every online book has been copied into the app.",fontSize=12.sp,color=Color.Gray);onlineReferences.forEach{ref->Card(Modifier.fillMaxWidth()){Text(ref,Modifier.padding(12.dp),fontSize=13.sp,color=navy)}}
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
 if(title=="Settings"){listOf("Appearance","App Language","Quran Display","Recitation Settings","Learning Settings","Notifications","Privacy and Security","Backup and Restore","Help and Support","About").forEach{Card(onClick={openSetting(it)} ,modifier=Modifier.fillMaxWidth()){Text(it,Modifier.padding(18.dp),fontWeight=FontWeight.Medium)}}}
 else when(title){
 "App Language"->{Text("Choose the app language");listOf("English","Asante Twi").forEach{Row(verticalAlignment=Alignment.CenterVertically){RadioButton(selected=language==it,onClick={setLanguage(it)});Text(it)}}}
 "Privacy and Security"->Text("This application does not request internet access. Your notes and saved topics remain on this device.")
 "About"->Text("THE HOLY QUR’AN\nOffline Qur’an reading edition.")
 "Appearance"->Text("Royal blue theme is active.")
 "Quran Display"->Text("The selected edition is displayed from the included offline PDF.")
 "Recitation Settings"->Text("Recitation audio and playback controls will be added in a later update.")
 "Learning Settings"->Text("Learning lessons are included only when their source material has been verified and packaged.")
 "Notifications"->Text("No notification service is enabled.")
 "Backup and Restore"->Text("Notes and saved topics are stored locally. Export and restore are not available yet.")
 "Help and Support"->Text("THE HOLY QUR’AN — offline edition.")
 else->Text("These preferences are stored locally on this device.")
 }
 }}
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable private fun TopicPage(title:String,back:()->Unit,save:(String)->Unit){
 val lesson=lessons[title] ?: moreLessons[title]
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
