package com.pab.fineonce.model

data class Transaksi(
    val id: Int,
    val judul: String,
    val jumlah: Int,
    val tipe: String,
    val tanggal: String
)

