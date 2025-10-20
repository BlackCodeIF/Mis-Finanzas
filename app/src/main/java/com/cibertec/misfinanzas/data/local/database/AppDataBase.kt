package com.cibertec.misfinanzas.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.cibertec.misfinanzas.data.local.dao.GastosDao
import com.cibertec.misfinanzas.data.local.entity.GastosEntity

@Database(
    entities = [
        GastosEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDataBase: RoomDatabase(){
    //DAos
    abstract fun GastosDao(): GastosDao

    companion object
}