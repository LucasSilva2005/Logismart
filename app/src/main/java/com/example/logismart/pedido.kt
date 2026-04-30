package com.example.logismart

data class Pedido(
    val id: String,
    val status: String,
    val previsao: String,
    val tipo: TipoStatus
)

enum class TipoStatus {
    EM_TRANSITO,
    SEPARACAO,
    ENTREGUE
}