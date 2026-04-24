package com.example.logismart

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PedidosFragment : Fragment(R.layout.fragment_pedidos) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerPedidos)

        // 🔥 Lista fake (simulando dados reais)
        val lista = listOf(
            Pedido("123", "Em trânsito"),
            Pedido("124", "Entregue"),
            Pedido("125", "Separação")
        )

        val adapter = PedidoAdapter(lista) { pedido ->

            val bundle = Bundle()
            bundle.putString("pedidoId", pedido.id)

            findNavController().navigate(
                R.id.action_pedidos_to_detalhe,
                bundle
            )
        }

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter
    }
}