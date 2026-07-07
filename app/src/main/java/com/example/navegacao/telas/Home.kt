package com.example.navegacao.telas

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Facebook
import androidx.compose.material.icons.filled.Language
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navegacao.R
import com.example.navegacao.data.Financa
import com.example.navegacao.data.TipoFinanca
import com.example.navegacao.navigation.Telas
import com.example.navegacao.ui.theme.DarkBeige

@Composable
fun CardFinancas(
    financa: Financa,
    onEditarClick: () -> Unit,
    onDeletarClick: () -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color.DarkGray, RoundedCornerShape(8.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
    if (financa.tipo == TipoFinanca.RECEITA){
        Text(text = "Receita", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0, 145, 51))
        Text(text = "R$ ${financa.valor}", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0, 145, 51))
        Text(text = financa.categoria, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Text(text = financa.descricao, fontSize = 16.sp)
    }
    else{
        Text(text = "Despesa", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Red)
        Text(text = "R$ ${financa.valor}", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.Red)
        Text(text = financa.categoria, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        Text(text = financa.descricao, fontSize = 16.sp)
    }


        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onEditarClick) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Editar",
                        tint = Color.Gray
                    )
                }

                IconButton(onClick = onDeletarClick) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Deletar",
                        tint = Color.Red.copy(alpha = 0.6f)
                    )
                }
            }
        }


    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaHome(
    backStack: SnapshotStateList<Telas>,
    listaDeFinancas: SnapshotStateList<Financa>,
    onEditarClick: (Financa) -> Unit,
    onDeletarClick: (Financa) -> Unit
){
    val saldo = listaDeFinancas.sumOf {
        if (it.tipo == TipoFinanca.RECEITA) {
            it.valor
        }
        else{
            -it.valor
        }
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Minhas finanças", color = Color.White)
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkBeige)


            )
        },
        bottomBar = {
            BottomAppBar(containerColor = DarkBeige,
                contentPadding = PaddingValues(horizontal = 12.dp)
            ) {

            }
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Saldo: R$ %.2f".format(saldo),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 24.dp)
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {
                        backStack.add(Telas.TelaCadastro(tipo = TipoFinanca.RECEITA))
                    }
                ) {
                    Text(text = "Cadastrar Receita")
                }
                Button(
                    onClick = {
                        backStack.add(Telas.TelaCadastro(tipo =  TipoFinanca.DESPESA))
                    }
                ) {
                    Text(text = "Cadastrar Despesa")
                }
            }
            LazyColumn (
                modifier = Modifier
                    .weight(1f),
                contentPadding = PaddingValues(vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(listaDeFinancas){ item ->
                    CardFinancas (
                        financa = item,
                        onEditarClick = {onEditarClick(item)},
                        onDeletarClick = {onDeletarClick(item)},

                        )
                }
            }
        }


    }

}
