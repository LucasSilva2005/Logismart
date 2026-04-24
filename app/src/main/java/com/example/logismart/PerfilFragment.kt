package com.example.logismart

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class PerfilFragment : Fragment(R.layout.fragment_perfil) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 🔥 Botão para ir para Créditos
        val btnCreditos = view.findViewById<Button>(R.id.btnCreditos)

        btnCreditos.setOnClickListener {
            findNavController().navigate(R.id.action_perfil_to_creditos)
        }
    }
}