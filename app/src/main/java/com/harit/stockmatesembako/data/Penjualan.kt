
package com.harit.stockmatesembako.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "penjualan")
data class Penjualan(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val barangId: Int,
    val namaBarang: String,
    val jumlah: Double,
    val hargaJual: Long,
    val totalHarga: Long,
    val tanggal: String
)
