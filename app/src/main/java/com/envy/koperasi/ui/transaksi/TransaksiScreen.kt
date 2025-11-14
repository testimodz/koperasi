package com.envy.koperasi.ui.transaksi

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.*

@Composable
fun TransaksiScreen() {
    var selectedMonth by remember { mutableStateOf("Semua Bulan") }
    var expanded by remember { mutableStateOf(false) }

    val months = listOf(
        "Semua Bulan", "Januari 2025", "Februari 2025", "Maret 2025",
        "April 2025", "Mei 2025", "Juni 2025", "Juli 2025",
        "Agustus 2025", "September 2025", "Oktober 2025", "November 2025"
    )

    val allTransaksi = getDummyTransaksi()
    val filteredTransaksi = if (selectedMonth == "Semua Bulan") {
        allTransaksi
    } else {
        allTransaksi.filter { it.bulan == selectedMonth }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F7))
            .padding(16.dp)
    ) {
        Text(
            "Riwayat Transaksi",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(16.dp))

        // Dropdown Filter Bulan
        Box {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = true },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(selectedMonth, style = MaterialTheme.typography.bodyLarge)
                    Icon(Icons.Default.KeyboardArrowDown, contentDescription = null)
                }
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                months.forEach { month ->
                    DropdownMenuItem(
                        text = { Text(month) },
                        onClick = {
                            selectedMonth = month
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        // List Transaksi
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            items(filteredTransaksi) { transaksi ->
                TransaksiCard(transaksi)
            }
        }
    }
}

@Composable
fun TransaksiCard(transaksi: Transaksi) {
    val currency = NumberFormat.getCurrencyInstance(Locale("in", "ID"))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    transaksi.jenis,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    transaksi.tanggal,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
                Text(
                    "Bulan: ${transaksi.bulan}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    currency.format(transaksi.nominal),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (transaksi.tipe == "Masuk") Color(0xFF10B981) else Color(0xFFEF4444)
                )
                Text(
                    transaksi.tipe,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (transaksi.tipe == "Masuk") Color(0xFF10B981) else Color(0xFFEF4444)
                )
            }
        }
    }
}

// Data Class & Dummy Data
data class Transaksi(
    val jenis: String,
    val tanggal: String,
    val bulan: String,
    val nominal: Long,
    val tipe: String // Masuk atau Keluar
)

fun getDummyTransaksi() = listOf(
    Transaksi("Setor Simpanan Wajib", "10 Jan 2025", "Januari 2025", 100000, "Masuk"),
    Transaksi("Setor Simpanan Sukarela", "15 Jan 2025", "Januari 2025", 500000, "Masuk"),
    Transaksi("Bayar Angsuran Pinjaman", "20 Jan 2025", "Januari 2025", 1000000, "Keluar"),
    Transaksi("Setor Simpanan Wajib", "10 Feb 2025", "Februari 2025", 100000, "Masuk"),
    Transaksi("Tarik Simpanan Sukarela", "20 Feb 2025", "Februari 2025", 2000000, "Keluar"),
    Transaksi("Setor Simpanan Wajib", "10 Mar 2025", "Maret 2025", 100000, "Masuk"),
    Transaksi("Bayar Angsuran Pinjaman", "15 Mar 2025", "Maret 2025", 500000, "Keluar")
)
