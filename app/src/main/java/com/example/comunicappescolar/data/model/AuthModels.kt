package com.example.comunicappescolar.data.model

data class Usuario(
    val id: String,
    val name: String,
    val email: String,
    val password: String,
    val rol: String,
    val grado: String,
    val telefono: String,
    val colegio: String,
    val avatar: String
)

data class SesionUsuario(
    val id: String,
    val nombre: String,
    val email: String,
    val rol: String,
    val grado: String,
    val telefono: String,
    val colegio: String,
    val avatar: String
)

