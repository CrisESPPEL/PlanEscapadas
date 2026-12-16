package com.example.planescapadas

import android.content.Context
import android.content.Intent

object Navegacion {
    fun abrirDetalle(context: Context, plan: Plan) {
        val i = Intent(context, DetalleActivity::class.java)
        i.putExtra("TITULO", plan.titulo)

        // TODO EXAMEN B2: Además del título, envía la ciudad del plan a DetalleActivity en el Intent con la clave CIUDAD.

        // Enviamos la clave ciudad igual que como enviamos el título.
        i.putExtra("CIUDAD", plan.ciudad)
        context.startActivity(i)
    }
}
