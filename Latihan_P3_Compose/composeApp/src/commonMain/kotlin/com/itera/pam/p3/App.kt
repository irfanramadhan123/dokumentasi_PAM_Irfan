package com.itera.pam.p3

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.latihan.Handson1Screen
import com.itera.pam.p3.latihan.Handson2Screen
import com.itera.pam.p3.latihan.Handson3Screen
import com.itera.pam.p3.solusi.Handson1ScreenSolusi
import com.itera.pam.p3.solusi.Handson2ScreenSolusi
import com.itera.pam.p3.solusi.Handson3ScreenSolusi
import com.itera.pam.p3.ui.SapaanPelapor
import com.itera.pam.p3.ui.TombolAksi
import com.itera.pam.p3.ui.LayarDaftar
import com.itera.pam.p3.ui.LayarBarisLokasi
import com.itera.pam.p3.ui.LayarFotoLaporan
import com.itera.pam.p3.ui.LayarUrutanModifier
import com.itera.pam.p3.ui.LayarKartuLaporan
import com.itera.pam.p3.ui.LayarLaporanAktif
import com.itera.pam.p3.ui.DaftarLaporan
import com.itera.pam.p3.ui.DaftarLaporanColumn
import com.itera.pam.p3.model.banyak
import com.itera.pam.p3.ui.LayarUlangi
import com.itera.pam.p3.model.contoh
import androidx.compose.foundation.layout.Arrangement

private enum class Screen(val label: String) {
    Menu("Menu"),
    Sapaan("SapaanPelapor"),
    Tombol("TombolAksi"),
    DaftarSpaced("LayarDaftar spacedBy"),
    DaftarBetween("LayarDaftar SpaceBetween"),
    DaftarCenter("LayarDaftar Center"),
    Lokasi("BarisLokasi weight"),
    Foto("FotoLaporan dan urutan Box"),
    Modif("Urutan modifier"),
    Kartu("KartuLaporan"),
    Aktif("Laporan belum Selesai"),
    DaftarColumn200("200 laporan Column + forEach"),
    DaftarLazy200("200 laporan LazyColumn"),
    Ulangi("Fungsi ulangi"),
    Latihan1("Latihan 1 - ProfileCard"), Solusi1("Solusi 1"),
    Latihan2("Latihan 2 - Login Form"), Solusi2("Solusi 2"),
    Latihan3("Latihan 3 - Product List"), Solusi3("Solusi 3"),
}

@Composable
fun App() {
    MaterialTheme {
        var screen by remember { mutableStateOf(Screen.Menu) }

        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .then(
                        if (screen.name.startsWith("Daftar") || screen == Screen.Latihan3 || screen == Screen.Solusi3) Modifier
                        else Modifier.verticalScroll(rememberScrollState())
                    )
            ) {
                if (screen != Screen.Menu) {
                    Button(onClick = { screen = Screen.Menu }) { Text("< Kembali ke Menu") }
                }
                when (screen) {
                    Screen.Menu -> {
                        Text("Hands-on Pertemuan 3")
                        Text("Compose Multiplatform Basics")
                        Screen.entries.filter { it != Screen.Menu }.forEach { s ->
                            Button(onClick = { screen = s }) { Text(s.label) }
                        }
                    }

                    Screen.Sapaan -> SapaanPelapor(nama = "Irfan")
                    Screen.Tombol -> TombolAksi(
                        onKirim = { println("Kirim laporan diklik") },
                        onSimpanDraf = { println("Simpan draf diklik") },
                        onBatal = { println("Batal diklik") }
                    )
                    Screen.DaftarSpaced -> LayarDaftar(contoh, Arrangement.spacedBy(12.dp))
                    Screen.DaftarBetween -> LayarDaftar(contoh, Arrangement.SpaceBetween)
                    Screen.DaftarCenter -> LayarDaftar(contoh, Arrangement.Center)
                    Screen.Lokasi -> LayarBarisLokasi()
                    Screen.Foto -> LayarFotoLaporan()
                    Screen.Modif -> LayarUrutanModifier()
                    Screen.Kartu -> LayarKartuLaporan()
                    Screen.Aktif -> LayarLaporanAktif()
                    Screen.DaftarColumn200 -> DaftarLaporanColumn(banyak)
                    Screen.Ulangi -> LayarUlangi()
                    Screen.DaftarLazy200 -> DaftarLaporan(banyak, onPilih = { println("Dipilih #${it.id}") })
                    Screen.Latihan1 -> Handson1Screen()
                    Screen.Solusi1 -> Handson1ScreenSolusi()
                    Screen.Latihan2 -> Handson2Screen()
                    Screen.Solusi2 -> Handson2ScreenSolusi()
                    Screen.Latihan3 -> Handson3Screen()
                    Screen.Solusi3 -> Handson3ScreenSolusi()
                }
            }
        }
    }
}
