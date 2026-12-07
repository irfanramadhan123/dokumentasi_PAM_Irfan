package com.itera.pam.p5.platform

interface PengambilFoto {
    suspend fun ambil(): ByteArray?
}

class PengambilFotoPalsu : PengambilFoto {
    override suspend fun ambil(): ByteArray? = byteArrayOf(1, 2, 3)
}
