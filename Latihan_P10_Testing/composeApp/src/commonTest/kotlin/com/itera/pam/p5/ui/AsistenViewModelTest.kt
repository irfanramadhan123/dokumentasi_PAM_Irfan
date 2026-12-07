package com.itera.pam.p5.ui

import com.itera.pam.p5.ai.AsistenGagal
import com.itera.pam.p5.ai.AsistenPalsu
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
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class AsistenViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @BeforeTest
    fun mulai() = Dispatchers.setMain(dispatcher)

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun awalnyaKosong() {
        val vm = AsistenViewModel(AsistenPalsu())
        assertEquals(AsistenUiState.Kosong, vm.ui.value)
    }

    @Test
    fun berhasilMenampilkanSaran() = runTest(dispatcher) {
        val vm = AsistenViewModel(AsistenPalsu())
        vm.minta("AC di GKU 1 mati")
        advanceUntilIdle()
        assertTrue(vm.ui.value is AsistenUiState.Saran)
    }

    @Test
    fun gagalMenampilkanPesanGagal() = runTest(dispatcher) {
        val vm = AsistenViewModel(AsistenGagal())
        vm.minta("apa saja")
        advanceUntilIdle()
        assertTrue(vm.ui.value is AsistenUiState.Gagal)
    }
}
