package com.example.logismart

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class DetalhePedidoFragment : Fragment(R.layout.fragment_detalhe_pedido) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 🔥 Recebe o ID do pedido vindo da tela anterior
        val pedidoId = arguments?.getString("pedidoId")

        // 🔥 Mostra na tela
        val txtDetalhe = view.findViewById<TextView>(R.id.txtDetalhe)
        txtDetalhe.text = "Detalhes do pedido #$pedidoId"

        // 🔥 Navegação para rastreamento (opcional)
        view.setOnClickListener {
            findNavController().navigate(R.id.action_detalhe_to_rastreamento)
        }
    }
}