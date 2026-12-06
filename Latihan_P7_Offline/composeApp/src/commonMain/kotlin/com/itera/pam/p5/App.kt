package com.itera.pam.p5

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.itera.pam.p5.data.DriverFactory
import com.itera.pam.p5.data.LaporanApi
import com.itera.pam.p5.data.Sumber
import com.itera.pam.p5.data.SumberLaporanJaringan
import com.itera.pam.p5.data.SumberLaporanOffline
import com.itera.pam.p5.data.buatClient
import com.itera.pam.p5.model.Laporan
import com.itera.pam.p5.nav.RuteAsisten
import com.itera.pam.p5.nav.RuteBeranda
import com.itera.pam.p5.nav.RuteDetail
import com.itera.pam.p5.nav.RuteForm
import com.itera.pam.p5.nav.RuteProfil
import com.itera.pam.p5.nav.TAB
import com.itera.pam.p5.nav.pindahTab
import com.itera.pam.p5.ui.DetailViewModel
import com.itera.pam.p5.ui.FormLaporanScreen
import com.itera.pam.p5.ui.FormLaporanViewModel
import com.itera.pam.p5.ui.DaftarScreen
import com.itera.pam.p5.ui.DaftarViewModel
import com.itera.pam.p5.ui.LayarDetail
import id.ac.itera.laporkampus.db.LaporKampusDb

@Composable
fun App(driverFactory: DriverFactory) {
    val db = remember { LaporKampusDb(driverFactory.createDriver()) }
    MaterialTheme {
        LaporKampusApp(db)
    }
}

@Composable
fun LaporKampusApp(db: LaporKampusDb) {
    val api = remember { LaporanApi(buatClient()) }
    val sumber: Sumber<Laporan> = remember { SumberLaporanJaringan(api) }
    val offline = remember { SumberLaporanOffline(db, api) }
    val nav = rememberNavController()
    Scaffold(bottomBar = {
        NavigationBar {
            val entry by nav.currentBackStackEntryAsState()
            TAB.forEach { tab ->
                NavigationBarItem(
                    selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                    onClick = { pindahTab(nav, tab.rute) },
                    icon = { Icon(tab.ikon, contentDescription = null) },
                    label = { Text(tab.label) }
                )
            }
        }
    }) { padding ->
        NavHost(nav, startDestination = RuteBeranda, modifier = Modifier.padding(padding)) {
            composable<RuteBeranda> {
                DaftarScreen(
                    vm = viewModel { DaftarViewModel(offline) },
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel { DetailViewModel(id) }
                val state by vm.uiState.collectAsState()
                LayarDetail(state, kembali = { nav.popBackStack() }, ubahStatus = vm::ubahStatus)
            }
            composable<RuteForm> {
                FormLaporanScreen(
                    selesai = { nav.popBackStack() },
                    vm = viewModel { FormLaporanViewModel(sumber, db.drafQueries) }
                )
            }
            composable<RuteAsisten> { Text("Asisten AI, diisi di Modul 9") }
            composable<RuteProfil> { Text("Profil") }
        }
    }
}
