package com.pab.fineonce.profil

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.pab.fineonce.R
import com.pab.fineonce.auth.LoginActivity
import com.pab.fineonce.utils.SessionManager

class ProfilFragment : Fragment() {

    private lateinit var session: SessionManager

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val root = inflater.inflate(R.layout.fragment_profil, container, false)

        session = SessionManager(requireContext())

        val tvNama = root.findViewById<TextView>(R.id.tvNama)
        val tvEmail = root.findViewById<TextView>(R.id.tvEmail)
        val btnEdit = root.findViewById<Button>(R.id.btnEditProfil)
        val btnLogout = root.findViewById<Button>(R.id.btnLogout)

        tvNama.text = session.getNama()
        tvEmail.text = session.getEmail()

        btnEdit.setOnClickListener {
            startActivity(Intent(requireContext(), EditProfileActivity::class.java))
        }

        btnLogout.setOnClickListener {
            session.logout()
            val intent = Intent(requireContext(), LoginActivity::class.java)
            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        return root
    }
}
