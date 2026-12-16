package com.example.planescapadas

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PlanDao {
    @Insert
    suspend fun insertar(plan: Plan): Long

    // TODO EXAMEN C1: sustituye la consulta provisional.
    @Query("SELECT * FROM planes WHERE userId = :uid OR userId = 'otro' ORDER BY id ASC")
    suspend fun listar(uid: String): List<Plan>

    // TODO EXAMEN C2: la consulta provisional no borra ninguna fila.
    @Query("DELETE FROM planes WHERE userId = :uid AND 1 = 0")
    suspend fun borrarTodos(uid: String): Int

    @Query("SELECT COUNT(*) FROM planes")
    suspend fun contar(): Int
}
