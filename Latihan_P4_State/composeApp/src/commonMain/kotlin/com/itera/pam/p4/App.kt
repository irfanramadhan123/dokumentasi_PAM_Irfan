package com.itera.pam.p4

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p4.ui.FormLaporan
import com.itera.pam.p4.ui.FormLaporanRemember
import com.itera.pam.p4.ui.FormLaporanTanpaRemember
import com.itera.pam.p4.ui.FormRotasi
import com.itera.pam.p4.ui.TigaGaya
import com.itera.pam.p4.ui.FormLaporanHoisting
import com.itera.pam.p4.ui.FormLaporanSalah
import com.itera.pam.p4.ui.FormLaporanScreen
import com.itera.pam.p4.ui.LaporApp

private enum class Screen(val label: String) {
    Menu("Menu"),
    Biasa("FormLaporan variabel biasa"),
    Remember("remember + mutableStateOf"),
    TanpaRemember("mutableStateOf tanpa remember"),
    Rotasi("Uji rotasi"),
    TigaGaya("Tiga gaya state"),
    Hoisting("KolomTeks + Kosongkan"),
    Salah("Kesalahan: remember di KolomTeks"),
    ViewModel("FormLaporan dengan ViewModel"),
    Daftar("Form dan layar daftar"),
}

@Composable
fun App() {
    MaterialTheme {
        var screen by rememberSaveable { mutableStateOf(Screen.Menu) }

        Surface(modifier = Modifier.fillMaxSize()) {
            Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                if (screen != Screen.Menu) {
                    Button(onClick = { screen = Screen.Menu }) { Text("< Kembali ke Menu") }
                }
                when (screen) {
                    Screen.Menu -> {
                        Text("Latihan Pertemuan 4")
                        Text("State dan MVVM")
                        Screen.entries.filter { it != Screen.Menu }.forEach { s ->
                            Button(onClick = { screen = s }) { Text(s.label) }
                        }
                    }
                    Screen.Biasa -> FormLaporan()
                    Screen.Remember -> FormLaporanRemember()
                    Screen.TanpaRemember -> FormLaporanTanpaRemember()
                    Screen.Rotasi -> FormRotasi()
                    Screen.TigaGaya -> TigaGaya()
                    Screen.Hoisting -> FormLaporanHoisting()
                    Screen.Salah -> FormLaporanSalah()
                    Screen.ViewModel -> FormLaporanScreen()
                    Screen.Daftar -> LaporApp()
                }
            }
        }
    }
}
