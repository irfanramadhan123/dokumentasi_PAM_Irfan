package com.itera.pam.p3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.model.Laporan
import com.itera.pam.p3.model.StatusLaporan
import com.itera.pam.p3.model.contoh

@Composable
fun LayarLaporanAktif(semua: List<Laporan> = contoh) {
    val aktif = semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        aktif.forEach { KartuLaporan(it) }
    }
}
