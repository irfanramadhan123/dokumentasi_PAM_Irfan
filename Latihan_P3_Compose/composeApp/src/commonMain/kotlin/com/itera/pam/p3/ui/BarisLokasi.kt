package com.itera.pam.p3.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Place, contentDescription = null)
        Text(lokasi, modifier = Modifier.weight(1f))
        Text(waktu, color = Color.Gray)
    }
}

@Composable
fun BarisLokasiWeight(lokasi: String, waktu: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Place, contentDescription = null)
        Text(
            lokasi,
            modifier = Modifier.weight(2f).background(Color(0xFFFFE6E2))
        )
        Text(
            waktu,
            color = Color.Gray,
            modifier = Modifier.weight(1f).background(Color(0xFFDCEFD6))
        )
    }
}

@Composable
fun LayarBarisLokasi() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("lokasi weight(1f), waktu tanpa weight", fontSize = 14.sp, color = Color.Gray)
        BarisLokasi("GKU 1 R201", "08.30")

        Text("lokasi weight(2f), waktu weight(1f)", fontSize = 14.sp, color = Color.Gray)
        BarisLokasiWeight("GKU 1 R201", "08.30")

        Text("lokasi panjang", fontSize = 14.sp, color = Color.Gray)
        BarisLokasiWeight("Gedung Kuliah Umum 1, Ruang 201 lantai 2 sayap timur", "08.30")
    }
}
