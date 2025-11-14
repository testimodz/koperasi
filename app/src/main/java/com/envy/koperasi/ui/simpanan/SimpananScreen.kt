package com.envy.koperasi.ui.simpanan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.unit.em
import java.text.NumberFormat
import java.util.*

@Composable
fun SimpananScreen() {
    val dummyData = SimpananDummyData()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F7F7))
            .padding(16.dp)
    ) {
        SimpananContent(dummyData)
    }
}

@Composable
fun SimpananContent(data: SimpananResponse) {
    val currency = NumberFormat.getCurrencyInstance(Locale("in", "ID"))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(data.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text("No: ${data.anggotaNo}", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                Text("NIK: ${data.nik}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        SimpananCard(title = "Simpanan Pokok", subtitle = "Pokok", value = currency.format(data.pokok), color = Color(0xFF645AFF))
        Spacer(modifier = Modifier.height(12.dp))
        SimpananCard(title = "Simpanan Sukarela", subtitle = "Sukarela", value = currency.format(data.sukarela), color = Color(0xFF0DB29E))
        Spacer(modifier = Modifier.height(12.dp))
        SimpananCard(title = "Simpanan Wajib", subtitle = "Wajib", value = currency.format(data.wajib), color = Color(0xFFE4A309))

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF6366F1)),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    "Total Saldo",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.9f)
                )
                Text(
                    currency.format(data.total),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    "Per tanggal ${data.lastUpdate}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
fun SimpananCard(title: String, subtitle: String, value: String, color: Color) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .width(4.dp)
                    .height(48.dp)
                    .background(color = color, shape = RoundedCornerShape(4.dp))
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    title.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    letterSpacing = 0.5.em,
                    fontWeight = FontWeight.Bold,
                    color = color
                )
                Text(subtitle, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
            }
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = color)
        }
    }
}

// Dummy Data Class
data class SimpananResponse(
    val name: String,
    val anggotaNo: String,
    val nik: String,
    val pokok: Long,
    val sukarela: Long,
    val wajib: Long,
    val total: Long,
    val lastUpdate: String
)

// Function to return dummy data
fun SimpananDummyData() = SimpananResponse(
    name = "Agus Salim",
    anggotaNo = "AGT00003",
    nik = "3210123400000003",
    pokok = 50000,
    sukarela = 2155000,
    wajib = 80000,
    total = 2285000,
    lastUpdate = "2025-11-14"
)
