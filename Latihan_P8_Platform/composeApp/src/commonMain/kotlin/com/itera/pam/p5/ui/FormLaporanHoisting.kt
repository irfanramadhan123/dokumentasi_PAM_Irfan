package com.itera.pam.p5.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun FormLaporanHoisting() {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }
    Column {
        KolomTeks("Judul", judul, { judul = it })
        KolomTeks("Lokasi", lokasi, { lokasi = it })
        KolomTeks("Deskripsi", deskripsi, { deskripsi = it })
        Text("Pratinjau: $judul di $lokasi")
        Button(onClick = {
            judul = ""
            lokasi = ""
            deskripsi = ""
        }) { Text("Kosongkan") }
    }
}
