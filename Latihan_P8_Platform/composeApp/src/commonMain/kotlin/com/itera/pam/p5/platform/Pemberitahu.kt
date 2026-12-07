package com.itera.pam.p5.platform

interface Pemberitahu {
    fun tampilkan(pesan: String)
}

class PemberitahuPalsu : Pemberitahu {
    val pesan = mutableListOf<String>()

    override fun tampilkan(pesan: String) {
        this.pesan.add(pesan)
    }
}
