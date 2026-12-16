package com.example.planescapadas

import android.net.Uri
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await

// Ejercicios E y F. Clase preparada para Firebase real; NO se instancia en el modo local.
// Las dependencias existen, pero no se necesita configurar ninguna cuenta para el examen.
data class Post(val id: String, val autorUid: String, val texto: String)

class ComunidadRepository(
    private val auth: FirebaseAuth,
    private val db: FirebaseFirestore,
    private val subirImagen: suspend (Uri) -> String
) {
    suspend fun iniciar(email: String, clave: String) {
        // TODO EXAMEN E1: autenticar y esperar el resultado.
    }

    suspend fun guardarPost(texto: String, nombre: String, url: String) {
        require(texto.isNotBlank())
        val uid = requireNotNull(auth.currentUser?.uid)
        // TODO EXAMEN E2: crear el documento en Firestore.
    }

    fun escucharPosts(alDatos: (List<Post>) -> Unit, alError: (String) -> Unit): ListenerRegistration {
        // TODO EXAMEN E3: corrige orden y límite de la consulta.
        return db.collection("posts")
            .orderBy("fecha", Query.Direction.ASCENDING)
            .limit(100)
            .addSnapshotListener { s, error ->
                if (error != null) alError("No se pudo cargar el feed")
                else alDatos(s?.documents.orEmpty().map { doc ->
                    Post(doc.id, doc.getString("autorUid").orEmpty(), doc.getString("texto").orEmpty())
                })
            }
    }

    fun idConversacion(a: String, b: String): String {
        // TODO EXAMEN F1: mismo identificador en ambos sentidos.
        return "$a-$b"
    }

    suspend fun publicarConFoto(texto: String, nombre: String, uri: Uri?) {
        require(texto.isNotBlank())
        // TODO EXAMEN F2: si hay una imagen, obtener su URL antes de guardar.
        guardarPost(texto.trim(), nombre, "")
    }
}
