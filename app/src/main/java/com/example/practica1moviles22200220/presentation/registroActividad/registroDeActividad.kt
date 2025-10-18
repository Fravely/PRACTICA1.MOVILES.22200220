package com.example.practica1moviles22200220.presentation.registroActividad

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroDeActividadScreen(navController: NavController) {
    val actividades = listOf("Correr", "Caminar", "Nadar", "Ciclismo", "Yoga")
    val intensidades = listOf("Baja", "Media", "Alta")

    var actividadSeleccionada by remember { mutableStateOf(actividades[0]) }
    var duracion by remember { mutableStateOf("") }
    var intensidadSeleccionada by remember { mutableStateOf(intensidades[1]) }
    var caloriasQuemadas by remember { mutableStateOf<String?>(null) }
    var expanded by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Volver",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "Registra tu actividad y calcula las calorías quemadas 🏃‍♂️🔥",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                ),
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Dropdown para el tipo de actividad
            ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = !expanded }) {
                OutlinedTextField(
                    value = actividadSeleccionada,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Tipo de Actividad") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    actividades.forEach { actividad ->
                        DropdownMenuItem(
                            text = { Text(actividad) },
                            onClick = {
                                actividadSeleccionada = actividad
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Campo de texto para la duración
            OutlinedTextField(
                value = duracion,
                onValueChange = { duracion = it },
                label = { Text("Duración (minutos)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            // RadioButtons para la intensidad
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Nivel de Intensidad:",
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                intensidades.forEach { intensidad ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (intensidad == intensidadSeleccionada),
                                onClick = { intensidadSeleccionada = intensidad }
                            )
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (intensidad == intensidadSeleccionada),
                            onClick = { intensidadSeleccionada = intensidad }
                        )
                        Text(
                            text = intensidad,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Botón de cálculo
            Button(
                onClick = {
                    val duracionInt = duracion.toIntOrNull()
                    when {
                        duracion.isBlank() -> {
                            scope.launch { snackbarHostState.showSnackbar("La duración es obligatoria.") }
                        }
                        duracionInt == null || duracionInt <= 0 -> {
                            scope.launch { snackbarHostState.showSnackbar("La duración debe ser un número entero positivo.") }
                        }
                        else -> {
                            val caloriasPorMinuto = when (actividadSeleccionada) {
                                "Correr" -> 10
                                "Caminar" -> 5
                                "Nadar" -> 8
                                "Ciclismo" -> 7
                                "Yoga" -> 4
                                else -> 0
                            }
                            val factorIntensidad = when (intensidadSeleccionada) {
                                "Baja" -> 0.8
                                "Media" -> 1.0
                                "Alta" -> 1.2
                                else -> 1.0
                            }
                            val calorias = caloriasPorMinuto * duracionInt * factorIntensidad
                            caloriasQuemadas = String.format("Calorías quemadas: %.2f", calorias)
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = MaterialTheme.shapes.medium,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            ) {
                Text(
                    text = "Calcular Calorías",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            caloriasQuemadas?.let {
                Spacer(modifier = Modifier.height(24.dp))
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}
