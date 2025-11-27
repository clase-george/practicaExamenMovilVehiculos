package es.fpsumma.dam2.gestiontareas.ui.screens.vehiculos


import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import es.fpsumma.dam2.gestiontareas.ui.navigation.Routes
import es.fpsumma.dam2.gestiontareas.ui.viewmodel.VehiculoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VehiculosListaScreen(
    navController: NavController,
    vm: VehiculoViewModel,
    modifier: Modifier = Modifier,)
{
    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF6200EE),
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White,
                    navigationIconContentColor = Color.White
                ),
                title = { Text("Lista de Vehículos",
                    fontWeight = FontWeight.Bold) },
                actions = {
                    TextButton(onClick = {
                        navController.navigate(Routes.VEHICULOS_CREAR)

                    }) {
                        Text("Añadir",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )

                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = modifier.padding(padding)
        ) {
            if (vm.vehiculos.isEmpty()) {
                Column {
                    Row (modifier = Modifier
                        .fillMaxWidth().fillMaxHeight(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center) {
                        Text("No hay vehículos disponibles.")
                    }

                }
            } else {
                Column (
                ){
                    LazyColumn {
                        items(vm.vehiculos, key = { it.matricula }) { vehiculo ->
                            Card(modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth()
                                .clickable(onClick = {
                                    navController.navigate(Routes.VEHICULOS_LISTA)
                                })) {
                                Column(
                                    modifier = modifier
                                        .padding(10.dp)

                                ) {
                                    Row (
                                        modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp),
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ){
                                        Text(
                                            "${vehiculo.matricula} ",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 20.sp
                                        )

                                        Text(
                                            "${vehiculo.marca} ${vehiculo.modelo}",
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 20.sp
                                        )
                                    }

                                    Row {
                                        Text(
                                            "${vehiculo.anio}",
                                        )
                                    }
                                    Row (modifier = modifier.fillMaxHeight().fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween)

                                    {
                                        Text("${vehiculo.tipo}")
                                        Text(
                                            color = Color.Green,
                                            text= "${vehiculo.precio} €",
                                        )
                                        IconButton(
                                            onClick = {
                                                vm.removeVehiculo(vehiculo)
                                            },

                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Delete,
                                                contentDescription = "Eliminar vehículo"


                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


