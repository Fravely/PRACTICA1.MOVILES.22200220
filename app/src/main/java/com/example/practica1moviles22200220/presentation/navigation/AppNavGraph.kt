package com.example.practica1moviles22200220.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practica1moviles22200220.presentation.calculadora.CalculadoraAguaScreen
import com.example.practica1moviles22200220.presentation.catalagoAutos.CatalogoDeAutosScreen
import com.example.practica1moviles22200220.presentation.home.pagPrincipal
import com.example.practica1moviles22200220.presentation.registroActividad.RegistroDeActividadScreen


@Composable
fun AppNavGraph(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            pagPrincipal(navController)
        }
        composable("Calculadora") {
            CalculadoraAguaScreen(navController)
        }
        composable("RegistroActividad"){
            RegistroDeActividadScreen(navController)
        }
        composable("CatalogoAutos"){
            CatalogoDeAutosScreen(navController)
        }
    }
}