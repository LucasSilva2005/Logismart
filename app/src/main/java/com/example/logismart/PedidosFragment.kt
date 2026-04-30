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

        val lista = listOf(
            Pedido("12345", "Em trânsito", "Previsão: 20/05 - 14h", TipoStatus.EM_TRANSITO),
            Pedido("12310", "Separação", "Previsão: 21/05 - 09h", TipoStatus.SEPARACAO),
            Pedido("12290", "Entregue", "18/05 - 11h", TipoStatus.ENTREGUE)
        )

        // 🔥 FALTAVA ISSO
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