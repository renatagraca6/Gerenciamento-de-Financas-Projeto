package com.example.navegacao.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.navegacao.data.Financa
import com.example.navegacao.data.TipoFinanca
import com.example.navegacao.telas.FinancaViewModel
import com.example.navegacao.telas.TelaCadastro
import com.example.navegacao.telas.TelaDetalhes
import com.example.navegacao.telas.TelaHome

@Composable
fun SetupNavigation(viewModel: FinancaViewModel){
    val backStack = rememberSaveable { mutableStateListOf<Telas>(Telas.TelaHome) }

    val financas by viewModel.listaDeFinancasState.collectAsState()

    NavDisplay(
        backStack = backStack,
        onBack = {backStack.removeLastOrNull()},
        entryProvider = entryProvider {

            entry<Telas.TelaHome> {
                val snapshotList = remember(financas) {
                    mutableStateListOf<Financa>().apply { addAll(financas) }
                }


                TelaHome(
                    backStack = backStack,
                    listaDeFinancas = snapshotList,

                    onDeletarClick = { financa ->
                        viewModel.deletarFinanca(financa)
                    },
                    onEditarClick = { financa ->
                        backStack.add(
                            Telas.TelaCadastro(
                                financaEdicao = financa,
                                tipo = financa.tipo
                            )
                        )
                    }
                )
            }

            entry <Telas.TelaCadastro>{ backStackEntry ->

                val financaParaEditar = backStackEntry.financaEdicao

                TelaCadastro(
                    backStack = backStack,
                    financaEdicao = financaParaEditar,
                    tipo = backStackEntry.tipo,
                    onSalvarClick = { novaFinanca ->
                        if (financaParaEditar == null) {
                            viewModel.adicionarFinanca(novaFinanca)
                        } else {
                            viewModel.atualizarFinanca(novaFinanca)
                        }
                    },

                )
            }



        }
    )
}


















