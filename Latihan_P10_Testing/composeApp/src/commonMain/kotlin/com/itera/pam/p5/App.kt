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
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.itera.pam.p5.nav.RuteAsisten
import com.itera.pam.p5.nav.RuteBeranda
import com.itera.pam.p5.nav.RuteDetail
import com.itera.pam.p5.nav.RuteForm
import com.itera.pam.p5.nav.RuteProfil
import com.itera.pam.p5.nav.TAB
import com.itera.pam.p5.nav.pindahTab
import com.itera.pam.p5.di.dataModule
import com.itera.pam.p5.di.uiModule
import com.itera.pam.p5.ui.AsistenViewModel
import com.itera.pam.p5.ui.DetailViewModel
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import com.itera.pam.p5.ui.LayarAsisten
import com.itera.pam.p5.ui.FormLaporanScreen
import com.itera.pam.p5.ui.LayarDaftar
import com.itera.pam.p5.ui.LayarDetail

@Composable
fun App() {
    KoinApplication(application = { modules(dataModule, uiModule) }) {
        MaterialTheme {
            LaporKampusApp()
        }
    }
}

@Composable
fun LaporKampusApp() {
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
                LayarDaftar(
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = koinViewModel<DetailViewModel> { parametersOf(id) }
                val state by vm.uiState.collectAsState()
                LayarDetail(state, kembali = { nav.popBackStack() }, ubahStatus = vm::ubahStatus)
            }
            composable<RuteForm> {
                FormLaporanScreen(selesai = { nav.popBackStack() })
            }
            composable<RuteAsisten> {
                val vm = koinViewModel<AsistenViewModel>()
                LayarAsisten(vm)
            }
            composable<RuteProfil> { Text("Profil") }
        }
    }
}
