package com.example.logismart

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class DetalhePedidoFragment : Fragment(R.layout.fragment_detalhe_pedido) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 🔥 Recebe o ID do pedido
        val pedidoId = arguments?.getString("pedidoId") ?: "0000"

        // 🔙 Botão voltar
        val btnBack = view.findViewById<ImageView>(R.id.btnBack)
        btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        // 📍 Botão rastrear
        val btnRastrear = view.findViewById<LinearLayout>(R.id.btnRastrear)
        btnRastrear.setOnClickListener {
            findNavController().navigate(R.id.action_detalhe_to_rastreamento)
        }

        // 📅 Botão reagendar (placeholder)
        val btnReagendar = view.findViewById<LinearLayout>(R.id.btnReagendar)
        btnReagendar.setOnClickListener {
            // TODO: implementar ação
        }

        // ❌ Botão cancelar (placeholder)
        val btnCancelar = view.findViewById<LinearLayout>(R.id.btnCancelar)
        btnCancelar.setOnClickListener {
            // TODO: implementar ação
        }

        // 🤖 Botão assistente (placeholder)
        val btnAssistente = view.findViewById<LinearLayout>(R.id.btnAssistente)
        btnAssistente.setOnClickListener {
            // TODO: implementar ação
        }
    }
}