package com.itera.pam.p5.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.itera.pam.p5.model.Laporan
import com.itera.pam.p5.model.StatusLaporan
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.db.LaporanEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val api: LaporanApi
) {
    private val q = db.laporanQueries

    fun pantauSemua(): Flow<List<Laporan>> =
        q.semua().asFlow()
            .mapToList(Dispatchers.Default)
            .map { daftar -> daftar.map { it.keLaporan() } }

    suspend fun segarkan() {
        val dariServer = api.semua()
        db.transaction {
            q.hapusSemua()
            dariServer.forEach {
                q.simpan(it.id.toLong(), it.judul, it.lokasi, it.status, it.petugas)
            }
        }
    }
}

private fun LaporanEntity.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai("")
        else -> StatusLaporan.Baru
    }
)
