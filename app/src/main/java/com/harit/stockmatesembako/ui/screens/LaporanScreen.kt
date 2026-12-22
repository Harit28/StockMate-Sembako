
package com.harit.stockmatesembako.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.harit.stockmatesembako.viewmodel.BarangViewModel
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val LaporanGreen = Color(0xFF176B45)
private val LaporanLightGreen = Color(0xFFE9F5EE)

@Composable
fun LaporanScreen(
    viewModel: BarangViewModel,
    onKembali: () -> Unit
) {
    val daftarPenjualan by viewModel.allPenjualan.collectAsStateWithLifecycle()

    var periode by remember { mutableStateOf("Harian") }

    val hariIni = remember {
        SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date())
    }

    val bulanIni = remember {
        SimpleDateFormat("MM-yyyy", Locale.getDefault()).format(Date())
    }

    val formatBulan = SimpleDateFormat("MM-yyyy", Locale.getDefault())
    val formatRupiah = NumberFormat.getCurrencyInstance(Locale("in", "ID"))

    val transaksiTerpilih = daftarPenjualan.filter { transaksi ->
        if (periode == "Harian") {
            transaksi.tanggal == hariIni
        } else {
            try {
                formatBulan.format(
                    SimpleDateFormat(
                        "dd-MM-yyyy",
                        Locale.getDefault()
                    ).parse(transaksi.tanggal)!!
                ) == bulanIni
            } catch (e: Exception) {
                false
            }
        }
    }

    val totalOmzet = transaksiTerpilih.sumOf { it.totalHarga }
    val totalTransaksi = transaksiTerpilih.size
    val totalBarangTerjual = transaksiTerpilih.sumOf { it.jumlah }

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                TextButton(onClick = onKembali) {
                    Text("← Kembali", color = LaporanGreen)
                }

                Text(
                    text = "Laporan Penjualan",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Ringkasan hasil penjualan toko",
                    color = Color.Gray
                )
            }
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "Pilih Periode Laporan",
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                SingleChoiceSegmentedButtonRow(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    listOf("Harian", "Bulanan").forEachIndexed { index, pilihan ->
                        SegmentedButton(
                            selected = periode == pilihan,
                            onClick = { periode = pilihan },
                            shape = SegmentedButtonDefaults.itemShape(
                                index = index,
                                count = 2
                            )
                        ) {
                            Text(pilihan)
                        }
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = LaporanLightGreen
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = if (periode == "Harian") {
                                "Omzet Hari Ini"
                            } else {
                                "Omzet Bulan Ini"
                            },
                            color = LaporanGreen
                        )

                        Text(
                            text = formatRupiah.format(totalOmzet),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = LaporanGreen
                        )

                        HorizontalDivider()

                        Text("Jumlah transaksi: $totalTransaksi")
                        Text("Barang terjual: $totalBarangTerjual")
                    }
                }
            }

            item {
                Text(
                    text = "Rincian Transaksi",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            if (transaksiTerpilih.isEmpty()) {
                item {
                    Text(
                        text = "Belum ada transaksi pada periode ini.",
                        color = Color.Gray,
                        modifier = Modifier.padding(vertical = 16.dp)
                    )
                }
            } else {
                items(transaksiTerpilih, key = { it.id }) { transaksi ->
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Text(
                                text = transaksi.namaBarang,
                                fontWeight = FontWeight.Bold
                            )
                            Text("Jumlah: ${transaksi.jumlah}")
                            Text("Tanggal: ${transaksi.tanggal}")
                            Text(
                                text = formatRupiah.format(transaksi.totalHarga),
                                color = LaporanGreen,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
