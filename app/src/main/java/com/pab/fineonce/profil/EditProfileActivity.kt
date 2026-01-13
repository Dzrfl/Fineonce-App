package com.pab.fineonce.profil

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.pab.fineonce.R
import com.pab.fineonce.database.DatabaseHelper
import com.pab.fineonce.utils.SessionManager

class EditProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val etNama = findViewById<EditText>(R.id.etNama)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        val session = SessionManager(this)
        val db = DatabaseHelper(this)

        etNama.setText(session.getNama())

        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString()
            val password = etPassword.text.toString()
            val email = session.getEmail() ?: ""

            if (nama.isEmpty()) {
                Toast.makeText(this, "Nama tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sukses = db.updateUser(
                nama,
                if (password.isEmpty()) null else password,
                email
            )

            if (sukses) {
                session.setLogin(nama, email)
                Toast.makeText(this, "Profil berhasil diperbarui", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Gagal update profil", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
