package com.itera.pam.p5.model

sealed class StatusLaporan {
    object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()
}

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String?,
    val status: StatusLaporan = StatusLaporan.Baru
)

val contoh = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti")),
    Laporan(4, "Lampu kelas padam", "GKU 1 R105", null),
    Laporan(5, "Kursi patah", "Labtek 2", null),
    Laporan(6, "Wifi lambat", "Gedung E", null),
    Laporan(7, "Toilet mampet", "GKU 3 Lt 2", null)
)

val banyak = List(200) { i ->
    Laporan(i, "Laporan ke-$i", "GKU ${i % 3 + 1}", null)
}
