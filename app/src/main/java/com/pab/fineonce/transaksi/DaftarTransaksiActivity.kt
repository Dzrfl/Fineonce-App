package com.pab.fineonce.transaksi

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.pab.fineonce.R
import com.pab.fineonce.adapter.TransaksiAdapter
import com.pab.fineonce.database.DatabaseHelper

class DaftarTransaksiActivity : AppCompatActivity() {

    private lateinit var rv: RecyclerView
    private lateinit var spinner: Spinner
    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daftar_transaksi)

        rv = findViewById(R.id.rvTransaksi)
        spinner = findViewById(R.id.spinnerFilter)
        db = DatabaseHelper(this)

        rv.layoutManager = LinearLayoutManager(this)

        val filterList = arrayOf("Semua", "Pemasukan", "Pengeluaran")
        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            filterList
        )

        loadData("Semua")

        spinner.onItemSelectedListener =
            object : android.widget.AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: android.widget.AdapterView<*>?,
                    view: android.view.View?,
                    position: Int,
                    id: Long
                ) {
                    loadData(filterList[position])
                }

                override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
            }
    }

    private fun loadData(tipe: String) {
        val data = db.getTransaksiByTipe(tipe)

        rv.adapter = TransaksiAdapter(data) { transaksi ->
            val intent = Intent(this, EditTransaksiActivity::class.java)
            intent.putExtra("ID_TRANSAKSI", transaksi.id)
            startActivity(intent)
        }
    }
}
