package com.itera.pam.p5.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DaftarScreen(vm: DaftarViewModel, bukaDetail: (Int) -> Unit, bukaForm: () -> Unit) {
    val laporan by vm.laporan.collectAsState()
    val pesan by vm.pesan.collectAsState()
    Column {
        pesan?.let { BannerOffline(it, vm::muat) }
        LayarDaftar(laporan, bukaDetail, bukaForm)
    }
}

@Composable
fun BannerOffline(pesan: String, onCobaLagi: () -> Unit) {
    Surface(color = MaterialTheme.colorScheme.errorContainer, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("Offline. Menampilkan data terakhir.", Modifier.weight(1f))
            TextButton(onClick = onCobaLagi) { Text("Coba lagi") }
        }
    }
}
