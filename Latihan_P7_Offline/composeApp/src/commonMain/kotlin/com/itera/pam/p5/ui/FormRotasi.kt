package com.itera.pam.p5.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

@Composable
fun FormRotasi() {
    var judul by remember { mutableStateOf("") }
    var lokasi by rememberSaveable { mutableStateOf("") }
    Column {
        TextField(judul, { judul = it }, label = { Text("Judul (remember)") })
        TextField(lokasi, { lokasi = it }, label = { Text("Lokasi (rememberSaveable)") })
    }
}
