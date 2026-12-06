package com.itera.pam.p5.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun KolomTeksSalah(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    var teks by remember { mutableStateOf(value) }   // SALAH: state di dalam komponen
    OutlinedTextField(
        value = teks,
        onValueChange = {
            teks = it
            onValueChange(it)
        },
        label = { Text(label) }
    )
}

@Composable
fun FormLaporanSalah() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    Column {
        KolomTeksSalah("Judul", judul) { judul = it }
        KolomTeksSalah("Lokasi", lokasi) { lokasi = it }
        Text("Pratinjau: $judul di $lokasi")
        Button(onClick = {
            judul = ""
            lokasi = ""
        }) { Text("Kosongkan") }
    }
}
