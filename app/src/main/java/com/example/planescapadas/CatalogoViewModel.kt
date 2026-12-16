package com.example.planescapadas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class EstadoCatalogo(val datos: List<Plan> = emptyList(), val cargando: Boolean = false, val error: String? = null)

class CatalogoViewModel : ViewModel() {
    private val repo = CatalogoRepository()
    private val _estado = MutableStateFlow(EstadoCatalogo())
    val estado = _estado.asStateFlow()

    fun buscar(consulta: String) = viewModelScope.launch {

        // TODO EXAMEN D2: Antes de llamar al repositorio, publica un estado de carga que limpie los datos y el error
        //      anterior. Si la petición falla, muestra «No se pudo cargar el catálogo» y termina la carga. El
        //      estado de éxito y el manejo de cancelación ya están dados. Prueba buscando error y luego Ronda..
        _estado.value = EstadoCatalogo(cargando = true)

        try {
            val datos = repo.buscar(consulta, "demo")
            _estado.value = EstadoCatalogo(datos = datos)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {

            // TODO EXAMEN D2: estado final de error, sin carga.
            _estado.value = EstadoCatalogo(error = "No se pudo cargar el catálogo")
        }
    }
}
