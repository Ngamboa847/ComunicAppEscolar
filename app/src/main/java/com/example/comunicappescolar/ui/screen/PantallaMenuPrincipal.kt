package com.example.comunicappescolar.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.comunicappescolar.OpcionMenu

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaMenuPrincipal(
    onAvisosClick: () -> Unit,
    onMensajesClick: () -> Unit,
    onTareasClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onVolverClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "ComunicApp Escolar",
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF4A148C)
                )
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFEDE7F6))
                .padding(paddingValues)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Menú Principal",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4A148C),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Selecciona una opción para continuar",
                fontSize = 16.sp,
                color = Color.DarkGray,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            OpcionMenu(
                titulo = "Avisos",
                descripcion = "Consulta comunicados importantes del colegio",
                onClick = onAvisosClick
            )

            Spacer(modifier = Modifier.height(12.dp))

            OpcionMenu(
                titulo = "Mensajes",
                descripcion = "Revisa mensajes entre docentes y familias",
                onClick = onMensajesClick
            )

            Spacer(modifier = Modifier.height(12.dp))

            OpcionMenu(
                titulo = "Tareas",
                descripcion = "Visualiza actividades y compromisos escolares",
                onClick = onTareasClick
            )

            Spacer(modifier = Modifier.height(12.dp))

            OpcionMenu(
                titulo = "Perfil",
                descripcion = "Consulta la información del usuario",
                onClick = onPerfilClick
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = onVolverClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4A148C)
                ),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(
                    text = "Volver",
                    fontSize = 16.sp,
                    color = Color.White
                )
            }
        }
    }
}