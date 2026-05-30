package com.example.comunicappescolar.ui.screen


import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.material.icons.automirrored.filled.ArrowBack

// ── Colores base ────────────────────────────────────────────
private val PurpleOscuro  = Color(0xFF4A148C)
private val PurpleMedio   = Color(0xFF7B1FA2)
private val PurpleClaro   = Color(0xFFEDE7F6)
private val PurpleSuave   = Color(0xFFCE93D8)

// ── Modelo de ítem de menú ──────────────────────────────────
data class ItemMenu(
    val titulo: String,
    val descripcion: String,
    val icono: ImageVector,
    val colorIcono: Color,
    val onClick: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuPrincipal(
    nombreUsuario: String = "María García",
    rolUsuario: String = "Padre de familia",   // "Padre de familia" | "Docente"
    onAvisosClick: () -> Unit,
    onMensajesClick: () -> Unit,
    onTareasClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onVolverClick: () -> Unit
) {
    var mostrarTarjetaUsuario by remember { mutableStateOf(false) }

    val items = listOf(
        ItemMenu("Avisos",    "Comunicados importantes del colegio", Icons.Default.Notifications, Color(0xFF7B1FA2), onAvisosClick),
        ItemMenu("Mensajes",  "Mensajes entre docentes y familias",  Icons.Default.Email,          Color(0xFF0277BD), onMensajesClick),
        ItemMenu("Tareas",    "Actividades y compromisos escolares", Icons.Default.Task,            Color(0xFF2E7D32), onTareasClick),
        ItemMenu("Perfil",    "Información del usuario",             Icons.Default.Person,          Color(0xFFC62828), onPerfilClick),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "ComunicApp Escolar",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = "Bienvenido, ${nombreUsuario.split(" ").first()}",
                            color = PurpleSuave,
                            fontSize = 12.sp
                        )
                    }
                },
                actions = {
                    // ── Botón avatar usuario ──
                    Box {
                        IconButton(onClick = { mostrarTarjetaUsuario = !mostrarTarjetaUsuario }) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(PurpleSuave),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = nombreUsuario.take(1).uppercase(),
                                    color = PurpleOscuro,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            }
                        }

                        // ── Tarjeta desplegable de usuario ──
                        DropdownMenu(
                            expanded = mostrarTarjetaUsuario,
                            onDismissRequest = { mostrarTarjetaUsuario = false },
                            offset = DpOffset(x = 0.dp, y = 10.dp),
                            // Hacemos el fondo transparente para que se luzca el diseño de TarjetaUsuario
                            modifier = Modifier.background(Color.Transparent)
                        ) {
                            TarjetaUsuario(
                                nombre = nombreUsuario,
                                rol = rolUsuario,
                                onCerrar = { mostrarTarjetaUsuario = false }
                            )
                        }
                    }
                    Spacer(Modifier.width(8.dp))
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PurpleOscuro
                )
            )
        }
    ) { padding ->

        // Fondo con degradado visual usando Box apilado
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(PurpleClaro)
        ) {
            // Círculo decorativo superior
            Box(
                modifier = Modifier
                    .size(250.dp)
                    .offset(x = (-60).dp, y = (-60).dp)
                    .clip(CircleShape)
                    .background(PurpleSuave.copy(alpha = 0.25f))
            )
            // Círculo decorativo inferior
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .align(Alignment.BottomEnd)
                    .offset(x = 60.dp, y = 60.dp)
                    .clip(CircleShape)
                    .background(PurpleMedio.copy(alpha = 0.15f))
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // ── Encabezado ──
                Text(
                    text = "Menú Principal",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = PurpleOscuro,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = "¿Qué deseas hacer hoy?",
                    fontSize = 14.sp,
                    color = PurpleMedio,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(28.dp))

                // ── Grid 2x2 de opciones ──
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    items.chunked(2).forEach { fila ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            fila.forEach { item ->
                                TarjetaMenu(
                                    item = item,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            // Si la fila tiene 1 solo item, rellenar el espacio
                            if (fila.size == 1) Spacer(Modifier.weight(1f))
                        }
                    }
                }

                Spacer(Modifier.height(32.dp))

                // ── Botón Volver ──
                OutlinedButton(
                    onClick = onVolverClick,
                    shape = RoundedCornerShape(50),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = PurpleOscuro
                    ),
                    border = ButtonDefaults.outlinedButtonBorder().copy(
                        brush = androidx.compose.ui.graphics.SolidColor(PurpleOscuro)
                    ),
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .height(44.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Volver", fontWeight = FontWeight.Medium)
                }

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

// ── Tarjeta individual del menú ─────────────────────────────
@Composable
fun TarjetaMenu(item: ItemMenu, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .aspectRatio(1f)
            .clickable { item.onClick() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(item.colorIcono.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.icono,
                    contentDescription = item.titulo,
                    tint = item.colorIcono,
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = item.titulo,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = Color(0xFF1A1A2E),
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = item.descripcion,
                fontSize = 11.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                lineHeight = 14.sp
            )
        }
    }
}

// ── Tarjeta flotante de usuario ─────────────────────────────
@Composable
fun TarjetaUsuario(
    nombre: String,
    rol: String,
    onCerrar: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier.width(220.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Avatar grande
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(PurpleClaro),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = nombre.take(1).uppercase(),
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = PurpleOscuro
                )
            }

            Spacer(Modifier.height(10.dp))

            Text(
                text = nombre,
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = Color(0xFF1A1A2E),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(4.dp))

            // Badge de rol
            val (bgRol, txtRol) = if (rol.contains("Docente", ignoreCase = true))
                Color(0xFFE3F2FD) to Color(0xFF0277BD)
            else
                Color(0xFFF3E5F5) to PurpleOscuro

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(bgRol)
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(
                    text = rol,
                    fontSize = 12.sp,
                    color = txtRol,
                    fontWeight = FontWeight.Medium
                )
            }

            Spacer(Modifier.height(12.dp))
            HorizontalDivider(color = Color(0xFFEEEEEE))
            Spacer(Modifier.height(8.dp))

            TextButton(
                onClick = onCerrar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Close, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Cerrar", color = Color.Gray, fontSize = 13.sp)
            }
        }
    }
}