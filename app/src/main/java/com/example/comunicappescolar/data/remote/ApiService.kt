package com.example.comunicappescolar.data.remote

import com.example.comunicappescolar.data.model.Usuario
import retrofit2.http.Body
import retrofit2.http.POST

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("usuarios")
    suspend fun getUsuarios(): List<Usuario>

    @GET("usuarios")
    suspend fun buscarPorEmail(@Query("email") email: String): List<Usuario>
}