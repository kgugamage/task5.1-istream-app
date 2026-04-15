package com.example.istream

import android.content.Context
import org.json.JSONArray

object PlaylistStorage {
    private const val PREF_NAME = "playlist_pref"
    private const val KEY_URLS = "video_urls"

    fun saveUrl(context: Context, url: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val current = getUrls(context).toMutableList()
        current.add(url)

        val jsonArray = JSONArray()
        current.forEach { jsonArray.put(it) }

        prefs.edit().putString(KEY_URLS, jsonArray.toString()).apply()
    }

    fun getUrls(context: Context): List<String> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_URLS, "[]") ?: "[]"
        val array = JSONArray(json)
        val urls = mutableListOf<String>()

        for (i in 0 until array.length()) {
            urls.add(array.getString(i))
        }

        return urls
    }
}
