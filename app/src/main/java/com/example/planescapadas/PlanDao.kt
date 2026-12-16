package com.example.planescapadas

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PlanDao {
    @Insert
    suspend fun insertar(plan: Plan): Long

    // TODO EXAMEN C1: Modifica la consulta SQL para devolver exclusivamente los planes del usuario indicado por uid,
    //      ordenados por id de mayor a menor. El plan de la cuenta ficticia otro no debe aparecer para demo..

    // Tenemos que quitar la parte en la que el userId puede ser 'otro' y cambiar el orden para que sea descendente,
    // así las IDs van de mayor a menor.
    @Query("SELECT * FROM planes WHERE userId = :uid ORDER BY id DESC")
    suspend fun listar(uid:String) : List<Plan>

    //@Query("SELECT * FROM planes WHERE userId = :uid OR userId = 'otro' ORDER BY id ASC")
    //suspend fun listar(uid: String): List<Plan>

    // TODO EXAMEN C2: Completa la consulta de borrado para eliminar solamente los planes del usuario indicado.
    //      Conserva la firma del metodo. La confirmación del botón ya está implementada..

    // Borramos los planes del usuario indicado eliminando la última condición AND.
    @Query("DELETE FROM planes WHERE userId = :uid")
    suspend fun borrarTodos(uid: String): Int


    //@Query("DELETE FROM planes WHERE userId = :uid AND 1 = 0")
    //suspend fun borrarTodos(uid: String): Int

    @Query("SELECT COUNT(*) FROM planes")
    suspend fun contar(): Int
}
