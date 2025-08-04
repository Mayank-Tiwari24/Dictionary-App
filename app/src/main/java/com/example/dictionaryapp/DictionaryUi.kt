package com.example.dictionaryapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dictionaryapp.Api.apiViewmodel
import com.example.dictionaryapp.ApiModel.DictionaryModelItem
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.unit.sp


@Composable
fun DictionaryScreen(viewmodel: apiViewmodel) {
    val viewModel: apiViewmodel = viewModel()
    val wordMeaning by viewModel.wordMeaning.observeAsState()
    val errorMessage by viewModel.error.observeAsState()

    var searchQuery by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Enter a word") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { viewModel.fetchWordMeaning(searchQuery) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search")
        }

        Spacer(modifier = Modifier.height(16.dp))

        when {
            errorMessage != null -> {
                Text(text = "Error: $errorMessage", color = Color.Red)
            }

            wordMeaning != null -> {
                LazyColumn {
                    items(wordMeaning!!) { meaning ->
                        MeaningCard(meaning = meaning)
                    }
                }
            }
        }
    }
}

@Composable
fun MeaningCard(meaning: DictionaryModelItem) {
    Card (
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Text(text = meaning.word, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = meaning.meanings.joinToString(", ") { it.partOfSpeech },fontSize = 15.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = meaning.meanings.joinToString(", ") { it.definitions.joinToString { def -> def.definition } }, fontSize = 15.sp)
        }
    }
}
