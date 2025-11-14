package com.envy.koperasi.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.envy.koperasi.data.local.dao.UserDao
import com.envy.koperasi.data.local.entity.UserEntity

@Database(
    entities = [UserEntity::class],
    version = 1,
    exportSchema = false
)
abstract class KoperasiDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
