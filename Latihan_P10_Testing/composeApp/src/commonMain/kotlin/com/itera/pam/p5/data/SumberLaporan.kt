package com.itera.pam.p5.data

import kotlinx.coroutines.delay

interface SumberLaporan {
    suspend fun kirim(judul: String, lokasi: String)
}

class SumberLaporanLokal : SumberLaporan {
    override suspend fun kirim(judul: String, lokasi: String) {
        delay(800)
        PenyimpananLaporan.tambah(judul, lokasi)
    }
}
