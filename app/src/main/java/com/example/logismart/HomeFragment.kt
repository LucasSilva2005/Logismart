package com.example.logismart

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 🔥 Clique na tela inteira (teste rápido de navegação)
        view.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_pedidos)
        }
    }
}