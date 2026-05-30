package com.example.comunicappescolar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentScope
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.comunicappescolar.data.local.SessionDataStore
import com.example.comunicappescolar.ui.login.LoginScreen
import com.example.comunicappescolar.ui.login.LoginViewModel
import com.example.comunicappescolar.ui.screen.MenuPrincipal
import com.example.comunicappescolar.ui.screen.PantallaInicio
import com.example.comunicappescolar.ui.screen.PantallaMenuPrincipal
import com.example.comunicappescolar.ui.screen.PantallaDetalle
import com.example.comunicappescolar.ui.theme.ComunicAppEscolarTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComunicAppEscolarTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val context = LocalContext.current
                    val MyNavController = rememberNavController()
                    NavHost(
                        navController = MyNavController,
                        startDestination = Routes.INICIO,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        composable(route = Routes.INICIO) {
                            PantallaInicio(
                                onIngresarClick = {
                                    MyNavController.navigate(Routes.LOGIN)
                                }
                            )
                        }
                        composable(route = Routes.MENU) {
                            MenuPrincipal(
                                onAvisosClick = {
                                    MyNavController.navigate(Routes.AVISOS)
                                },
                                onMensajesClick = {
                                    MyNavController.navigate(Routes.MENSAJES)
                                },
                                onTareasClick = {
                                    MyNavController.navigate(Routes.TAREAS)
                                },
                                onPerfilClick = {
                                    MyNavController.navigate(Routes.PERFIL)
                                },
                                onVolverClick = {
                                    MyNavController.popBackStack()
                                }
                            )
                        }
                        composable(route = Routes.AVISOS) {
                            PantallaDetalle(
                                titulo = "Avisos",
                                descripcion = "Aquí podrás consultar los comunicados importantes del colegio.",
                                onVolverClick = {
                                    MyNavController.popBackStack()
                                }
                            )
                        }
                        composable(route = Routes.MENSAJES) {
                            PantallaDetalle(
                                titulo = "Mensajes",
                                descripcion = "Aquí podrás revisar los mensajes entre docentes y familias.",
                                onVolverClick = {
                                    MyNavController.popBackStack()
                                }
                            )
                        }
                        composable(route = Routes.TAREAS) {
                            PantallaDetalle(
                                titulo = "Tareas",
                                descripcion = "Aquí podrás visualizar actividades y compromisos escolares.",
                                onVolverClick = {
                                    MyNavController.popBackStack()
                                }
                            )
                        }
                        composable(route = Routes.PERFIL) {
                            PantallaDetalle(
                                titulo = "Perfil",
                                descripcion = "Aquí podrás consultar la información del usuario.",
                                onVolverClick = {
                                    MyNavController.popBackStack()
                                }
                            )
                        }
                        composable(route = Routes.LOGIN) {
                            val session = remember { SessionDataStore(context) }
                            val viewModel: LoginViewModel = viewModel(
                                factory = LoginViewModelFactory(session)
                            )
                            LoginScreen(navController = MyNavController, viewModel = viewModel)
                        }
                    }

                    }
                }
            }
        }


}

class LoginViewModelFactory(
    private val session: SessionDataStore
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return LoginViewModel(session = session) as T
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

object Routes {
    const val INICIO = "inicio"
    const val MENU = "menu"
    const val AVISOS = "avisos"
    const val MENSAJES = "mensajes"
    const val TAREAS = "tareas"
    const val PERFIL = "perfil"
    const val LOGIN = "login"
}