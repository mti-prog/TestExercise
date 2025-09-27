package com.geeks.testexercise

import android.content.Context
import android.content.SharedPreferences

class SharedPreferences(context: Context)  {
    private val pref: SharedPreferences = context.getSharedPreferences(Keys.PREF, Context.MODE_PRIVATE)

    fun editCounter(result: Int){
        pref.edit().putInt(Keys.COUNTER, result).apply()
    }

    fun saveCounter(): Int{
        return pref.getInt(Keys.COUNTER, 0)

    }

}