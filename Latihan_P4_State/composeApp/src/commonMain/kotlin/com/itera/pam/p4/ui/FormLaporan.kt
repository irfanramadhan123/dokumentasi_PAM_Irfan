package com.itera.pam.p4.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable

@Composable
fun FormLaporan() {
    var judul = ""                    // variabel biasa
    Column {
        TextField(
            value = judul,
            onValueChange = {
                println(it)
                judul = it
            },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}
