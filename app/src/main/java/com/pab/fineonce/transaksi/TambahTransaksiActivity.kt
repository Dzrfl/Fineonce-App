package com.pab.fineonce.transaksi

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.pab.fineonce.R
import com.pab.fineonce.database.DatabaseHelper
import java.util.*

class TambahTransaksiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_transaksi)

        val etJudul = findViewById<EditText>(R.id.etJudul)
        val etJumlah = findViewById<EditText>(R.id.etJumlah)
        val etTanggal = findViewById<EditText>(R.id.etTanggal)
        val spinnerTipe = findViewById<Spinner>(R.id.spinnerTipe)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        val db = DatabaseHelper(this)

        // Spinner
        val tipeList = arrayOf("Pemasukan", "Pengeluaran")
        spinnerTipe.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            tipeList
        )

        // DATE PICKER
        etTanggal.setOnClickListener {
            val calendar = Calendar.getInstance()

            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            DatePickerDialog(
                this,
                { _, y, m, d ->
                    val tanggal = "%02d-%02d-%04d".format(d, m + 1, y)
                    etTanggal.setText(tanggal)
                },
                year,
                month,
                day
            ).show()
        }

        // SIMPAN
        btnSimpan.setOnClickListener {
            val judul = etJudul.text.toString()
            val jumlah = etJumlah.text.toString()
            val tanggal = etTanggal.text.toString()
            val tipe = spinnerTipe.selectedItem.toString()

            if (judul.isEmpty() || jumlah.isEmpty() || tanggal.isEmpty()) {
                Toast.makeText(this, "Semua data wajib diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sukses = db.tambahTransaksi(
                judul,
                jumlah.toInt(),
                tipe,
                tanggal
            )

            if (sukses) {
                Toast.makeText(this, "Transaksi berhasil disimpan", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Gagal menyimpan transaksi", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
