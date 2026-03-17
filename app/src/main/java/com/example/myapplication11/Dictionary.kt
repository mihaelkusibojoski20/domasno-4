package com.example.myapplication11

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DictionaryScreen(onBack: () -> Unit) {
    var input by remember { mutableStateOf("") }
    var results by remember { mutableStateOf(listOf<String>()) }

    val dictionary = mapOf(
        "apple" to "A fruit",
        "car" to "A vehicle",
        "dog" to "An animal",
        "computer" to "An electronic device",
        "phone" to "A communication device",
        "book" to "A source of knowledge"
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Dictionary") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            TextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Enter word") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val result = dictionary[input.lowercase()]
                    results = if (result != null) {
                        listOf("$input: $result")
                    } else {
                        listOf("No result found")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Search")
            }

            LazyColumn {
                items(results) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(4.dp)
                    ) {
                        Text(
                            text = item,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}

