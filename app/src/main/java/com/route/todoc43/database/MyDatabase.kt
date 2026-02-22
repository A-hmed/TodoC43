package com.route.todoc43.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.route.todoc43.database.daos.TaskDao
import com.route.todoc43.database.entities.Task

@Database(entities = [Task::class], version = 1)
abstract class MyDatabase : RoomDatabase() {
    companion object {
        private var myDataBase: MyDatabase? = null

        fun createDatabase(context: Context) {
            myDataBase = Room.databaseBuilder(context, MyDatabase::class.java, "todo-db")
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build()
        }

        fun getDataBase(): MyDatabase {
            return myDataBase!!;
        }
    }

    abstract fun getTodoDao(): TaskDao
}
