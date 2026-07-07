package com.example.navegacao.telas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.navegacao.data.Financa
import com.example.navegacao.data.FinancaDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FinancaViewModel(private val financaDao: FinancaDao) : ViewModel(){

    val listaDeFinancasState = financaDao.listarTodos().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun adicionarFinanca(financa: Financa){
        viewModelScope.launch {
            financaDao.inserir(financa)
        }
    }

    fun atualizarFinanca(financa: Financa){
        viewModelScope.launch {
            financaDao.atualizar(financa)
        }
    }

    fun deletarFinanca(financa: Financa){
        viewModelScope.launch {
            financaDao.deletar(financa)
        }
    }
}