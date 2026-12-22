
package com.harit.stockmatesembako.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.harit.stockmatesembako.data.Barang
import com.harit.stockmatesembako.data.Penjualan
import com.harit.stockmatesembako.viewmodel.BarangViewModel
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.roundToLong

private val Green = Color(0xFF176B45)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransaksiPenjualanScreen(
    viewModel: BarangViewModel,
    onKembali: () -> Unit,
    onRiwayat: () -> Unit
) {
    val daftarBarang by viewModel.allBarang.collectAsStateWithLifecycle()

    var barangDipilih by remember {
        mutableStateOf<Barang?>(null)
    }

    var jumlah by remember { mutableStateOf("") }
    var dropdownTerbuka by remember { mutableStateOf(false) }
    var sedangMenyimpan by remember { mutableStateOf(false) }
    var pesanDialog by remember { mutableStateOf<String?>(null) }
    var transaksiBerhasil by remember { mutableStateOf(false) }

    val tanggal = remember {
        SimpleDateFormat("dd-MM-yyyy", Locale("id", "ID"))
            .format(Date())
    }

    val formatRupiah = remember {
        NumberFormat.getCurrencyInstance(Locale("id", "ID")).apply {
            maximumFractionDigits = 0
            minimumFractionDigits = 0
        }
    }

    val jumlahValid = jumlah.toDoubleOrNull()

    val totalHarga = if (
        jumlahValid != null && barangDipilih != null
    ) {
        (jumlahValid * barangDipilih!!.hargaJual).roundToLong()
    } else {
        0L
    }

    val formValid = barangDipilih != null &&
            jumlahValid != null &&
            jumlahValid > 0 &&
            jumlahValid <= (barangDipilih?.stok ?: 0.0) &&
            !sedangMenyimpan

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        TextButton(onClick = onKembali) {
            Text("← Kembali", color = Green)
        }

        Text(
            text = "Transaksi Penjualan",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold

        )
        TextButton(
            onClick = onRiwayat
        ) {
            Text(
                text = "Lihat Riwayat Penjualan →",
                color = Green
            )
        }

        Text(
            text = "Catat barang yang terjual.",
            style = MaterialTheme.typography.bodyMedium
        )

        Text("Pilih Barang")

        ExposedDropdownMenuBox(
            expanded = dropdownTerbuka,
            onExpandedChange = {
                dropdownTerbuka = !dropdownTerbuka
            }
        ) {
            OutlinedTextField(
                value = barangDipilih?.nama ?: "",
                onValueChange = {},
                readOnly = true,
                label = { Text("Nama Barang") },
                placeholder = { Text("Pilih barang") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = dropdownTerbuka
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable)
            )

            ExposedDropdownMenu(
                expanded = dropdownTerbuka,
                onDismissRequest = {
                    dropdownTerbuka = false
                }
            ) {
                daftarBarang.forEach { barang ->
                    DropdownMenuItem(
                        text = { Text(barang.nama) },
                        onClick = {
                            barangDipilih = barang
                            jumlah = ""
                            dropdownTerbuka = false
                        }
                    )
                }
            }
        }

        barangDipilih?.let { barang ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFE9F5EE)
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Stok tersedia: ${barang.stok} ${barang.satuan}")
                    Text("Harga jual: ${formatRupiah.format(barang.hargaJual)}")
                }
            }
        }

        OutlinedTextField(
            value = jumlah,
            onValueChange = { jumlah = it },
            label = { Text("Jumlah Terjual") },
            placeholder = { Text("Contoh: 2") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        if (
            jumlahValid != null &&
            barangDipilih != null &&
            jumlahValid > barangDipilih!!.stok
        ) {
            Text(
                text = "Jumlah melebihi stok yang tersedia!",
                color = MaterialTheme.colorScheme.error
            )
        }

        OutlinedTextField(
            value = tanggal,
            onValueChange = {},
            readOnly = true,
            label = { Text("Tanggal Transaksi") },
            modifier = Modifier.fillMaxWidth()
        )

        HorizontalDivider()

        Text(
            text = "Total Penjualan",
            style = MaterialTheme.typography.titleMedium
        )

        Text(
            text = formatRupiah.format(totalHarga),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Green
        )

        Button(
            onClick = {
                val barang = barangDipilih
                val jumlahBarang = jumlah.toDoubleOrNull()

                if (
                    barang != null &&
                    jumlahBarang != null &&
                    jumlahBarang > 0 &&
                    jumlahBarang <= barang.stok
                ) {
                    sedangMenyimpan = true

                    viewModel.simpanPenjualan(
                        Penjualan(
                            barangId = barang.id,
                            namaBarang = barang.nama,
                            jumlah = jumlahBarang,
                            hargaJual = barang.hargaJual,
                            totalHarga = totalHarga,
                            tanggal = tanggal
                        )
                    ) { berhasil ->
                        sedangMenyimpan = false
                        transaksiBerhasil = berhasil

                        pesanDialog = if (berhasil) {
                            "Transaksi berhasil disimpan dan stok barang telah dikurangi."
                        } else {
                            "Stok barang tidak mencukupi. Silakan periksa kembali."
                        }
                    }
                }
            },
            enabled = formValid,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            if (sedangMenyimpan) {
                CircularProgressIndicator(
                    modifier = Modifier.size(22.dp),
                    color = Color.White
                )
            } else {
                Text("Simpan Transaksi")
            }
        }
    }

    if (pesanDialog != null) {
        AlertDialog(
            onDismissRequest = {
                if (!sedangMenyimpan) pesanDialog = null
            },
            title = {
                Text(
                    if (transaksiBerhasil) {
                        "Transaksi Berhasil"
                    } else {
                        "Transaksi Gagal"
                    }
                )
            },
            text = {
                Text(pesanDialog!!)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        pesanDialog = null

                        if (transaksiBerhasil) {
                            onKembali()
                        }
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}
