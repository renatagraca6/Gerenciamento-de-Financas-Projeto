
package com.example.navegacao.navigation

import com.example.navegacao.data.Financa
import com.example.navegacao.data.TipoFinanca

sealed class Telas {

    data object TelaHome: Telas()

    data class TelaCadastro(val financaEdicao: Financa? = null, val tipo: TipoFinanca) : Telas()
}


