
package com.harit.stockmatesembako.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.background
import androidx.compose.ui.layout.ContentScale
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.harit.stockmatesembako.data.Barang
import com.harit.stockmatesembako.viewmodel.BarangViewModel
import java.text.NumberFormat
import java.util.Locale

private val Green = Color(0xFF176B45)
private val Background = Color(0xFFF5F7F5)

@Composable
fun BarangScreen(
    viewModel: BarangViewModel,
    onTambahBarang: () -> Unit,
    onKembali: () -> Unit
) {
    val daftarBarang by viewModel.allBarang.collectAsStateWithLifecycle()

    var pencarian by remember { mutableStateOf("") }
    var barangUntukDiedit by remember { mutableStateOf<Barang?>(null) }
    var barangUntukDihapus by remember { mutableStateOf<Barang?>(null) }

    val barangDitampilkan = daftarBarang.filter {
        it.nama.contains(pencarian, ignoreCase = true)
    }

    Scaffold(
        containerColor = Background,
        floatingActionButton = {
            FloatingActionButton(
                onClick = onTambahBarang,
                containerColor = Green,
                contentColor = Color.White
            ) {
                Text("+", style = MaterialTheme.typography.headlineMedium)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp)
        ) {
            TextButton(
                onClick = onKembali,
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(
                    text = "← Kembali ke Dashboard",
                    color = Green
                )
            }


            Column {
                Text(
                    text = "Data Barang",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Green
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Kelola dan pantau persediaan barang tokomu.",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(20.dp))


            OutlinedTextField(
                value = pencarian,
                onValueChange = { pencarian = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Cari nama barang...") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))



            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Color(0xFFE9F5EE),
                        RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Total Persediaan",
                    fontSize = 12.sp,
                    color = Color(0xFF252525),
                    fontWeight = FontWeight.Medium
                )

                Text(
                    text = "${daftarBarang.size} Barang",
                    fontSize = 13.sp,
                    color = Green,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(14.dp))


            if (barangDitampilkan.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        if (daftarBarang.isEmpty())
                            "Belum ada data barang.\nTekan + untuk menambahkan barang."
                        else
                            "Barang tidak ditemukan.",
                        color = Color.Gray
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = barangDitampilkan,
                        key = { it.id }
                    ) { barang ->
                        BarangItem(
                            barang = barang,
                            onEdit = { barangUntukDiedit = barang },
                            onHapus = { barangUntukDihapus = barang }
                        )
                    }
                }
            }
        }
    }

    // Dialog edit barang
    barangUntukDiedit?.let { barang ->
        EditBarangDialog(
            barang = barang,
            onDismiss = { barangUntukDiedit = null },
            onSimpan = { barangBaru ->
                viewModel.updateBarang(barangBaru)
                barangUntukDiedit = null
            }
        )
    }

    // Dialog konfirmasi hapus
    barangUntukDihapus?.let { barang ->
        AlertDialog(
            onDismissRequest = { barangUntukDihapus = null },
            title = { Text("Hapus Barang?") },
            text = {
                Text("Apakah kamu yakin ingin menghapus ${barang.nama}?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteBarang(barang)
                        barangUntukDihapus = null
                    }
                ) {
                    Text("Hapus", color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { barangUntukDihapus = null }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}


@Composable
private fun BarangItem(
    barang: Barang,
    onEdit: () -> Unit,
    onHapus: () -> Unit
) {
    val formatRupiah = NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    )

    val stokMenipis = barang.stok <= barang.stokMinimum

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(13.dp)
            ) {
                if (!barang.fotoUri.isNullOrBlank()) {
                    AsyncImage(
                        model = barang.fotoUri,
                        contentDescription = "Foto ${barang.nama}",
                        modifier = Modifier
                            .size(76.dp)
                            .clip(RoundedCornerShape(13.dp)),
                        contentScale = ContentScale.Crop
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .background(
                                Color(0xFFE9F5EE),
                                RoundedCornerShape(13.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "📦",
                            fontSize = 30.sp
                        )
                    }
                }

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = barang.nama,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF252525)
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = barang.kategori,
                        fontSize = 11.sp,
                        color = Color.Gray
                    )

                    if (stokMenipis) {
                        Spacer(modifier = Modifier.height(7.dp))

                        Text(
                            text = "⚠ Stok menipis",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFFD97706),
                            modifier = Modifier
                                .background(
                                    Color(0xFFFFF4DF),
                                    RoundedCornerShape(6.dp)
                                )
                                .padding(
                                    horizontal = 8.dp,
                                    vertical = 4.dp
                                )
                        )
                    }
                }
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 14.dp),
                color = Color(0xFFEEEEEE)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Stok Tersedia",
                        fontSize = 11.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = "${barang.stok} ${barang.satuan}",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (stokMenipis) {
                            Color(0xFFD97706)
                        } else {
                            Color(0xFF252525)
                        }
                    )
                }

                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = "Harga Jual",
                        fontSize = 11.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = formatRupiah.format(barang.hargaJual),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Green
                    )
                }
            }

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 10.dp),
                color = Color(0xFFEEEEEE)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = onEdit
                ) {
                    Text(
                        text = "Edit",
                        color = Green,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                TextButton(
                    onClick = onHapus
                ) {
                    Text(
                        text = "Hapus",
                        color = Color.Red,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}


@Composable
private fun EditBarangDialog(
    barang: Barang,
    onDismiss: () -> Unit,
    onSimpan: (Barang) -> Unit
) {
    var nama by remember(barang.id) {
        mutableStateOf(barang.nama)
    }
    var kategori by remember(barang.id) {
        mutableStateOf(barang.kategori)
    }
    var satuan by remember(barang.id) {
        mutableStateOf(barang.satuan)
    }
    var stok by remember(barang.id) {
        mutableStateOf(barang.stok.toString())
    }
    var stokMinimum by remember(barang.id) {
        mutableStateOf(barang.stokMinimum.toString())
    }
    var hargaJual by remember(barang.id) {
        mutableStateOf(barang.hargaJual.toString())
    }
    var pesanError by remember {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit Barang") },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("Nama Barang") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = kategori,
                    onValueChange = { kategori = it },
                    label = { Text("Kategori") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = satuan,
                    onValueChange = { satuan = it },
                    label = { Text("Satuan") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = stok,
                    onValueChange = { stok = it },
                    label = { Text("Stok") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = stokMinimum,
                    onValueChange = { stokMinimum = it },
                    label = { Text("Stok Minimum") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = hargaJual,
                    onValueChange = { hargaJual = it },
                    label = { Text("Harga Jual (Rp)") },
                    singleLine = true
                )

                if (pesanError.isNotEmpty()) {
                    Text(
                        pesanError,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val stokAngka = stok.toDoubleOrNull()
                    val minimumAngka = stokMinimum.toDoubleOrNull()
                    val hargaAngka = hargaJual.toLongOrNull()

                    when {
                        nama.isBlank() || kategori.isBlank() ||
                                satuan.isBlank() ->
                            pesanError = "Lengkapi semua informasi barang."

                        stokAngka == null || stokAngka < 0 ||
                                minimumAngka == null || minimumAngka < 0 ->
                            pesanError = "Stok harus berupa angka tidak negatif."

                        hargaAngka == null || hargaAngka < 0 ->
                            pesanError = "Harga jual tidak valid."

                        else -> onSimpan(
                            barang.copy(
                                nama = nama.trim(),
                                kategori = kategori.trim(),
                                satuan = satuan.trim(),
                                stok = stokAngka,
                                stokMinimum = minimumAngka,
                                hargaJual = hargaAngka
                            )
                        )
                    }
                }
            ) {
                Text("Simpan", color = Green)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal")
            }
        }
    )
}
