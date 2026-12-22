package com.harit.stockmatesembako.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "barang")
data class Barang(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nama: String,

    val kategori: String,

    val satuan: String,

    val stok: Double,

    val stokMinimum: Double,

    val hargaJual: Long,

    val fotoUri: String? = null
)