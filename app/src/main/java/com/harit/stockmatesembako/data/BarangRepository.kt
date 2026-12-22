package com.harit.stockmatesembako.data

import kotlinx.coroutines.flow.Flow

class BarangRepository(
    private val barangDao: BarangDao
) {

    // Mengambil seluruh data barang
    val allBarang: Flow<List<Barang>> =
        barangDao.getAllBarang()

    // Mengambil jumlah seluruh barang
    val totalBarang: Flow<Int> =
        barangDao.getTotalBarang()

    // Menambahkan barang
    suspend fun insertBarang(barang: Barang) {
        barangDao.insertBarang(barang)
    }

    // Mengubah barang
    suspend fun updateBarang(barang: Barang) {
        barangDao.updateBarang(barang)
    }

    // Menghapus barang
    suspend fun deleteBarang(barang: Barang) {
        barangDao.deleteBarang(barang)
    }

    // Mengambil barang berdasarkan ID
    suspend fun getBarangById(id: Int): Barang? {
        return barangDao.getBarangById(id)
    }
}