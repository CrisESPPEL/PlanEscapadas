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

        // TODO EXAMEN E1: Completa el inicio de sesión con correo y contraseña mediante Firebase Authentication. Espera
        //      el resultado de la operación suspendida..

        auth.signInWithEmailAndPassword(email, clave).await()

    }

    suspend fun guardarPost(texto: String, nombre: String, url: String) {
        require(texto.isNotBlank())
        val uid = requireNotNull(auth.currentUser?.uid)

        // TODO EXAMEN E2: Crea un documento con ID automático en la colección posts. Guarda autorUid (UID ya
        //      obtenido), autorNombre, texto sin espacios en los extremos, imagenUrl y fecha del servidor.
        //      Espera a que termine la escritura..

        // Creamos la colección posts y añadimos el post con sus datos.
        db.collection("posts").add(
            mapOf(
                "autorUid" to uid,
                "autorNombre" to nombre,
                "texto" to texto.trim(),
                "imagenUrl" to url,
                "fecha" to FieldValue.serverTimestamp()
            )
        ).await()

    }

    fun escucharPosts(alDatos: (List<Post>) -> Unit, alError: (String) -> Unit): ListenerRegistration {

        // TODO EXAMEN E3: Ajusta la consulta existente para escuchar las 20 publicaciones más recientes, ordenadas por
        //      fecha de más nueva a más antigua. Conserva el listener y el tratamiento de errores dados..

        return db.collection("posts")
            .orderBy("fecha", Query.Direction.DESCENDING)       // Orden descendente para fecha de más nueva a más antigua
            // Cambiamos el valor de 100 a 20
            .limit(20)
            .addSnapshotListener { s, error ->
                if (error != null) alError("No se pudo cargar el feed")
                else alDatos(s?.documents.orEmpty().map { doc ->
                    Post(doc.id, doc.getString("autorUid").orEmpty(), doc.getString("texto").orEmpty())
                })
            }
    }

    fun idConversacion(a: String, b: String): String {

        // TODO EXAMEN F1: Devuelve un identificador común para los dos usuarios: ordena sus UID alfabéticamente y
        //      únelos con un guion bajo. Ejemplo: u9 y u2 → u2_u9..

        return listOf(a, b).sorted().joinToString("_")
    }

    suspend fun publicarConFoto(texto: String, nombre: String, uri: Uri?) {
        require(texto.isNotBlank())

        // TODO EXAMEN F2: Si uri no es nula, llama primero a subirImagen(uri), que devuelve la URL o lanza una excepción.
        //      Guarda el post con esa URL; si no hay imagen, usa una cadena vacía. Si falla la subida, no se
        //      debe guardar el post..

        val url = if (uri != null) subirImagen(uri) else ""
        guardarPost(texto.trim(), nombre, url)
    }
}
