package com.example.practica1moviles22200220.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun pagPrincipal(navController: NavController) {
    // Fondo general con un color suave
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp, vertical = 64.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            // Título principal
            Text(
                text = "Menú Principal",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 40.dp)
            )

            // Botón 1
            MinimalButton(
                text = "💧 Calculadora consumo de agua",
                onClick = { navController.navigate("Calculadora") }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Botón 2
            MinimalButton(
                text = "🏃 Registro de actividad física",
                onClick = { navController.navigate("RegistroActividad") }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Botón 3
            MinimalButton(
                text = "🚗 Catálogo de Autos deportivos",
                onClick = { navController.navigate("CatalogoAutos") }
            )
        }
    }
}

// Botón personalizado minimalista
@Composable
fun MinimalButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        shape = MaterialTheme.shapes.large, // bordes redondeados suaves
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 3.dp)
    ) {
        Text(
            text = text,
            fontSize = 17.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
