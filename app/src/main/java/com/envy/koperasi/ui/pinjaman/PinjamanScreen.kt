package com.envy.koperasi.ui.pinjaman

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
fun PinjamanScreen() {
    var selectedMonth by remember { mutableStateOf("Semua Bulan") }
    var expanded by remember { mutableStateOf(false) }

    val months = listOf(
        "Semua Bulan", "Januari 2025", "Februari 2025", "Maret 2025",
        "April 2025", "Mei 2025", "Juni 2025", "Juli 2025",
        "Agustus 2025", "September 2025", "Oktober 2025", "November 2025"
    )

    val allPinjaman = getDummyPinjaman()
    val filteredPinjaman = if (selectedMonth == "Semua Bulan") {
        allPinjaman
    } else {
        allPinjaman.filter { it.bulan == selectedMonth }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F7))
            .padding(16.dp)
    ) {
        Text(
            "Data Pinjaman",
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

        // List Pinjaman
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            items(filteredPinjaman) { pinjaman ->
                PinjamanCard(pinjaman)
            }
        }
    }
}

@Composable
fun PinjamanCard(pinjaman: Pinjaman) {
    val currency = NumberFormat.getCurrencyInstance(Locale("in", "ID"))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    pinjaman.jenisPinjaman,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    pinjaman.status,
                    style = MaterialTheme.typography.bodySmall,
                    color = when(pinjaman.status) {
                        "Lunas" -> Color(0xFF10B981)
                        "Belum Lunas" -> Color(0xFFEF4444)
                        else -> Color.Gray
                    },
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(Modifier.height(8.dp))

            Text(
                "Bulan: ${pinjaman.bulan}",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )

            Spacer(Modifier.height(4.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("Jumlah Pinjaman", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                    Text(
                        currency.format(pinjaman.jumlah),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6366F1)
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text("Sisa Pinjaman", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                    Text(
                        currency.format(pinjaman.sisa),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFEF4444)
                    )
                }
            }
        }
    }
}

// Data Class & Dummy Data
data class Pinjaman(
    val jenisPinjaman: String,
    val bulan: String,
    val jumlah: Long,
    val sisa: Long,
    val status: String
)

fun getDummyPinjaman() = listOf(
    Pinjaman("Pinjaman Usaha", "Januari 2025", 5000000, 0, "Lunas"),
    Pinjaman("Pinjaman Konsumtif", "Februari 2025", 3000000, 1500000, "Belum Lunas"),
    Pinjaman("Pinjaman Darurat", "Maret 2025", 2000000, 500000, "Belum Lunas"),
    Pinjaman("Pinjaman Usaha", "April 2025", 10000000, 8000000, "Belum Lunas"),
    Pinjaman("Pinjaman Pendidikan", "Mei 2025", 4000000, 0, "Lunas")
)
