package com.harit.stockmatesembako.data

import androidx.room.withTransaction
import kotlinx.coroutines.flow.Flow

class BarangMasukRepository(
    private val database: AppDatabase
) {

    private val barangMasukDao = database.barangMasukDao()
    private val barangDao = database.barangDao()

    val allBarangMasuk: Flow<List<BarangMasuk>> =
        barangMasukDao.getAllBarangMasuk()

    suspend fun simpanBarangMasuk(barangMasuk: BarangMasuk) {
        database.withTransaction {
            barangMasukDao.insertBarangMasuk(barangMasuk)

            barangDao.tambahStok(
                barangId = barangMasuk.barangId,
                jumlah = barangMasuk.jumlah
            )
        }
    }
}
