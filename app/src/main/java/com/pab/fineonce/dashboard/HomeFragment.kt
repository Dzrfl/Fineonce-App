package com.pab.fineonce.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.pab.fineonce.R
import com.pab.fineonce.database.DatabaseHelper
import com.pab.fineonce.transaksi.TambahTransaksiActivity
import java.text.NumberFormat
import java.util.Locale

class HomeFragment : Fragment() {

    private lateinit var db: DatabaseHelper

    private lateinit var tvSaldo: TextView
    private lateinit var tvPemasukan: TextView
    private lateinit var tvPengeluaran: TextView
    private lateinit var tvRingkasan: TextView
    private lateinit var btnTambah: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_home, container, false)

        db = DatabaseHelper(requireContext())

        // === INIT VIEW ===
        tvSaldo = view.findViewById(R.id.tvSaldo)
        tvPemasukan = view.findViewById(R.id.tvPemasukan)
        tvPengeluaran = view.findViewById(R.id.tvPengeluaran)
        tvRingkasan = view.findViewById(R.id.tvRingkasan)
        btnTambah = view.findViewById(R.id.btnTambah)

        btnTambah.setOnClickListener {
            startActivity(
                Intent(requireContext(), TambahTransaksiActivity::class.java)
            )
        }

        updateDashboard()

        return view
    }

    override fun onResume() {
        super.onResume()
        updateDashboard()
    }

    // ================= DASHBOARD LOGIC =================

    private fun updateDashboard() {
        val pemasukan = db.getTotalPemasukan()
        val pengeluaran = db.getTotalPengeluaran()
        val saldo = pemasukan - pengeluaran

        val formatRupiah = NumberFormat.getCurrencyInstance(
            Locale("in", "ID")
        )

        tvSaldo.text = formatRupiah.format(saldo)
        tvPemasukan.text = formatRupiah.format(pemasukan)
        tvPengeluaran.text = formatRupiah.format(pengeluaran)

        tvRingkasan.text =
            if (pemasukan == 0 && pengeluaran == 0) {
                "Belum ada transaksi"
            } else {
                "Saldo aktif dan tercatat"
            }
    }
}
