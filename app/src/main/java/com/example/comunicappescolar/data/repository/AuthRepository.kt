package com.example.comunicappescolar.data.repository

import com.example.comunicappescolar.data.model.Usuario
import com.example.comunicappescolar.data.remote.ApiService
import com.example.comunicappescolar.data.remote.RetrofitClient

class AuthRepository(
    private val api: ApiService = RetrofitClient.apiService
) {
    suspend fun login(email: String, password: String): Usuario {
        val usuarios = api.buscarPorEmail(email.trim())

        val usuario = usuarios.firstOrNull { it.email == email.trim() }
            ?: throw Exception("Usuario no encontrado")

        if (usuario.password != password) {
            throw Exception("Contraseña incorrecta")
        }

        return usuario
    }
}