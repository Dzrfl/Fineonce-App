package com.pab.fineonce.dashboard

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.pab.fineonce.R
import com.pab.fineonce.profil.ProfilFragment
import com.pab.fineonce.statistika.StatistikFragment
import com.pab.fineonce.transaksi.TransaksiFragment


class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.menu_dashboard -> loadFragment(HomeFragment())
                R.id.menu_transaksi -> loadFragment(TransaksiFragment())
                R.id.menu_statistik -> loadFragment(StatistikFragment())
                R.id.menu_profil -> loadFragment(ProfilFragment())
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }
}
