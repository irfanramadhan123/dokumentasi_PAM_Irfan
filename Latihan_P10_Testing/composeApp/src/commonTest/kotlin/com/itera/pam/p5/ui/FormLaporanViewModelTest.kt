package com.itera.pam.p5.ui

import com.itera.pam.p5.data.SumberUji
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

@OptIn(ExperimentalCoroutinesApi::class)
class FormLaporanViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @BeforeTest
    fun mulai() = Dispatchers.setMain(dispatcher)

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun kirimBerhasilMengosongkanForm() = runTest(dispatcher) {
        val sumber = SumberUji()
        val vm = FormLaporanViewModel(sumber)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1")

        vm.kirim()
        advanceUntilIdle()

        assertEquals(1, sumber.terkirim.size)
        assertEquals("", vm.uiState.value.judul)
        assertEquals("Laporan terkirim", vm.uiState.value.pesan)
    }

    @Test
    fun kirimGagalIsianTetapAda() = runTest(dispatcher) {
        val sumber = SumberUji(gagal = true)
        val vm = FormLaporanViewModel(sumber)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1")

        vm.kirim()
        advanceUntilIdle()

        assertEquals(0, sumber.terkirim.size)
        assertEquals("AC mati", vm.uiState.value.judul)
        assertFalse(vm.uiState.value.sedangMengirim)
        assertEquals("Gagal mengirim, coba lagi", vm.uiState.value.pesan)
    }
}
