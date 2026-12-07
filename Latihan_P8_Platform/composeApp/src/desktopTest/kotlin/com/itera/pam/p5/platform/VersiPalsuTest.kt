package com.itera.pam.p5.platform

import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals

class VersiPalsuTest {
    @Test
    fun pemberitahuPalsuMenyimpanPesan() {
        val palsu = PemberitahuPalsu()
        palsu.tampilkan("Laporan #1: Diproses")
        palsu.tampilkan("Laporan #2: Selesai")
        assertEquals(listOf("Laporan #1: Diproses", "Laporan #2: Selesai"), palsu.pesan)
    }

    @Test
    fun pengambilFotoPalsuMengembalikanFotoContoh() = runBlocking {
        assertContentEquals(byteArrayOf(1, 2, 3), PengambilFotoPalsu().ambil())
    }
}
