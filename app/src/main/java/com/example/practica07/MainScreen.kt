package com.example.practica07

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    // Obtiene el contexto para mostrar mensajes Toast.
    val context = LocalContext.current
    // Controla la visibilidad del menú desplegable.
    var menuExpandido by remember { mutableStateOf(false) }

    // Organiza la barra superior, el contenido y el botón flotante.
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Aplicación") },
                // Aplica los colores del tema Material 3.
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                // Muestra un aviso al pulsar el icono de navegación.
                navigationIcon = {
                    IconButton(onClick = {
                        Toast.makeText(context, "Clic en Navegación", Toast.LENGTH_SHORT).show()
                    }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menú de navegación")
                    }
                },
                // Define las acciones de favoritos y más opciones.
                actions = {
                    IconButton(onClick = {
                        Toast.makeText(context, "Añadido a Favoritos", Toast.LENGTH_SHORT).show()
                    }) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favorito")
                    }
                    IconButton(onClick = { menuExpandido = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Más opciones")
                    }
                    // Presenta las opciones y cierra el menú al seleccionarlas.
                    DropdownMenu(
                        expanded = menuExpandido,
                        onDismissRequest = { menuExpandido = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Configuración") },
                            onClick = {
                                menuExpandido = false
                                Toast.makeText(context, "Configuración seleccionada", Toast.LENGTH_SHORT).show()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Acerca de") },
                            onClick = {
                                menuExpandido = false
                                Toast.makeText(context, "Acerca de seleccionada", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                }
            )
        },
        // Simula la acción de agregar un elemento mediante un Toast.
        floatingActionButton = {
            FloatingActionButton(onClick = {
                Toast.makeText(context, "Elemento agregado", Toast.LENGTH_SHORT).show()
            }) {
                Icon(Icons.Default.Add, contentDescription = "Agregar elemento")
            }
        }
    ) { innerPadding ->
        // Centra el texto de bienvenida y respeta el espacio del Scaffold.
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Bienvenido a Material Design", style = MaterialTheme.typography.titleLarge)
            Text(
                "Explora las opciones de la barra superior.",
                modifier = Modifier.padding(top = 8.dp),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
