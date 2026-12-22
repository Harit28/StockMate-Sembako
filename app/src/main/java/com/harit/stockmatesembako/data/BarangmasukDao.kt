package com.harit.stockmatesembako.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BarangMasukDao {

    @Query("SELECT * FROM barang_masuk ORDER BY id DESC")
    fun getAllBarangMasuk(): Flow<List<BarangMasuk>>

    @Insert
    suspend fun insertBarangMasuk(barangMasuk: BarangMasuk)

    @Query("UPDATE barang SET stok = stok + :jumlah WHERE id = :barangId")
    suspend fun tambahStok(barangId: Int, jumlah: Double)
}