package com.itera.pam.p5.data

class SumberUji(var gagal: Boolean = false) : SumberLaporan {
    val terkirim = mutableListOf<Pair<String, String>>()

    override suspend fun kirim(judul: String, lokasi: String) {
        if (gagal) throw Exception("server mati")
        terkirim += judul to lokasi
    }
}
