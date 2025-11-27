package es.fpsumma.dam2.examen_2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import es.fpsumma.dam2.examen_2.ui.theme.Examen2Theme
import es.fpsumma.dam2.gestiontareas.ui.navigation.AppNavHost
import es.fpsumma.dam2.gestiontareas.ui.viewmodel.VehiculoViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp()
        }
    }
}

@Composable
fun MyApp() {
    val navController = rememberNavController()
    val vm : VehiculoViewModel= viewModel()
    Examen2Theme {
        AppNavHost(navController = navController, vm)
    }
}