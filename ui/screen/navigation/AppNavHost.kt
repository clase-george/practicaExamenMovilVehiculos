package es.fpsumma.dam2.gestiontareas.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import es.fpsumma.dam2.examen_2.ui.screen.vehiculos.VehiculosCrearScreen
import es.fpsumma.dam2.gestiontareas.ui.screens.vehiculos.VehiculosListaScreen
import es.fpsumma.dam2.gestiontareas.ui.viewmodel.VehiculoViewModel

@Composable
fun AppNavHost(navController: NavHostController, vm: VehiculoViewModel) {
    NavHost(navController = navController, startDestination = Routes.VEHICULOS_LISTA) {
        composable(Routes.VEHICULOS_LISTA) {
            VehiculosListaScreen(
                vm = vm,
                navController = navController
            )
        }
        composable(Routes.VEHICULOS_CREAR) {
            VehiculosCrearScreen(
                vm = vm,
                navController = navController
            )
        }
    }
}