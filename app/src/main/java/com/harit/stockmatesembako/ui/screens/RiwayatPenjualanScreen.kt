
package com.harit.stockmatesembako.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.harit.stockmatesembako.viewmodel.BarangViewModel
import java.text.NumberFormat
import java.util.Locale

private val Green = Color(0xFF176B45)
private val LightGreen = Color(0xFFE9F5EE)

@Composable
fun RiwayatPenjualanScreen(
    viewModel: BarangViewModel,
    onKembali: () -> Unit
) {
    val daftarPenjualan by viewModel.allPenjualan.collectAsStateWithLifecycle()

    val formatRupiah = NumberFormat.getCurrencyInstance(
        Locale("in", "ID")
    )

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                TextButton(onClick = onKembali) {
                    Text("← Kembali", color = Green)
                }

                Text(
                    text = "Riwayat Penjualan",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Daftar transaksi penjualan toko",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        }
    ) { paddingValues ->

        if (daftarPenjualan.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Belum ada riwayat penjualan",
                    color = Color.Gray
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    daftarPenjualan,
                    key = { it.id }
                ) { penjualan ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = LightGreen
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = penjualan.namaBarang,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "Jumlah: ${penjualan.jumlah}",
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Text(
                                text = "Harga satuan: ${
                                    formatRupiah.format(penjualan.hargaJual)
                                }",
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Text(
                                text = "Total: ${
                                    formatRupiah.format(penjualan.totalHarga)
                                }",
                                color = Green,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "Tanggal: ${penjualan.tanggal}",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}
