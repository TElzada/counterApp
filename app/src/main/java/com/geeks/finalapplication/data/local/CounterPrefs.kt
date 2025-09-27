package com.geeks.finalapplication.data.local

import android.content.Context
import android.content.SharedPreferences

class CounterPrefs(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences("counter_prefs", Context.MODE_PRIVATE)

    fun saveCounter(value: Int) {
        prefs.edit().putInt("counter_value", value).apply()
    }

    fun getCounter(): Int {
        return prefs.getInt("counter_value", 0)
    }
}