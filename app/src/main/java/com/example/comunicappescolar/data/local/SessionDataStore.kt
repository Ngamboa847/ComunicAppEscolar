package com.example.comunicappescolar.data.local


import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.comunicappescolar.data.model.SesionUsuario
import com.example.comunicappescolar.data.model.Usuario
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "session")
class SessionDataStore(private val context: Context) {
    companion object {
        val KEY_ID       = stringPreferencesKey("id")
        val KEY_NOMBRE   = stringPreferencesKey("nombre")
        val KEY_EMAIL    = stringPreferencesKey("email")
        val KEY_ROL      = stringPreferencesKey("rol")
        val KEY_GRADO    = stringPreferencesKey("grado")
        val KEY_TELEFONO = stringPreferencesKey("telefono")
        val KEY_COLEGIO  = stringPreferencesKey("colegio")
        val KEY_AVATAR   = stringPreferencesKey("avatar")
    }

    // Guardar todos los datos del usuario tras login
    suspend fun guardarSesion(usuario: Usuario) {
        context.dataStore.edit { prefs ->
            prefs[KEY_ID]       = usuario.id
            prefs[KEY_NOMBRE]   = usuario.name
            prefs[KEY_EMAIL]    = usuario.email
            prefs[KEY_ROL]      = usuario.rol
            prefs[KEY_GRADO]    = usuario.grado
            prefs[KEY_TELEFONO] = usuario.telefono
            prefs[KEY_COLEGIO]  = usuario.colegio
            prefs[KEY_AVATAR]   = usuario.avatar
        }
    }
    // Leer la sesión guardada como Flow
    val sesion: Flow<SesionUsuario?> = context.dataStore.data.map { prefs ->
        val id = prefs[KEY_ID] ?: return@map null
        SesionUsuario(
            id       = id,
            nombre   = prefs[KEY_NOMBRE]   ?: "",
            email    = prefs[KEY_EMAIL]    ?: "",
            rol      = prefs[KEY_ROL]      ?: "",
            grado    = prefs[KEY_GRADO]    ?: "",
            telefono = prefs[KEY_TELEFONO] ?: "",
            colegio  = prefs[KEY_COLEGIO]  ?: "",
            avatar   = prefs[KEY_AVATAR]   ?: ""
        )
    }

    suspend fun cerrarSesion() {
        context.dataStore.edit { it.clear() }
    }
}