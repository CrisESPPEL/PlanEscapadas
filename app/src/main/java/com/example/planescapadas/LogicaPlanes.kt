package com.example.planescapadas

object LogicaPlanes {
    fun esValido(titulo: String, ciudad: String): Boolean {

        // TODO EXAMEN A1: Un plan solo es válido si el título, sin espacios al principio ni al final, tiene al menos 3 caracteres
        //        y la ciudad no está vacía ni formada únicamente por espacios. Devuelve un booleano. El botón
        //        Guardar ya usa esta función.

        if (titulo.trim().length < 3 || ciudad.trim().isEmpty()) {
            // Devolvemos false en caso de que no cumpla los requisitos, lo que hace el plan no sea válido.
            return false
        }
        // Si es válido se devuelve true, lo que indica que el plan es válido.
        return true
    }

    fun filtrar(planes: List<Plan>, consulta: String): List<Plan> {

        // TODO EXAMEN A2: Devuelve los planes cuyo título o ciudad contenga el texto introducido. Ignora mayúsculas y
        //        minúsculas y los espacios de los extremos de la búsqueda. Si no se escribe nada, muestra
        //        todos los planes recibidos. No modifiques la lista original.

        // Creamos la lista mutable que almacenará los planes que cumplan con la condición.
        val planesFiltrados = mutableListOf<Plan>()

        // Verificamos por cada plan en la lista de planes si contiene la consulta filtrada, si la tiene, lo añadimos.
        for (plan in planes) {
            if (plan.titulo.contains(consulta, ignoreCase = true) || plan.ciudad.contains(consulta, ignoreCase = true)) {
                planesFiltrados.add(plan)
            }
        }
        // Devolvemos los planes filtrados.
        return planesFiltrados

        // return planes
    }
}
