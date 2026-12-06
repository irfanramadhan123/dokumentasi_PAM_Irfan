package com.itera.pam.p5.data

import id.ac.itera.laporkampus.db.LaporKampusDb
import kotlin.test.Test

class CobaSimpanTest {
    @Test
    fun simpanDuaKaliLaluCetak() {
        val db = LaporKampusDb(DriverFactory().createDriver())
        val q = db.laporanQueries
        q.hapusSemua()

        q.simpan(7, "AC mati", "GKU 1 R201", "Diproses", "Pak Joko")
        q.simpan(8, "Kursi patah", "GKU 2 R305", "Baru", null)

        q.semua().executeAsList().forEach { println(it) }
    }
}
