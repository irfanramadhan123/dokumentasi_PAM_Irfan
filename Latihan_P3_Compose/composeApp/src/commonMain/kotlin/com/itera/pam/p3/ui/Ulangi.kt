package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

fun ulangiMundur(kali: Int, aksi: (Int) -> Unit) {
    for (i in kali downTo 1) aksi(i)
}

@Composable
fun LayarUlangi() {
    val hasil = mutableListOf<String>()
    ulangiMundur(5) { hasil.add("Sisa antrean laporan: $it") }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        hasil.forEach { Text(it) }
    }
}
