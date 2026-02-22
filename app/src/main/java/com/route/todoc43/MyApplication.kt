package com.route.todoc43

import android.app.Application
import androidx.room.Room
import com.route.todoc43.database.MyDatabase

class MyApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        MyDatabase.createDatabase(this)
    }
}