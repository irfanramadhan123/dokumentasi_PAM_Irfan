package com.itera.pam.p5.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.itera.pam.p5.model.Laporan
import com.itera.pam.p5.model.contoh

@Composable
fun KartuLaporan(
    laporan: Laporan,            // wajib diisi
    ringkas: Boolean = false,    // punya nilai bawaan
    onKlik: () -> Unit = {}      // dipanggil saat diketuk
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onKlik() },
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(laporan.judul, fontWeight = FontWeight.Bold)
                if (!ringkas) Text(laporan.lokasi, color = Color.Gray)
            }
            LabelStatus(laporan.status)
        }
    }
}

// Tiga cara memakai KartuLaporan
@Composable
fun LayarKartuLaporan() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        KartuLaporan(contoh[0])
        KartuLaporan(contoh[1], ringkas = true)
        KartuLaporan(contoh[2], onKlik = { println("Buka detail laporan #${contoh[2].id}") })
    }
}
