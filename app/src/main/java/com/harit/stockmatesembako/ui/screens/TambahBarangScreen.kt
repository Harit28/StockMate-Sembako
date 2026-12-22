package com.harit.stockmatesembako.ui.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.harit.stockmatesembako.data.Barang

private val Green = Color(0xFF176B45)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TambahBarangScreen(
    onKembali: () -> Unit,
    onSimpan: (Barang) -> Unit
) {
    val context = LocalContext.current

    var nama by remember { mutableStateOf("") }
    var kategori by remember { mutableStateOf("") }
    var satuan by remember { mutableStateOf("") }
    var stok by remember { mutableStateOf("") }
    var stokMinimum by remember { mutableStateOf("") }
    var hargaJual by remember { mutableStateOf("") }
    var fotoUri by remember { mutableStateOf<String?>(null) }
    var pesanError by remember { mutableStateOf("") }

    val pemilihFoto = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            try {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: SecurityException) {
                // Tetap mencoba menggunakan URI yang dipilih.
            }

            fotoUri = uri.toString()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tambah Barang") },
                navigationIcon = {
                    TextButton(onClick = onKembali) {
                        Text("Kembali", color = Green)
                    }
                }
            )
        },
        containerColor = Color(0xFFF5F7F5)
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Text(
                "Foto Produk",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Green
            )

            if (fotoUri != null) {
                AsyncImage(
                    model = fotoUri,
                    contentDescription = "Foto produk",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp),
                    contentScale = ContentScale.Crop
                )
            } else {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFE9F5EE)
                ) {
                    Box(
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        Text(
                            "Belum ada foto produk",
                            color = Green
                        )
                    }
                }
            }

            OutlinedButton(
                onClick = {
                    pemilihFoto.launch(arrayOf("image/*"))
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (fotoUri == null) "Pilih Foto dari Galeri" else "Ganti Foto")
            }

            if (fotoUri != null) {
                TextButton(
                    onClick = { fotoUri = null }
                ) {
                    Text("Hapus Foto", color = Color.Red)
                }
            }

            HorizontalDivider()

            Text(
                "Informasi Barang",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Green
            )

            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                label = { Text("Nama Barang") },
                placeholder = { Text("Contoh: Beras Premium") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = kategori,
                onValueChange = { kategori = it },
                label = { Text("Kategori") },
                placeholder = { Text("Contoh: Sembako") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = satuan,
                onValueChange = { satuan = it },
                label = { Text("Satuan") },
                placeholder = { Text("Contoh: kg, pcs, liter") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = stok,
                onValueChange = { stok = it },
                label = { Text("Stok Awal") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = stokMinimum,
                onValueChange = { stokMinimum = it },
                label = { Text("Stok Minimum") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = hargaJual,
                onValueChange = { hargaJual = it },
                label = { Text("Harga Jual (Rp)") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            if (pesanError.isNotEmpty()) {
                Text(
                    text = pesanError,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Button(
                onClick = {
                    val stokAngka = stok.toDoubleOrNull()
                    val minimumAngka = stokMinimum.toDoubleOrNull()
                    val hargaAngka = hargaJual.toLongOrNull()

                    when {
                        nama.isBlank() ||
                                kategori.isBlank() ||
                                satuan.isBlank() ||
                                stok.isBlank() ||
                                stokMinimum.isBlank() ||
                                hargaJual.isBlank() -> {
                            pesanError = "Semua kolom wajib diisi."
                        }

                        stokAngka == null || stokAngka < 0 ||
                                minimumAngka == null || minimumAngka < 0 -> {
                            pesanError = "Stok harus berupa angka dan tidak boleh negatif."
                        }

                        hargaAngka == null || hargaAngka < 0 -> {
                            pesanError = "Harga jual tidak valid."
                        }

                        else -> {
                            onSimpan(
                                Barang(
                                    nama = nama.trim(),
                                    kategori = kategori.trim(),
                                    satuan = satuan.trim(),
                                    stok = stokAngka,
                                    stokMinimum = minimumAngka,
                                    hargaJual = hargaAngka,
                                    fotoUri = fotoUri
                                )
                            )
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Green
                )
            ) {
                Text(
                    "Simpan Barang",
                    fontWeight = FontWeight.Bold
                )
            }

            OutlinedButton(
                onClick = onKembali,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Batal")
            }
        }
    }
}