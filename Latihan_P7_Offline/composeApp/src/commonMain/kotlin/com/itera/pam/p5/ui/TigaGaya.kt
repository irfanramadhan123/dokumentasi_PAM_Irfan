package com.itera.pam.p5.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun TigaGaya() {
    var judul1 by remember { mutableStateOf("") }

    val judul2 = remember { mutableStateOf("") }

    val (judul3, setJudul3) = remember { mutableStateOf("") }

    Column {
        TextField(judul1, { judul1 = it }, label = { Text("Gaya 1: by") })
        TextField(judul2.value, { judul2.value = it }, label = { Text("Gaya 2: .value") })
        TextField(judul3, { setJudul3(it) }, label = { Text("Gaya 3: (nilai, set)") })
    }
}
