package com.tuempresa.gestionestudiantes.data.model


import com.google.gson.annotations.SerializedName

/**
 * Modelo de datos que representa un estudiante.
 *
 * Analogía: Esta clase es como un formulario en blanco que podemos llenar
 * con información de un estudiante. Cada propiedad es un campo del formulario.
 *
 * @SerializedName: Le dice a Gson cómo mapear los campos del JSON
 * (por si los nombres en la API son diferentes a los de Kotlin)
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
    val fechaRegistro: String = "" // Recibir la fecha como String es lo más simple
)

/**
 * Modelo para crear/actualizar estudiante (sin ID ni fecha)
 */
data class EstudianteRequest(
    val nombre: String,
    val edad: Int,
    val carrera: String,
    val promedio: Double
)

// ... (justo debajo de Estudiante y EstudianteRequest)

/**
 * Modelo para ACTUALIZAR un estudiante (campos opcionales)
 * Coincide con el 'EstudianteUpdate' de FastAPI.
 */
data class EstudianteUpdateRequest(
    @SerializedName("nombre") val nombre: String? = null,
    @SerializedName("edad") val edad: Int? = null,
    @SerializedName("carrera") val carrera: String? = null,
    @SerializedName("promedio") val promedio: Double? = null
)