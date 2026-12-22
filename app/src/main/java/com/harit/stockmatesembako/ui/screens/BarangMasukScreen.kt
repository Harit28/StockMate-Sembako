
package com.harit.stockmatesembako.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import com.harit.stockmatesembako.data.Barang
import com.harit.stockmatesembako.data.BarangMasuk
import com.harit.stockmatesembako.viewmodel.BarangViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarangMasukScreen(
    viewModel: BarangViewModel,
    onKembali: () -> Unit,
    onRiwayat: () -> Unit
) {
    val daftarBarang by viewModel.allBarang.collectAsState()

    var barangDipilih by remember { mutableStateOf<Barang?>(null) }
    var jumlah by remember { mutableStateOf("") }
    var keterangan by remember { mutableStateOf("") }
    var dropdownTerbuka by remember { mutableStateOf(false) }

    val tanggalHariIni = remember {
        SimpleDateFormat("dd-MM-yyyy", Locale("id", "ID"))
            .format(Date())
    }

    var tanggal by remember { mutableStateOf(tanggalHariIni) }

    val jumlahValid = jumlah.toDoubleOrNull()
    val formValid = barangDipilih != null &&
            jumlahValid != null &&
            jumlahValid > 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {


        TextButton(
            onClick = onKembali,
            contentPadding = PaddingValues(0.dp)
        ) {
            Text(
                text = "← Kembali",
                color = Color(0xFF176B45),
                fontWeight = androidx.compose.ui.text.font.FontWeight.Medium
            )
        }

        Text(
            text = "Barang Masuk",
            fontSize = 24.sp,
            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
            color = Color(0xFF176B45)
        )

        Text(
            text = "Catat barang yang baru datang agar stok tokomu selalu terbarui.",
            fontSize = 12.sp,
            color = Color.Gray
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFE9F5EE)
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onRiwayat)
                    .padding(15.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Riwayat Barang Masuk",
                        fontSize = 13.sp,
                        fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                        color = Color(0xFF176B45)
                    )

                    Spacer(modifier = Modifier.height(3.dp))

                    Text(
                        text = "Lihat catatan barang yang pernah masuk",
                        fontSize = 11.sp,
                        color = Color.Gray
                    )
                }

                Text(
                    text = "→",
                    fontSize = 22.sp,
                    color = Color(0xFF176B45)
                )
            }
        }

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
                    .menuAnchor(
                        MenuAnchorType.PrimaryNotEditable
                    )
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
                            dropdownTerbuka = false
                        }
                    )
                }
            }
        }

        barangDipilih?.let { barang ->
            Text(
                text = "Stok saat ini: ${barang.stok} ${barang.satuan}",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        OutlinedTextField(
            value = jumlah,
            onValueChange = { jumlah = it },
            label = { Text("Jumlah Barang Masuk") },
            placeholder = { Text("Contoh: 10") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = tanggal,
            onValueChange = { tanggal = it },
            label = { Text("Tanggal Masuk") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = keterangan,
            onValueChange = { keterangan = it },
            label = { Text("Keterangan (Opsional)") },
            placeholder = { Text("Contoh: Pembelian dari supplier") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Button(
            onClick = {
                val barang = barangDipilih
                val jumlahBarang = jumlah.toDoubleOrNull()

                if (barang != null &&
                    jumlahBarang != null &&
                    jumlahBarang > 0
                ) {
                    viewModel.simpanBarangMasuk(
                        BarangMasuk(
                            barangId = barang.id,
                            namaBarang = barang.nama,
                            jumlah = jumlahBarang,
                            tanggal = tanggal,
                            keterangan = keterangan
                        )
                    )

                    onKembali()
                }
            },
            enabled = formValid,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("Simpan Barang Masuk")
        }
    }
}

