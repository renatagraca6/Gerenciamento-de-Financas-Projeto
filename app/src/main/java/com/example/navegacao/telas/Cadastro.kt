package com.example.navegacao.telas

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.navegacao.data.Financa
import com.example.navegacao.data.TipoFinanca
import com.example.navegacao.navigation.Telas
import com.example.navegacao.ui.theme.DarkBeige
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaCadastro(
    backStack: SnapshotStateList<Telas>,
    financaEdicao: Financa? = null,
    onSalvarClick: (Financa) -> Unit,
    tipo: TipoFinanca
){
    // Estados para capturar o que o usuário digita
    val categorias = listOf(
        "Alimentação",
        "Lazer",
        "Transporte",
        "Outro"
    )
    var categoria by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var valor by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }


    val context = LocalContext.current

    LaunchedEffect(financaEdicao) {
        financaEdicao?.let { financa ->
            categoria = financa.categoria
            valor = financa.valor.toString()
            descricao = financa.descricao
        }
    }

    Scaffold (
        topBar = {
            TopAppBar(

                    title = { Text(text = if (tipo == TipoFinanca.RECEITA) {
                        if (financaEdicao == null) {
                            "Cadastrar nova receita"
                        } else {
                            "Editar Receita"
                        }
                    }
                        else {
                        if (financaEdicao == null) {
                            "Cadastrar nova despesa"
                        } else {
                            "Editar Despesa"
                        }
                        }, color = Color.White)} ,
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = DarkBeige)
            )
        }
    ) {padding ->
        Column (
            modifier = Modifier.fillMaxSize().padding(top = padding.calculateTopPadding()).padding(horizontal = 16.dp, vertical = 24.dp).verticalScroll(
                rememberScrollState()
            ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = {expanded = !expanded}
            ) {
                OutlinedTextField(
                    value = categoria,
                    onValueChange = {},
                    readOnly = true,
                    label = {Text("Categoria")},
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded=expanded)
                    },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = {expanded=false}
                ) {
                    categorias.forEach { item ->
                        DropdownMenuItem(
                            text = {Text(item)},
                            onClick = {
                                categoria = item
                                expanded = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = valor,
                onValueChange = {valor = it}, label = {Text("Valor (ex: 99.90)")},
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
            )

            OutlinedTextField(
                value = descricao,
                onValueChange = {descricao = it}, label = {Text("Insira a descrição")},
                modifier = Modifier.fillMaxWidth(), minLines = 5
            )

            Button(
                onClick = {
                if (categoria.isNotEmpty() && valor.isNotEmpty()){
                    val financaFinal = Financa(
                        id = financaEdicao?.id ?: 0,
                        categoria = categoria,
                        valor = valor.toDouble(),
                        descricao = descricao,
                        tipo = tipo
                    )

                    onSalvarClick(financaFinal)
                    backStack.removeAt(backStack.size -1)
                }
            }, modifier = Modifier.width(200.dp).height(50.dp)
            ) {

                Text(if (tipo == TipoFinanca.RECEITA) { if (financaEdicao == null){"Salvar Receita"}else {"Editar Receita"}} else{if (financaEdicao == null){"Salvar Despesa"}else {"Editar Despesa"}} )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    if (backStack.isNotEmpty()) {
                        backStack.removeAt(backStack.size - 1)
                    }
                }, modifier = Modifier.width(200.dp).height(50.dp)
            ) {
                Text(text = "Cancelar")
            }

            Spacer(modifier = Modifier.height(32.dp))

        }
    }

}


