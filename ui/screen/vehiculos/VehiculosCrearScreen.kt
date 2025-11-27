package es.fpsumma.dam2.examen_2.ui.screen.vehiculos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import es.fpsumma.dam2.gestiontareas.ui.viewmodel.VehiculoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VehiculosCrearScreen(
    navController: NavController,
    vm: VehiculoViewModel,
    modifier: Modifier = Modifier
){
    var matricula by remember { mutableStateOf("") }
    var marca by remember { mutableStateOf("") }
    var modelo by remember { mutableStateOf("") }
    var anio by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }

    Scaffold (

        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF6200EE),
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                actions = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()}
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                title = {
                    Text("Crear Vehículo")
                },



            )
        }
    ){ padding ->
    Column(
        modifier = modifier.padding(padding)
    ) {
       Column {
           OutlinedTextField(
               value = matricula,
               onValueChange = { matricula = it },
               label = { Text("Matrícula") },
               singleLine = true,
               modifier = modifier.fillMaxWidth()
           )
           OutlinedTextField(
               value = marca,
               onValueChange = { marca = it },
               label = { Text("Marca") },
               singleLine = true,
               modifier = modifier.fillMaxWidth()
           )
           OutlinedTextField(
               value = modelo,
               onValueChange = { modelo = it },
               label = { Text("Modelo") },
               singleLine = true,
               modifier = modifier.fillMaxWidth()
           )
           OutlinedTextField(
               value = anio,
               onValueChange = { anio = it },
               label = { Text("Año") },
               singleLine = true,
               modifier = modifier.fillMaxWidth()
           )
           Text("Tipo vehiculo")
           Row{

               FilterChip(
                     selected = tipo == "Turismo",
                     onClick = { tipo = "Turismo" },
                     label = { Text("Turismo") }
               )
               FilterChip(
                   selected = tipo == "Polla",
                   onClick = { tipo = "Polla" },
                   label = { Text("Polla") }
               )
               FilterChip(
                   selected = tipo == "Nabo",
                   onClick = { tipo = "Nabo" },
                   label = { Text("Nabo") }
               )
           }
           OutlinedTextField(
               value = precio,
               onValueChange = { precio = it },
               label = { Text("Precio") },
               singleLine = true,
               modifier = modifier.fillMaxWidth()
           )
           Button(
               onClick = {
                    vm.addVehiculo(
                          matricula = matricula,
                          marca = marca,
                          modelo = modelo,
                          anio = anio.toIntOrNull() ?: 0,
                          tipo = tipo,
                          precio = precio.toDoubleOrNull() ?: 0.0
                    )
                    navController.popBackStack()
               }
           ) {
               Text("Crear Vehículo")
           }
       }
    }
}
}