package com.example.moviles.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiInterface{

    @GET("breeds/imagen/random")
    suspend fun imagenAleatoria(): Response<ImagenRandom>

    @GET("breeds/imagen/random")
    suspend fun listaImagenesDePerrosPorRaza(
        @Path("raza") raza: String):
            Response<ImagenesRaza>

}

