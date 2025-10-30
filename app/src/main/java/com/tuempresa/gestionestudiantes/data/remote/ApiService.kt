package com.tuempresa.gestionestudiantes.data.remote

import com.tuempresa.gestionestudiantes.data.model.Estudiante
import com.tuempresa.gestionestudiantes.data.model.EstudianteRequest
// Importamos el nuevo modelo que acabamos de crear
import com.tuempresa.gestionestudiantes.data.model.EstudianteUpdateRequest
import retrofit2.Response
import retrofit2.http.*

/**
 * Interfaz que define todos los endpoints de nuestra API.
 *
 * Analogía: Esta interfaz es como un menú de restaurante.
 * Lista todas las opciones disponibles (endpoints) y qué necesitas
 * proporcionar para cada una (parámetros).
 */
interface ApiService {
    /**
     * Obtiene todos los estudiantes
     * GET http://tu-servidor:8000/estudiantes/
     */
    @GET("estudiantes/")
    suspend fun obtenerEstudiantes(
        @Query("skip") skip: Int = 0,
        @Query("limit") limit: Int = 100
    ): Response<List<Estudiante>>

    /**
     * Obtiene un estudiante específico por ID
     * GET http://tu-servidor:8000/estudiantes/{id}
     */
    @GET("estudiantes/{id}")
    suspend fun obtenerEstudiante(
        @Path("id") id: Int
    ): Response<Estudiante>

    /**
     * Crea un nuevo estudiante
     * POST http://tu-servidor:8000/estudiantes/
     */
    @POST("estudiantes/")
    suspend fun crearEstudiante(
        @Body estudiante: EstudianteRequest
    ): Response<Estudiante>

    /**
     * Actualiza un estudiante existente
     * PUT http://tu-servidor:8000/estudiantes/{id}
     */
    @PUT("estudiantes/{id}")
    suspend fun actualizarEstudiante(
        @Path("id") id: Int,
        // ¡Este es el cambio clave!
        @Body estudiante: EstudianteUpdateRequest
    ): Response<Estudiante>

    /**
     * Elimina un estudiante
     * DELETE http://tu-servidor:8000/estudiantes/{id}
     */
    @DELETE("estudiantes/{id}")
    suspend fun eliminarEstudiante(
        @Path("id") id: Int
    ): Response<Unit> // Response<Unit> es correcto para un 204 No Content
}