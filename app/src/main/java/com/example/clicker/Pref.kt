package com.example.clicker

import android.content.Context


class Pref(context: Context) {
    private var sharedPref = context.getSharedPreferences(AppKeys.KEY_R, Context.MODE_PRIVATE)


    fun savePref (num: Int){
        sharedPref.edit().putInt(AppKeys.KEY_M, num).apply()
    }
    fun getPref(): Int {
        return sharedPref.getInt(AppKeys.KEY_M, 0)
    }
}