package com.example.planescapadas

import kotlinx.coroutines.delay

class CatalogoRepository(private val api: CatalogoApi = CatalogoServicio.api) {
    suspend fun buscar(consulta: String, uid: String): List<Plan> {
        delay(700) // Demora de demostración para que se aprecie el estado de carga.

        return api.buscar(consulta).map { dto ->

            // TODO EXAMEN D1: Convierte cada PlanDto recibido por Retrofit a Plan utilizando correctamente los campos city e
            //      image. Mantén el título, el usuario y el id local por defecto.
            //      El servicio de prueba ya está implementado..

            // Añadimos los campos al plan y lo devolvemos.
            Plan(
                titulo = dto.title,
                ciudad = dto.city,
                fotoUrl = dto.image,
                userId = uid
            )
        }
    }
}
