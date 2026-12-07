package com.itera.pam.p5.ui

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FormLaporanUiStateTest {

    @Test
    fun formKosongTidakBisaKirim() {
        val state = FormLaporanUiState()
        val hasil = state.bisaKirim
        assertFalse(hasil)
    }

    @Test
    fun lokasiHanyaSpasiTidakBisaKirim() {
        val state = FormLaporanUiState(judul = "AC mati", lokasi = "   ")
        val hasil = state.bisaKirim
        assertFalse(hasil)
    }

    @Test
    fun judulDanLokasiTerisiBisaKirim() {
        val state = FormLaporanUiState(judul = "AC mati", lokasi = "GKU 1")
        val hasil = state.bisaKirim
        assertTrue(hasil)
    }

    @Test
    fun sedangMengirimTidakBisaKirimLagi() {
        val state = FormLaporanUiState(judul = "AC mati", lokasi = "GKU 1", sedangMengirim = true)
        val hasil = state.bisaKirim
        assertFalse(hasil)
    }
}
