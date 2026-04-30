package com.example.logismart

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class PedidoAdapter(
    private val lista: List<Pedido>,
    private val onClick: (Pedido) -> Unit
) : RecyclerView.Adapter<PedidoAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtId: TextView = view.findViewById(R.id.txtId)
        val txtStatus: TextView = view.findViewById(R.id.txtStatus)
        val txtPrevisao: TextView = view.findViewById(R.id.txtPrevisao)
        val imgIcon: ImageView = view.findViewById(R.id.imgIcon)
        val iconBg: FrameLayout = view.findViewById(R.id.iconBg)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pedido, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val pedido = lista[position]
        val context = holder.itemView.context

        // Texto
        holder.txtId.text = "#${pedido.id}"
        holder.txtStatus.text = pedido.status
        holder.txtPrevisao.text = pedido.previsao

        // 🔥 LÓGICA VISUAL INTELIGENTE
        when (pedido.tipo) {

            TipoStatus.EM_TRANSITO -> {
                holder.imgIcon.setImageResource(R.drawable.baseline_directions_car_24)

                holder.iconBg.backgroundTintList =
                    ContextCompat.getColorStateList(context, R.color.blue_light)

                holder.txtStatus.setTextColor(
                    ContextCompat.getColor(context, R.color.blue)
                )
            }

            TipoStatus.SEPARACAO -> {
                holder.imgIcon.setImageResource(R.drawable.baseline_directions_car_24)

                holder.iconBg.backgroundTintList =
                    ContextCompat.getColorStateList(context, R.color.orange_light)

                holder.txtStatus.setTextColor(
                    ContextCompat.getColor(context, R.color.orange)
                )
            }

            TipoStatus.ENTREGUE -> {
                holder.imgIcon.setImageResource(R.drawable.baseline_check_box_24)

                holder.iconBg.backgroundTintList =
                    ContextCompat.getColorStateList(context, R.color.green_light)

                holder.txtStatus.setTextColor(
                    ContextCompat.getColor(context, R.color.green)
                )
            }
        }

        // Clique
        holder.itemView.setOnClickListener {
            onClick(pedido)
        }
    }

    override fun getItemCount(): Int = lista.size
}