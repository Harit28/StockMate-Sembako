
package com.harit.stockmatesembako

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModelProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.PointOfSale
import androidx.compose.material.icons.filled.Assessment
import com.harit.stockmatesembako.viewmodel.BarangViewModel
import com.harit.stockmatesembako.ui.screens.BarangScreen
import com.harit.stockmatesembako.ui.screens.TambahBarangScreen
import com.harit.stockmatesembako.ui.screens.BarangMasukScreen
import com.harit.stockmatesembako.ui.screens.RiwayatBarangMasukScreen
import com.harit.stockmatesembako.ui.screens.TransaksiPenjualanScreen
import com.harit.stockmatesembako.ui.screens.RiwayatPenjualanScreen
import com.harit.stockmatesembako.ui.screens.LaporanScreen

private val Green = Color(0xFF176B45)
private val LightGreen = Color(0xFFE9F5EE)
private val BackgroundColor = Color(0xFFF5F7F5)
private val DarkText = Color(0xFF252525)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.WHITE

        WindowCompat.getInsetsController(
            window,
            window.decorView
        ).isAppearanceLightStatusBars = true

        val barangViewModel =
            ViewModelProvider(this)[BarangViewModel::class.java]

        setContent {
            MaterialTheme {
                val halaman = remember {
                    androidx.compose.runtime.mutableStateOf("beranda")
                }

                Scaffold(
                    bottomBar = {
                        NavigationBar(
                            containerColor = Color.White
                        ) {
                            NavigationBarItem(
                                selected = halaman.value == "beranda",
                                onClick = { halaman.value = "beranda" },
                                icon = {
                                    Icon(Icons.Filled.Home, contentDescription = "Beranda")
                                },
                                label = { Text("Beranda") }
                            )

                            NavigationBarItem(
                                selected = halaman.value in listOf(
                                    "barang", "tambah", "masuk", "riwayat_masuk"
                                ),
                                onClick = { halaman.value = "barang" },
                                icon = {
                                    Icon(Icons.Filled.Inventory2, contentDescription = "Barang")
                                },
                                label = { Text("Barang") }
                            )

                            NavigationBarItem(
                                selected = halaman.value in listOf(
                                    "penjualan", "riwayat_penjualan"
                                ),
                                onClick = { halaman.value = "penjualan" },
                                icon = {
                                    Icon(Icons.Filled.PointOfSale, contentDescription = "Penjualan")
                                },
                                label = { Text("Penjualan") }
                            )

                            NavigationBarItem(
                                selected = halaman.value == "laporan",
                                onClick = { halaman.value = "laporan" },
                                icon = {
                                    Icon(Icons.Filled.Assessment, contentDescription = "Laporan")
                                },
                                label = { Text("Laporan") }
                            )
                        }
                    }
                ) { innerPadding ->

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        BackHandler(enabled = halaman.value != "beranda") {
                            halaman.value = when (halaman.value) {
                                "barang" -> "beranda"
                                "masuk" -> "beranda"
                                "riwayat_masuk" -> "masuk"
                                "tambah" -> "barang"
                                "penjualan" -> "beranda"
                                "riwayat_penjualan" -> "penjualan"
                                "laporan" -> "beranda"
                                else -> "beranda"
                            }
                        }

                        when (halaman.value) {
                            "beranda" -> DashboardScreen(
                                viewModel = barangViewModel,
                                halamanAktif = halaman.value,
                                onDataBarang = {
                                    halaman.value = "barang"
                                },
                                onBarangMasuk = {
                                    halaman.value = "masuk"
                                },
                                onPenjualan = {
                                    halaman.value = "penjualan"
                                },
                                onLaporan = {
                                    halaman.value = "laporan"
                                }
                            )

                            "barang" -> BarangScreen(
                                viewModel = barangViewModel,
                                onTambahBarang = {
                                    halaman.value = "tambah"
                                },
                                onKembali = {
                                    halaman.value = "beranda"
                                }
                            )


                            "tambah" -> {
                                TambahBarangScreen(
                                    onKembali = {
                                        halaman.value = "barang"
                                    },
                                    onSimpan = { barang ->
                                        barangViewModel.insertBarang(barang)
                                        halaman.value = "barang"
                                    }
                                )
                            }

                            "masuk" -> BarangMasukScreen(
                                viewModel = barangViewModel,
                                onKembali = {
                                    halaman.value = "beranda"
                                },
                                onRiwayat = {
                                    halaman.value = "riwayat_masuk"
                                }
                            )

                            "riwayat_masuk" -> RiwayatBarangMasukScreen(
                                viewModel = barangViewModel,
                                onKembali = {
                                    halaman.value = "masuk"
                                }
                            )

                            "penjualan" -> TransaksiPenjualanScreen(
                                viewModel = barangViewModel,
                                onKembali = {
                                    halaman.value = "beranda"
                                },
                                onRiwayat = {
                                    halaman.value = "riwayat_penjualan"
                                }
                            )


                            "riwayat_penjualan" -> RiwayatPenjualanScreen(
                                viewModel = barangViewModel,
                                onKembali = {
                                    halaman.value = "penjualan"
                                }
                            )

                            "laporan" -> LaporanScreen(
                                viewModel = barangViewModel,
                                onKembali = {
                                    halaman.value = "beranda"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}



        @Composable
        fun DashboardScreen(
            viewModel: BarangViewModel,
            halamanAktif: String,
            onDataBarang: () -> Unit,
            onBarangMasuk: () -> Unit,
            onPenjualan: () -> Unit,
            onLaporan: () -> Unit
        ) {
            val daftarBarang by viewModel.allBarang.collectAsState()
            val daftarBarangMasuk by viewModel.allBarangMasuk.collectAsState()
            val daftarPenjualan by viewModel.allPenjualan.collectAsState()

            val tanggalHariIni = java.text.SimpleDateFormat(
                "dd-MM-yyyy",
                java.util.Locale.getDefault()
            ).format(java.util.Date())

            val totalBarang = daftarBarang.size

            val stokMenipis = daftarBarang.count {
                it.stok <= it.stokMinimum
            }

            val totalBarangMasukHariIni = daftarBarangMasuk
                .filter { it.tanggal == tanggalHariIni }
                .sumOf { it.jumlah }

            val totalPenjualanHariIni = daftarPenjualan
                .filter { it.tanggal == tanggalHariIni }
                .sumOf { it.totalHarga }

            Scaffold(
                containerColor = BackgroundColor
            ) { padding ->

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .background(BackgroundColor)
                        .verticalScroll(rememberScrollState())
                ) {



                        // HEADER HIJAU
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Green,
                                    RoundedCornerShape(
                                        bottomStart = 28.dp,
                                        bottomEnd = 28.dp
                                    )
                                )
                                .padding(
                                    horizontal = 22.dp,
                                    vertical = 24.dp
                                )
                        ) {

                            // Identitas aplikasi
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(46.dp)
                                            .background(
                                                Color.White.copy(alpha = 0.16f),
                                                RoundedCornerShape(14.dp)
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "S",
                                            color = Color.White,
                                            fontSize = 25.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    Column {
                                        Text(
                                            text = "StockMate",
                                            color = Color.White,
                                            fontSize = 19.sp,
                                            fontWeight = FontWeight.Bold
                                        )

                                        Text(
                                            text = "SEMBAKO MANAGEMENT",
                                            color = Color.White.copy(alpha = 0.75f),
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Medium,
                                            letterSpacing = 1.2.sp
                                        )
                                    }
                                }

                                Box(
                                    modifier = Modifier
                                        .background(
                                            Color.White.copy(alpha = 0.15f),
                                            RoundedCornerShape(50.dp)
                                        )
                                        .padding(
                                            horizontal = 12.dp,
                                            vertical = 7.dp
                                        )
                                ) {
                                    Text(
                                        text = "TOKO SEMBAKO",
                                        color = Color.White,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(30.dp))

                            Text(
                                text = "Selamat datang kembali,",
                                color = Color.White.copy(alpha = 0.78f),
                                fontSize = 13.sp
                            )

                            Spacer(modifier = Modifier.height(7.dp))

                            Text(
                                text = "Kelola tokomu lebih mudah.",
                                color = Color.White,
                                fontSize = 23.sp,
                                fontWeight = FontWeight.Bold,
                                lineHeight = 30.sp
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Pantau persediaan dan transaksi toko\nlangsung dari satu aplikasi.",
                                color = Color.White.copy(alpha = 0.85f),
                                fontSize = 13.sp,
                                lineHeight = 20.sp
                            )

                            Spacer(modifier = Modifier.height(22.dp))

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Color.White.copy(alpha = 0.12f),
                                        RoundedCornerShape(12.dp)
                                    )
                                    .padding(
                                        horizontal = 13.dp,
                                        vertical = 11.dp
                                    ),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "✓",
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.width(9.dp))

                                Text(
                                    text = "Stok dan penjualan terpantau lebih praktis",
                                    color = Color.White,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }

                        // BAGIAN RINGKASAN DAN MENU
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = 20.dp,
                                    vertical = 22.dp
                                )
                        ) {

                            Text(
                                text = "Ringkasan Toko",
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkText
                            )

                            Spacer(modifier = Modifier.height(5.dp))

                            Text(
                                text = "Informasi persediaan dan transaksi hari ini",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                SummaryCard(
                                    title = "Total Barang",
                                    value = totalBarang.toString(),
                                    modifier = Modifier.weight(1f)
                                )

                                SummaryCard(
                                    title = "Stok Menipis",
                                    value = stokMenipis.toString(),
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                SummaryCard(
                                    title = "Barang Masuk",
                                    value = java.text.DecimalFormat("#,##0.##")
                                        .format(totalBarangMasukHariIni),
                                    modifier = Modifier.weight(1f)
                                )

                                SummaryCard(
                                    title = "Penjualan Hari Ini",
                                    value = java.text.NumberFormat
                                        .getCurrencyInstance(
                                            java.util.Locale("in", "ID")
                                        )
                                        .format(totalPenjualanHariIni),
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Spacer(modifier = Modifier.height(28.dp))

                            Text(
                                text = "Menu Utama",
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkText
                            )

                            Spacer(modifier = Modifier.height(5.dp))

                            Text(
                                text = "Pilih fitur yang ingin kamu gunakan",
                                fontSize = 12.sp,
                                color = Color.Gray
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            Column(
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    MenuCard(
                                        emoji = "📦",
                                        title = "Data Barang",
                                        description = "Kelola produk",
                                        onClick = onDataBarang,
                                        modifier = Modifier.weight(1f)
                                    )

                                    MenuCard(
                                        emoji = "📥",
                                        title = "Barang Masuk",
                                        description = "Catat stok masuk",
                                        onClick = onBarangMasuk,
                                        modifier = Modifier.weight(1f)
                                    )
                                }

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    MenuCard(
                                        emoji = "🛒",
                                        title = "Penjualan",
                                        description = "Catat transaksi",
                                        onClick = onPenjualan,
                                        modifier = Modifier.weight(1f)
                                    )

                                    MenuCard(
                                        emoji = "📊",
                                        title = "Laporan",
                                        description = "Lihat hasil penjualan",
                                        onClick = onLaporan,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))
                        }
                    }
                }
            }




@Composable
fun SummaryCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.height(118.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(15.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(
                            Green,
                            RoundedCornerShape(50.dp)
                        )
                )

                Spacer(modifier = Modifier.width(7.dp))

                Text(
                    text = title,
                    color = Color.Gray,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Text(
                text = value,
                color = Green,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 24.sp,
                maxLines = 2
            )
        }
    }
}




@Composable
fun MenuCard(
    emoji: String,
    title: String,
    description: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(148.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(
                        LightGreen,
                        RoundedCornerShape(15.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = emoji,
                    fontSize = 25.sp
                )
            }

            Spacer(modifier = Modifier.height(13.dp))

            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = DarkText,
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = description,
                fontSize = 11.sp,
                color = Color.Gray,
                maxLines = 1
            )
        }
    }
}
