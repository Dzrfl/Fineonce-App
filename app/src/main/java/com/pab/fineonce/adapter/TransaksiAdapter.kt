package com.pab.fineonce.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.pab.fineonce.R
import com.pab.fineonce.model.Transaksi

class TransaksiAdapter(
    private val list: MutableList<Transaksi>,
    private val onClick: (Transaksi) -> Unit
) : RecyclerView.Adapter<TransaksiAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvJudul: TextView = view.findViewById(R.id.tvJudul)
        val tvTanggal: TextView = view.findViewById(R.id.tvTanggal)
        val tvJumlah: TextView = view.findViewById(R.id.tvJumlah)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaksi, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val t = list[position]

        holder.tvJudul.text = t.judul
        holder.tvTanggal.text = t.tanggal

        if (t.tipe == "Pemasukan") {
            holder.tvJumlah.text = "+ Rp ${t.jumlah}"
            holder.tvJumlah.setTextColor(Color.GREEN)
        } else {
            holder.tvJumlah.text = "- Rp ${t.jumlah}"
            holder.tvJumlah.setTextColor(Color.RED)
        }

        holder.itemView.setOnClickListener {
            onClick(t)
        }
    }

    override fun getItemCount(): Int = list.size

    fun updateData(data: List<Transaksi>) {
        list.clear()
        list.addAll(data)
        notifyDataSetChanged()
    }
}
