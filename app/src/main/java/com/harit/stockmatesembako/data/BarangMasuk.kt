package com.harit.stockmatesembako.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "barang_masuk")
data class BarangMasuk(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val barangId: Int,
    val namaBarang: String,
    val jumlah: Double,
    val tanggal: String,
    val keterangan: String = ""
)
