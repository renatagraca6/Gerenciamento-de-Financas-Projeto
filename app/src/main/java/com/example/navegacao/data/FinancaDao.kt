package com.example.navegacao.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface FinancaDao{
    @Query("SELECT * FROM financa")
    fun listarTodos(): Flow<List<Financa>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(financa: Financa)

    @Delete
    suspend fun deletar(financa: Financa)

    @Update
    suspend fun atualizar(financa: Financa)
}

