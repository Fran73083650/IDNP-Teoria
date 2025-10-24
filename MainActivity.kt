package com.example.clasecolum

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.clasecolum.ui.theme.ClaseColumTheme

data class Curso(
    val id: Int,
    var nombre: String,
    var descripcion: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClaseColumTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CursoScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun CursoScreen(modifier: Modifier = Modifier) {
    var idText by remember { mutableStateOf("") }
    var nombreText by remember { mutableStateOf("") }

    // Lista de cursos con estado mutable
    var cursos by remember {
        mutableStateOf(
            listOf(
                Curso(1, "Nombre 1", "Descripcion 1"),
                Curso(2, "Nombre 2", "Descripcion 2"),
                Curso(3, "Nombre 3", "Descripcion 3"),
                Curso(4, "Nombre 4", "Descripcion 4"),
                Curso(5, "Nombre 5", "Descripcion 5")
            )
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Campo ID
        OutlinedTextField(
            value = idText,
            onValueChange = { idText = it },
            label = { Text("Id") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )

        // Campo Nombre del curso
        OutlinedTextField(
            value = nombreText,
            onValueChange = { nombreText = it },
            label = { Text("Nombre del curso") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        )

        // Botón Modificar
        Button(
            onClick = {
                val id = idText.toIntOrNull()
                if (id != null && nombreText.isNotBlank()) {
                    // Buscar y modificar el curso sin cambiar la posición en la lista
                    cursos = cursos.map { curso ->
                        if (curso.id == id) {
                            curso.copy(nombre = nombreText)
                        } else {
                            curso
                        }
                    }
                    // Limpiar campos después de modificar
                    idText = ""
                    nombreText = ""
                }
            },
            modifier = Modifier
                .padding(bottom = 8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF5C6BC0)
            )
        ) {
            Text("Modificar")
        }

        // Botón Ver Lista
        Button(
            onClick = { /* Acción para ver lista */ },
            modifier = Modifier.padding(bottom = 16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF5C6BC0)
            )
        ) {
            Text("Ver Lista")
        }

        // Lista de cursos
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(cursos, key = { it.id }) { curso ->
                CursoItem(curso)
            }
        }
    }
}

@Composable
fun CursoItem(curso: Curso) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Red, RoundedCornerShape(4.dp))
            .padding(16.dp)
    ) {
        Text(
            text = "Item -> ${curso.id} | ${curso.nombre} | ${curso.descripcion}",
            color = Color.Black,
            fontWeight = FontWeight.Medium
        )
    }
}