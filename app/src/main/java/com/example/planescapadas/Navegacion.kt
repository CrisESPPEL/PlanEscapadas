package com.example.planescapadas

import android.content.Context
import android.content.Intent

object Navegacion {
    fun abrirDetalle(context: Context, plan: Plan) {
        val i = Intent(context, DetalleActivity::class.java)
        i.putExtra("TITULO", plan.titulo)
        // TODO EXAMEN B2: envía también la ciudad.
        context.startActivity(i)
    }
}
