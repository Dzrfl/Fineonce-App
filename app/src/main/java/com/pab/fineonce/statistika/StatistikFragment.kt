package com.pab.fineonce.statistika

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.pab.fineonce.R
import com.pab.fineonce.database.DatabaseHelper

class StatistikFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_statistik, container, false)

        val tvPemasukan = view.findViewById<TextView>(R.id.tvTotalPemasukan)
        val tvPengeluaran = view.findViewById<TextView>(R.id.tvTotalPengeluaran)
        val tvSaldoAkhir = view.findViewById<TextView>(R.id.tvSaldo)
        val pieChart = view.findViewById<PieChart>(R.id.pieChart)

        val db = DatabaseHelper(requireContext())
        val list = db.getSemuaTransaksi()

        var pemasukan = 0
        var pengeluaran = 0

        for (t in list) {
            if (t.tipe == "Pemasukan") pemasukan += t.jumlah
            else pengeluaran += t.jumlah
        }

        val saldo = pemasukan - pengeluaran

        tvPemasukan.text = "Rp $pemasukan"
        tvPengeluaran.text = "Rp $pengeluaran"
        tvSaldoAkhir.text = "Rp $saldo"

        // ===== PIE CHART =====
        val entries = ArrayList<PieEntry>()

        if (pemasukan > 0) {
            entries.add(PieEntry(pemasukan.toFloat(), "Pemasukan"))
        }
        if (pengeluaran > 0) {
            entries.add(PieEntry(pengeluaran.toFloat(), "Pengeluaran"))
        }

        val dataSet = PieDataSet(entries, "")
        dataSet.colors = listOf(Color.GREEN, Color.RED)
        dataSet.valueTextSize = 14f
        dataSet.valueTextColor = Color.WHITE

        val data = PieData(dataSet)

        pieChart.data = data
        pieChart.description.isEnabled = false
        pieChart.isDrawHoleEnabled = true
        pieChart.centerText = "Statistik"
        pieChart.setEntryLabelColor(Color.BLACK)
        pieChart.animateY(1000)
        pieChart.invalidate() // ⬅️ INI WAJIB

        return view
    }
}
