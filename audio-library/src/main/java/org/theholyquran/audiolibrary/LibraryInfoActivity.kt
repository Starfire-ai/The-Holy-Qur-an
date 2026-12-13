package org.theholyquran.audiolibrary
import android.app.Activity
import android.os.Bundle
import android.widget.TextView
class LibraryInfoActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContentView(TextView(this).apply { text = "THE HOLY QUR’AN Audio Library\n\nThis companion component supplies locally installed recitations to THE HOLY QUR’AN app. Recordings appear automatically in the app’s Recitation section. No streaming or network access is used."; textSize = 18f; setPadding(32,48,32,32) }) }
}
