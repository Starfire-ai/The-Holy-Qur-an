package org.theholyquran.audiolibrary

import android.content.ContentProvider
import android.content.ContentValues
import android.database.Cursor
import android.database.MatrixCursor
import android.net.Uri
import android.content.res.AssetFileDescriptor
import org.json.JSONArray

class AudioLibraryProvider : ContentProvider() {
    companion object {
        const val AUTHORITY = "org.theholyquran.audiolibrary"
        val BASE_URI: Uri = Uri.parse("content://$AUTHORITY")
        const val COL_ID = "_id"
        const val COL_RECITER = "reciter"
        const val COL_TITLE = "title"
        const val COL_URI = "uri"
        var tracks = listOf<Track>()
    }
    data class Track(val id: String, val reciter: String, val title: String, val asset: String)
    override fun onCreate(): Boolean {
        tracks = runCatching {
            val json = context!!.assets.open("audio/catalog.json").bufferedReader().use { it.readText() }
            val array = JSONArray(json)
            (0 until array.length()).map { i ->
                val item = array.getJSONObject(i)
                Track(item.getString("id"), item.getString("reciter"), item.getString("title"), item.getString("asset"))
            }
        }.getOrDefault(emptyList())
        return true
    }
    override fun getType(uri: Uri): String {
        if (uri.lastPathSegment == "tracks") return "vnd.android.cursor.dir/vnd.theholyquran.track"
        val id = uri.lastPathSegment ?: return "application/octet-stream"
        ֻǱ˞