package com.example.pproyectout2

data class Message(val author: String, val body: String)

object SampleData {
    val conversationSample = listOf(
        Message("Ana", "¿Qué tal?"),
        Message("Luis", "Todo bien, gracias"),
        Message("Ana", "¿Has visto la nueva unidad de Compose?"),
        Message("Carlos", "Sí, muy buena"),
        Message("María", "Me encanta cómo se ven los temas oscuros")
    )
}