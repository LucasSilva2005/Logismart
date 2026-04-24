package com.example.logismart

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment

class AssistenteFragment : Fragment(R.layout.fragment_assistente) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 🔥 Simulação básica de assistente (placeholder)
        view.setOnClickListener {
            Toast.makeText(requireContext(), "Assistente em desenvolvimento 🤖", Toast.LENGTH_SHORT).show()
        }
    }
}