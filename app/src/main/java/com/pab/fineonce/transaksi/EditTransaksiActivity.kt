package com.pab.fineonce.transaksi

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.pab.fineonce.R
import com.pab.fineonce.database.DatabaseHelper

class EditTransaksiActivity : AppCompatActivity() {

    private var transaksiId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_transaksi)

        val etJudul = findViewById<EditText>(R.id.etJudul)
        val etJumlah = findViewById<EditText>(R.id.etJumlah)
        val etTanggal = findViewById<EditText>(R.id.etTanggal)
        val spinner = findViewById<Spinner>(R.id.spinnerTipe)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)
        val btnHapus = findViewById<Button>(R.id.btnHapus)

        val db = DatabaseHelper(this)

        // SPINNER
        val tipeList = arrayOf("Pemasukan", "Pengeluaran")
        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            tipeList
        )

        // ✅ AMBIL ID SEKALI SAJA
        transaksiId = intent.getIntExtra("ID_TRANSAKSI", -1)
        if (transaksiId == -1) {
            Toast.makeText(this, "Data tidak valid", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val data = db.getTransaksiById(transaksiId)
        if (data == null) {
            Toast.makeText(this, "Data tidak ditemukan", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // SET DATA
        etJudul.setText(data.judul)
        etJumlah.setText(data.jumlah.toString())
        etTanggal.setText(data.tanggal)
        spinner.setSelection(if (data.tipe == "Pemasukan") 0 else 1)

        // UPDATE
        btnUpdate.setOnClickListener {
            db.updateTransaksi(
                transaksiId,
                etJudul.text.toString(),
                etJumlah.text.toString().toInt(),
                spinner.selectedItem.toString(),
                etTanggal.text.toString()
            )
            Toast.makeText(this, "Transaksi diperbarui", Toast.LENGTH_SHORT).show()
            finish()
        }

        // HAPUS
        btnHapus.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Hapus transaksi?")
                .setMessage("Data tidak bisa dikembalikan")
                .setPositiveButton("Hapus") { _, _ ->
                    db.deleteTransaksi(transaksiId)
                    Toast.makeText(this, "Transaksi dihapus", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .setNegativeButton("Batal", null)
                .show()
        }
    }
}
