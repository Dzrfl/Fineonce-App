package com.pab.fineonce.transaksi

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.pab.fineonce.R
import com.pab.fineonce.adapter.TransaksiAdapter
import com.pab.fineonce.database.DatabaseHelper

class TransaksiFragment : Fragment() {

    private lateinit var db: DatabaseHelper
    private lateinit var adapter: TransaksiAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_transaksi, container, false)

        db = DatabaseHelper(requireContext())

        val recycler = view.findViewById<RecyclerView>(R.id.rvTransaksi)
        val btnTambah = view.findViewById<FloatingActionButton>(R.id.btnTambah)

        recycler.layoutManager = LinearLayoutManager(requireContext())

        adapter = TransaksiAdapter(
            db.getSemuaTransaksi().toMutableList()
        ) { transaksi ->
            val intent = Intent(requireContext(), DetailTransaksiActivity::class.java)
            intent.putExtra("id", transaksi.id)
            startActivity(intent)
        }

        recycler.adapter = adapter

        btnTambah.setOnClickListener {
            startActivity(
                Intent(requireContext(), TambahTransaksiActivity::class.java)
            )
        }
        adapter = TransaksiAdapter(
            db.getSemuaTransaksi().toMutableList()
        ) { transaksi ->

            val intent = Intent(requireContext(), EditTransaksiActivity::class.java)
            intent.putExtra("ID_TRANSAKSI", transaksi.id) // 🔥 INI KUNCI
            startActivity(intent)
        }

        recycler.adapter = adapter


        return view
    }

    override fun onResume() {
        super.onResume()
        adapter.updateData(db.getSemuaTransaksi())
    }
}
