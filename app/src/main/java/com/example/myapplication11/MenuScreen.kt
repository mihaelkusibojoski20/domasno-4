package com.example.myapplication11

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    onPathway1: () -> Unit,
    onPathway2: () -> Unit,
    onDictionary: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Compose Exercises") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(onClick = onPathway1, modifier = Modifier.fillMaxWidth()) {
                Text("Pathway 1")
            }

            Button(onClick = onPathway2, modifier = Modifier.fillMaxWidth()) {
                Text("Pathway 2")
            }

            Button(onClick = onDictionary, modifier = Modifier.fillMaxWidth()) {
                Text("Dictionary App")
            }
        }
    }
}