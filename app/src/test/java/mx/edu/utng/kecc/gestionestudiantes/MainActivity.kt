package mx.edu.utng.kecc.gestionestudiantes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import mx.edu.utng.kecc.gestionestudiantes.screens.FormularioScreen
import mx.edu.utng.kecc.gestionestudiantes.ui.screens.DetalleEstudianteScreen
import mx.edu.utng.kecc.gestionestudiantes.ui.screens.ListaEstudiantesScreen
import mx.edu.utng.kecc.gestionestudiantes.ui.theme.GestionEstudiantesTheme
import mx.edu.utng.kecc.gestionestudiantes.ui.viewmodel.EstudianteViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: EstudianteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GestionEstudiantesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation(viewModel)
                }
            }
        }
    }
}

@Composable
fun AppNavigation(viewModel: EstudianteViewModel) {
    val navController = rememberNavController()
    val scope = rememberCoroutineScope()

  /*  NavHost(navController = navController, startDestination = "lista") {
        composable("lista")  {
            ListaEstudiantesScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable("formulario") {
            FormularioScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(
            route = "detalle/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            val estudiante = viewModel.obtenerEstudiantePorId(id)
            val isLoading = estudiante == null

            DetalleEstudianteScreen(
                estudiante = estudiante,
                isLoading = isLoading,
                onBackClick = { navController.popBackStack() },
                onEditarClick = { estudianteId ->
                    navController.navigate("formulario?id=$estudianteId")
                }
            )
        }*/
    }
