
package com.harit.stockmatesembako.data

import androidx.room.withTransaction
import kotlinx.coroutines.flow.Flow

class PenjualanRepository(
    private val database: AppDatabase
) {

    private val penjualanDao = database.penjualanDao()
    private val barangDao = database.barangDao()

    val allPenjualan: Flow<List<Penjualan>> =
        penjualanDao.getAllPenjualan()

    suspend fun simpanPenjualan(penjualan: Penjualan): Boolean {
        return database.withTransaction {

            val stokBerhasilDikurangi = barangDao.kurangiStok(
                barangId = penjualan.barangId,
                jumlah = penjualan.jumlah
            )

            if (stokBerhasilDikurangi == 0) {
                return@withTransaction false
            }

            penjualanDao.insertPenjualan(penjualan)

            true
        }
    }
}
