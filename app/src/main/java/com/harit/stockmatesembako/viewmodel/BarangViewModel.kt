package com.harit.stockmatesembako.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.harit.stockmatesembako.data.AppDatabase
import com.harit.stockmatesembako.data.Barang
import com.harit.stockmatesembako.data.BarangRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import com.harit.stockmatesembako.data.BarangMasuk
import com.harit.stockmatesembako.data.BarangMasukRepository
import com.harit.stockmatesembako.data.Penjualan
import com.harit.stockmatesembako.data.PenjualanRepository

class BarangViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository: BarangRepository
    private lateinit var barangMasukRepository: BarangMasukRepository
    private lateinit var penjualanRepository: PenjualanRepository

    val allBarangMasuk: StateFlow<List<BarangMasuk>>

    val allPenjualan: StateFlow<List<Penjualan>>

    // Daftar barang dari database
    val allBarang: StateFlow<List<Barang>>

    // Jumlah seluruh barang
    val totalBarang: StateFlow<Int>

    init {
        val database = AppDatabase.getDatabase(application)

        val barangDao = database.barangDao()
        repository = BarangRepository(barangDao)

        barangMasukRepository = BarangMasukRepository(database)


        allBarangMasuk = barangMasukRepository.allBarangMasuk.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        allBarang = repository.allBarang.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

        totalBarang = repository.totalBarang.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

        penjualanRepository = PenjualanRepository(database)

        allPenjualan = penjualanRepository.allPenjualan.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    // Menambahkan barang
    fun insertBarang(barang: Barang) {
        viewModelScope.launch {
            repository.insertBarang(barang)

        }
    }

    // Mengubah barang
    fun updateBarang(barang: Barang) {
        viewModelScope.launch {
            repository.updateBarang(barang)
        }
    }

    // Menghapus barang
    fun deleteBarang(barang: Barang) {
        viewModelScope.launch {
            repository.deleteBarang(barang)
        }
    }

    fun simpanBarangMasuk(barangMasuk: BarangMasuk) {
        viewModelScope.launch {
            barangMasukRepository.simpanBarangMasuk(barangMasuk)
        }
    }

    fun simpanPenjualan(
        penjualan: Penjualan,
        onResult: (Boolean) -> Unit
    ) {
        viewModelScope.launch {
            val berhasil = penjualanRepository.simpanPenjualan(penjualan)
            onResult(berhasil)
        }
    }

    // Mengambil barang berdasarkan ID
    suspend fun getBarangById(id: Int): Barang? {
        return repository.getBarangById(id)
    }

}