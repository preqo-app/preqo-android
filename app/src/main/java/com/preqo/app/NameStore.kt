package com.preqo.app

import android.content.Context

/** Keeps the student's name on the phone. */
class NameStore(context: Context) {
    private val prefs = context.getSharedPreferences("preqo", Context.MODE_PRIVATE)

    fun load(): String = prefs.getString("name", "").orEmpty()

    fun save(name: String) {
        prefs.edit().putString("name", name).apply()
    }
}
