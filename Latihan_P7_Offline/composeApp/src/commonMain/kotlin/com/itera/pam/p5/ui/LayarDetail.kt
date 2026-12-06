package com.itera.pam.p5.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.itera.pam.p5.model.StatusLaporan

@Composable
fun LayarDetail(state: DetailUiState, kembali: () -> Unit, ubahStatus: (StatusLaporan) -> Unit = {}) {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextButton(onClick = kembali) { Text("Kembali") }
        when (state) {
            DetailUiState.Memuat -> CircularProgressIndicator()
            DetailUiState.TidakDitemukan -> Text("Laporan tidak ditemukan")
            is DetailUiState.Ada -> {
                Text(state.laporan.judul, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(state.laporan.lokasi, color = Color.Gray)
                LabelStatus(state.laporan.status)
                Button(onClick = { ubahStatus(StatusLaporan.Diproses("Pak Budi")) }) { Text("Proses") }
                Button(onClick = { ubahStatus(StatusLaporan.Selesai("Sudah diperbaiki")) }) { Text("Selesaikan") }
            }
        }
    }
}
