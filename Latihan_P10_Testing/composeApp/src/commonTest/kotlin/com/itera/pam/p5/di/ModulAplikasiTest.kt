package com.itera.pam.p5.di

import com.itera.pam.p5.ai.AsistenGagal
import com.itera.pam.p5.ai.AsistenLaporan
import com.itera.pam.p5.data.SumberLaporan
import com.itera.pam.p5.data.SumberUji
import com.itera.pam.p5.ui.AsistenUiState
import com.itera.pam.p5.ui.AsistenViewModel
import com.itera.pam.p5.ui.FormLaporanViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

val modulUji = module {
    single<SumberLaporan> { SumberUji() }
    single<AsistenLaporan> { AsistenGagal() }
}

@OptIn(ExperimentalCoroutinesApi::class)
class ModulAplikasiTest : KoinTest {

    @BeforeTest
    fun mulai() {
        Dispatchers.setMain(StandardTestDispatcher())
        startKoin { modules(uiModule, modulUji) }
    }

    @AfterTest
    fun selesai() {
        stopKoin()
        Dispatchers.resetMain()
    }

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormLaporanViewModel>()
        assertFalse(vm.uiState.value.bisaKirim)
    }

    @Test
    fun asistenViewModelDirakitKoin() {
        val vm = get<AsistenViewModel>()
        assertEquals(AsistenUiState.Kosong, vm.ui.value)
    }
}
