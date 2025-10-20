package com.cibertec.misfinanzas.data.local.dao

import android.R
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.cibertec.misfinanzas.data.local.entity.GastosEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GastosDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(gastos: GastosEntity):Long
    @Update
    suspend fun update(gastos: GastosEntity)
    @Delete
    suspend fun delete (gastos: GastosEntity)

    @Query("SELECT * FROM gastos ORDER BY fecha ASC")
    fun getAllGastos(): Flow<List<GastosEntity>>
    @Query("SELECT * FROM gastos ORDER BY id ASC")
    suspend fun getGastosById(id:Int): GastosEntity?
    fun getGastosByGrupo(grupo: String) : Flow<List<GastosEntity>>

}