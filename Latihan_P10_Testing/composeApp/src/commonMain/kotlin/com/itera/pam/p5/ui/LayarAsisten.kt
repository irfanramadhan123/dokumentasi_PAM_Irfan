package com.itera.pam.p5.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LayarAsisten(vm: AsistenViewModel) {
    val ui by vm.ui.collectAsState()
    var deskripsi by remember { mutableStateOf("") }
    var dipakai by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi kerusakan") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Deskripsi akan diproses layanan AI. Jangan tulis NIM, nomor HP, atau nama orang.")
        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = ui != AsistenUiState.Memuat && deskripsi.isNotBlank()
        ) { Text("Minta saran") }

        when (val s = ui) {
            AsistenUiState.Kosong -> {}
            AsistenUiState.Memuat -> CircularProgressIndicator()
            is AsistenUiState.Saran -> KartuSaran(
                saran = s.isi,
                onPakai = {
                    dipakai = "Dipakai: ${s.isi.kategori}, ${s.isi.gedung}, ${s.isi.urgensi}"
                    vm.abaikan()
                },
                onAbaikan = vm::abaikan
            )
            is AsistenUiState.Gagal -> Text(s.pesan, color = MaterialTheme.colorScheme.error)
        }
        if (dipakai.isNotBlank()) Text(dipakai)
    }
}
