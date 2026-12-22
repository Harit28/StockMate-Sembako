package com.harit.stockmatesembako.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BarangDao {

    // Menampilkan semua barang
    @Query("SELECT * FROM barang ORDER BY nama ASC")
    fun getAllBarang(): Flow<List<Barang>>

    // Menampilkan satu barang berdasarkan ID
    @Query("SELECT * FROM barang WHERE id = :id")
    suspend fun getBarangById(id: Int): Barang?

    // Menambahkan barang baru
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBarang(barang: Barang)

    // Mengubah data barang
    @Update
    suspend fun updateBarang(barang: Barang)

    // Menghapus barang
    @Delete
    suspend fun deleteBarang(barang: Barang)

    // Menghitung jumlah seluruh barang
    @Query("SELECT COUNT(*) FROM barang")
    fun getTotalBarang(): Flow<Int>

    //Update stok
    @Query("UPDATE barang SET stok = stok + :jumlah WHERE id = :barangId")
    suspend fun tambahStok(barangId: Int, jumlah: Double)

    @Query("""UPDATE barang SET stok = stok - :jumlah WHERE id = :barangId AND stok >= :jumlah
""")
    suspend fun kurangiStok(barangId: Int, jumlah: Double): Int
}