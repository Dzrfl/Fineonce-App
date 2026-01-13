package com.pab.fineonce.statistik

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate
import com.pab.fineonce.R
import com.pab.fineonce.database.DatabaseHelper

class StatistikActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_statistik)

        val pieChart = findViewById<PieChart>(R.id.pieChart)
        val db = DatabaseHelper(this)

        val pemasukan = db.getTotalPemasukan()
        val pengeluaran = db.getTotalPengeluaran()

        val entries = ArrayList<PieEntry>()

        if (pemasukan > 0) {
            entries.add(PieEntry(pemasukan.toFloat(), "Pemasukan"))
        }
        if (pengeluaran > 0) {
            entries.add(PieEntry(pengeluaran.toFloat(), "Pengeluaran"))
        }

        val dataSet = PieDataSet(entries, "Statistik Keuangan")
        dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList()
        dataSet.valueTextSize = 14f

        val data = PieData(dataSet)

        pieChart.data = data
        pieChart.description.isEnabled = false
        pieChart.centerText = "Ringkasan"
        pieChart.setEntryLabelTextSize(12f)
        pieChart.animateY(1000)
        pieChart.invalidate()
    }
}
