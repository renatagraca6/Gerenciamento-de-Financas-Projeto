package com.example.navegacao.data

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class TipoFinanca{
    RECEITA,
    DESPESA
}
@Entity
data class Financa(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val categoria: String,
    val valor: Double,
    val descricao: String,
    val tipo: TipoFinanca

)



/*
data class Produto(
    val nome: String,
    val preco: String,
    val imagemId: Any,
    val descricao: String
)

 */