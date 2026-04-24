package com.example.logismart

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class RastreamentoFragment : Fragment(R.layout.fragment_rastreamento) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 🔥 Simulação de rastreamento
        val txtStatus = view.findViewById<TextView>(R.id.txtRastreamento)

        txtStatus.text = """
            📦 Pedido em trânsito
            
            • Saiu do centro de distribuição
            • Em rota de entrega
            • Previsão: Hoje até 18h
        """.trimIndent()
    }
}