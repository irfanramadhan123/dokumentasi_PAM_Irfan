package com.itera.pam.p5.di

import com.itera.pam.p5.ai.AsistenGemini
import com.itera.pam.p5.ai.AsistenLaporan
import com.itera.pam.p5.ai.buatHttpClient
import com.itera.pam.p5.ai.kunciGemini
import com.itera.pam.p5.data.SumberLaporan
import com.itera.pam.p5.data.SumberLaporanLokal
import com.itera.pam.p5.ui.AsistenViewModel
import com.itera.pam.p5.ui.DetailViewModel
import com.itera.pam.p5.ui.FormLaporanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {
    single { buatHttpClient() }
    single<SumberLaporan> { SumberLaporanLokal() }
    single<AsistenLaporan> { AsistenGemini(get(), kunciGemini()) }
}

val uiModule = module {
    viewModel { FormLaporanViewModel(get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id) }
}
