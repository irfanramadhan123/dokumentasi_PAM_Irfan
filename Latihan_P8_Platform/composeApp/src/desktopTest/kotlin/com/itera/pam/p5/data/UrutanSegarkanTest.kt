package com.itera.pam.p5.data

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.laporkampus.db.LaporKampusDb
import kotlin.test.Test

class UrutanSegarkanTest {
    // Server palsu: offline = true berarti mode pesawat (melempar exception)
    private fun apiSemua(offline: Boolean): List<Pair<String, String>> =
        if (offline) throw Exception("Tidak ada internet")
        else listOf("AC mati" to "GKU 1 R201", "Kursi patah" to "GKU 2 R305")

    private fun dbBaru(): LaporKampusDb {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        LaporKampusDb.Schema.create(driver)
        return LaporKampusDb(driver)
    }

    // Urutan benar: ambil dulu, baru hapus dan simpan
    private fun segarkan(db: LaporKampusDb, offline: Boolean) {
        val dariServer = apiSemua(offline)
        db.transaction {
            db.laporanQueries.hapusSemua()
            dariServer.forEachIndexed { i, (judul, lokasi) ->
                db.laporanQueries.simpan(i + 1L, judul, lokasi, "Baru", null)
            }
        }
    }

    // Urutan terbalik: hapus dulu, baru ambil
    private fun segarkanTerbalik(db: LaporKampusDb, offline: Boolean) {
        db.laporanQueries.hapusSemua()
        val dariServer = apiSemua(offline)
        dariServer.forEachIndexed { i, (judul, lokasi) ->
            db.laporanQueries.simpan(i + 1L, judul, lokasi, "Baru", null)
        }
    }

    private fun coba(nama: String, fungsi: (LaporKampusDb, Boolean) -> Unit) {
        val db = dbBaru()
        fungsi(db, false)
        println("$nama, online : ${db.laporanQueries.semua().executeAsList().map { it.judul }}")
        runCatching { fungsi(db, true) }
        println("$nama, offline: ${db.laporanQueries.semua().executeAsList().map { it.judul }}")
    }

    @Test
    fun bandingkanUrutan() {
        coba("Terbalik", ::segarkanTerbalik)
        coba("Benar   ", ::segarkan)
    }
}
