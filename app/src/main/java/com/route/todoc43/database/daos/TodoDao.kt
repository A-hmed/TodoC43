package com.route.todoc43.database.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.route.todoc43.database.entities.Task

@Dao
interface TaskDao {

    @Insert
    fun addTask(todo: Task)

    @Delete
    fun deleteTask(task: Task)

    @Update
    fun updateTask(task: Task)

    @Query("select * from Task")
    fun getAllTask(): List<Task>

    @Query("select * from Task where date = :filterDate")
    fun getTasksByDate(filterDate: Long): List<Task>
}