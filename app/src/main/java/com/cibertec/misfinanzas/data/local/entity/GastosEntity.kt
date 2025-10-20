package com.cibertec.misfinanzas.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.sql.Date

@Entity(tableName = "gastos")
data class GastosEntity (

    @PrimaryKey(autoGenerate = true)
    val id : Int = 0,
    val monto : Double,
    val descripcion : String,
    val fecha : Date,
    val categoriaEntity: CategoriaEntity

)