package es.fpsumma.dam2.gestiontareas.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import es.fpsumma.dam2.examen_2.model.Vehiculo

class VehiculoViewModel : ViewModel() {

    val vehiculos = mutableStateListOf<Vehiculo>()

    init {
        // Algunos datos de ejemplo -
        vehiculos += listOf(
            Vehiculo("1234ABC", "Toyota", "Corolla", 2018, "Turismo", 12500.0),
            Vehiculo("5678DEF", "Seat", "León", 2020, "Turismo", 17900.0),
            Vehiculo("9999GHI", "Kawasaki", "Z900", 2022, "Moto", 9990.0)
        )
    }

    fun removeVehiculo(vehiculo: Vehiculo) {
        vehiculos.remove(vehiculo)
    }

    fun addVehiculo(
        matricula: String,
        marca: String,
        modelo: String,
        anio: Int,
        tipo: String,
        precio: Double
    ) {
        val nuevoVehiculo = Vehiculo(
            matricula = matricula,
            marca = marca,
            modelo = modelo,
            anio = anio,
            tipo = tipo,
            precio = precio
        )
        vehiculos.add(nuevoVehiculo)
    }


}