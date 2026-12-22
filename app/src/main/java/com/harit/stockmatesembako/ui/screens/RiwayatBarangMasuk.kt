
package com.harit.stockmatesembako.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
fun RiwayatBarangMasukScreen(
    viewModel: BarangViewModel,
    onKembali: () -> Unit
) {
    val daftarRiwayat by viewModel.allBarangMasuk
        .collectAsStateWithLifecycle()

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
                    text = "Riwayat Barang Masuk",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Daftar catatan barang yang masuk ke toko",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        }
    ) { paddingValues ->

        if (daftarRiwayat.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Belum ada riwayat barang masuk",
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
                    items = daftarRiwayat,
                    key = { it.id }
                ) { riwayat ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = LightGreen
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = riwayat.namaBarang,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "+ ${riwayat.jumlah}",
                                color = Green,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "Tanggal: ${riwayat.tanggal}",
                                style = MaterialTheme.typography.bodySmall
                            )

                            if (riwayat.keterangan.isNotBlank()) {
                                Text(
                                    text = "Keterangan: ${riwayat.keterangan}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
