package com.pab.fineonce.profil

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.pab.fineonce.R
import com.pab.fineonce.auth.LoginActivity
import com.pab.fineonce.utils.SessionManager

class ProfilActivity : AppCompatActivity() {

    private lateinit var session: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        session = SessionManager(this)

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val btnEdit = findViewById<Button>(R.id.btnEditProfil)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        tvNama.text = session.getNama()
        tvEmail.text = session.getEmail()

        btnEdit.setOnClickListener {
            startActivity(Intent(this, EditProfileActivity::class.java))
        }

        // 🔥 LOGOUT FIX
        btnLogout.setOnClickListener {
            session.logout()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()

        // 🔒 kalau sudah logout, jangan tampilkan profil
        if (!session.isLogin()) {
            finish()
            return
        }

        findViewById<TextView>(R.id.tvNama).text = session.getNama()
        findViewById<TextView>(R.id.tvEmail).text = session.getEmail()
    }
}
