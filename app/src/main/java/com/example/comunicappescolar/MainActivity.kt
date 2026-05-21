package com.example.comunicappescolar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.comunicappescolar.ui.theme.ComunicAppEscolarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ComunicAppEscolarTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var pantallaActual by remember { mutableStateOf("inicio") }

                    when (pantallaActual) {
                        "inicio" -> PantallaInicio(
                            onIngresarClick = { pantallaActual = "menu" }
                        )

                        "menu" -> PantallaMenuPrincipal(
                            onAvisosClick = { pantallaActual = "avisos" },
                            onMensajesClick = { pantallaActual = "mensajes" },
                            onTareasClick = { pantallaActual = "tareas" },
                            onPerfilClick = { pantallaActual = "perfil" },
                            onVolverClick = { pantallaActual = "inicio" }
                        )

                        "avisos" -> PantallaDetalle(
                            titulo = "Avisos",
                            descripcion = "Aquí podrás consultar los comunicados importantes del colegio.",
                            onVolverClick = { pantallaActual = "menu" }
                        )

                        "mensajes" -> PantallaDetalle(
                            titulo = "Mensajes",
                            descripcion = "Aquí podrás revisar los mensajes entre docentes y familias.",
                            onVolverClick = { pantallaActual = "menu" }
                        )

                        "tareas" -> PantallaDetalle(
                            titulo = "Tareas",
                            descripcion = "Aquí podrás visualizar actividades y compromisos escolares.",
                            onVolverClick = { pantallaActual = "menu" }
                        )

                        "perfil" -> PantallaDetalle(
                            titulo = "Perfil",
                            descripcion = "Aquí podrás consultar la información del usuario.",
                            onVolverClick = { pantallaActual = "menu" }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PantallaInicio(onIngresarClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEDE7F6))
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo_colegio),
            contentDescription = "Logo del colegio",
            modifier = Modifier
                .size(110.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "ComunicApp Escolar",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4A148C),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Una app de mensajería para fortalecer la comunicación entre el colegio, docentes y padres de familia.",
            fontSize = 16.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 12.dp)
        )

        Spacer(modifier = Modifier.height(28.dp))

        Image(
            painter = painterResource(id = R.drawable.familia_estudiantes),
            contentDescription = "Padres de familia y estudiantes",
            modifier = Modifier
                .size(width = 260.dp, height = 170.dp)
                .clip(RoundedCornerShape(24.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onIngresarClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4A148C)
            ),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(
                text = "Ingresar",
                fontSize = 16.sp,
                color = Color.White
            )
        }
    }
}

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

@Composable
fun OpcionMenu(
    titulo: String,
    descripcion: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = titulo,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4A148C)
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = descripcion,
                fontSize = 14.sp,
                color = Color.DarkGray
            )
        }
    }
}

@Composable
fun PantallaDetalle(
    titulo: String,
    descripcion: String,
    onVolverClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEDE7F6))
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = titulo,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4A148C),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = descripcion,
            fontSize = 16.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onVolverClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4A148C)
            ),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(
                text = "Volver al menú",
                fontSize = 16.sp,
                color = Color.White
            )
        }
    }
}