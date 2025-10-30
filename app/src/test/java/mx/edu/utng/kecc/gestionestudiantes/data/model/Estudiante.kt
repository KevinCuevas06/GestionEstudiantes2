package mx.edu.utng.kecc.gestionestudiantes.data.model

import com.google.gson.annotations.SerializedName

/**
 * Modelo de datos que representa un estudiante.
 * Cada propiedad corresponde a un campo del JSON recibido o enviado a la API.
 */
data class Estudiante(
    @SerializedName("id")
    val id: Int = 0,
    @SerializedName("nombre")
    val nombre: String = "",
    @SerializedName("edad")
    val edad: Int = 0,
    @SerializedName("carrera")
    val carrera: String = "",
    @SerializedName("promedio")
    val promedio: Double = 0.0,
    @SerializedName("fecha_registro")
    val fechaRegistro: String = ""
)

/**
 * Modelo para crear o actualizar un estudiante (sin ID ni fecha de registro)
 */
data class EstudianteRequest(
    val nombre: String,
    val edad: Int,
    val carrera: String,
    val promedio: Double
)
