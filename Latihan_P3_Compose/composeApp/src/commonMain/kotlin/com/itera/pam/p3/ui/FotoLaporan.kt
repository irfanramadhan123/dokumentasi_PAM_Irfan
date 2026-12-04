package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itera.pam.p3.model.Laporan
import com.itera.pam.p3.model.contoh

@Composable
fun FotoLaporan(laporan: Laporan) {
    Box(
        modifier = Modifier.fillMaxWidth().height(160.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        FotoAtauKosong(laporan.fotoUrl)
        LabelStatus(laporan.status)
    }
}

@Composable
fun FotoLaporanDitukar(laporan: Laporan) {
    Box(
        modifier = Modifier.fillMaxWidth().height(160.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        LabelStatus(laporan.status)
        FotoAtauKosong(laporan.fotoUrl)
    }
}

@Composable
fun LayarFotoLaporan() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Urutan modul: foto dulu, lalu label", fontSize = 14.sp, color = Color.Gray)
        FotoLaporan(contoh[1])
        Text("Ditukar: label dulu, lalu foto", fontSize = 14.sp, color = Color.Gray)
        FotoLaporanDitukar(contoh[1])
    }
}
