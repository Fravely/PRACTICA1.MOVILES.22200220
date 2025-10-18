package com.example.practica1moviles22200220.presentation.catalagoAutos

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.practica1moviles22200220.data.model.catalogoAutosModel
import java.text.NumberFormat
import java.util.Locale

val catalogoAutos = listOf(
    catalogoAutosModel("Toyota", "Corolla Cross", 30475.11, "https://i.ytimg.com/vi/NEpClvG5N4Y/maxresdefault.jpg"),
    catalogoAutosModel("Honda", "Honda City", 24744.16, "https://cdn-autos-honda.b-cdn.net/wp-content/uploads/2022/01/side-blue-city.png"),
    catalogoAutosModel("Hyundai", "SantaFe", 39487.75, "https://vehicle-images.dealerinspire.com/209d-110009117/5NMP5DGL9SH078092/3d993f6c317db74b12a3b8ba7704f51c.jpg"),
    catalogoAutosModel("Mazda", "CX-30", 25460.90, "https://hips.hearstapps.com/hmg-prod/images/2021-mazda-cx-30-2-5-turbo-01-1600423984.jpg"),
    catalogoAutosModel("Lamborghini", "Urus Performante", 318314.69, "https://media.autoexpress.co.uk/image/private/s--X-WVjvBW--/f_auto,t_content-image-full-desktop@1/v1665673408/autoexpress/2022/10/Lamborghini%20Urus%20Performante.jpg")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogoDeAutosScreen(navController: NavController) {
    val costoTotal = catalogoAutos.sumOf { it.precio }
    val format = NumberFormat.getCurrencyInstance(Locale.US)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Volver") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp)
            ) {
                items(catalogoAutos) { auto ->
                    AutoCard(auto = auto)
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            Divider(thickness = 1.dp, modifier = Modifier.padding(horizontal = 16.dp))

            Text(
                text = "Costo Total: ${format.format(costoTotal)}",
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(16.dp)
            )
        }
    }
}

@Composable
fun AutoCard(auto: catalogoAutosModel) {
    val format = NumberFormat.getCurrencyInstance(Locale.US)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            AsyncImage(
                model = auto.imagenUrl,
                contentDescription = "Imagen de ${auto.marca} ${auto.modelo}",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Text(
                    text = "Marca: ${auto.marca}",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Modelo: ${auto.modelo}",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Precio: ${format.format(auto.precio)}",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
