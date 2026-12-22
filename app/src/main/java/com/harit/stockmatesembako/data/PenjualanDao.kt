
package com.harit.stockmatesembako.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PenjualanDao {

    @Query("SELECT * FROM penjualan ORDER BY id DESC")
    fun getAllPenjualan(): Flow<List<Penjualan>>

    @Insert
    suspend fun insertPenjualan(penjualan: Penjualan)
}
