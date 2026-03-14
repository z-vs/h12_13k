package com.example.h12_13k

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlin.random.Random

val animalFacts = listOf(
    "Слоны — единственные животные, которые не умеют прыгать.",
    "У осьминога три сердца.",
    "Сердце креветки находится в её голове.",
    "Улитка может спать 3 года.",
    "Коалы спят до 22 часов в сутки.",
    "Тигры имеют полосатую кожу, а не только мех.",
    "Фламинго розовые из-за еды (водоросли и рачки).",
    "У жирафа черный язык, длиной до 50 см.",
    "Крокодилы глотают камни, чтобы нырять глубже.",
    "Летучие мыши — единственные млекопитающие, умеющие летать."
)

class AnimalViewModel : ViewModel() {
    var currentFact by mutableStateOf("Нажми кнопку, чтобы узнать факт!")
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun getRandomFact(): Flow<String> = flow {
        val loadTime = Random.nextLong(1500, 3000)
        delay(loadTime)

        val randomFact = animalFacts.random()
        emit(randomFact)
    }

    fun loadNewFact() {
        viewModelScope.launch {
            isLoading = true
            getRandomFact().collect { fact ->
                currentFact = fact
                isLoading = false
            }
        }
    }
}

@Composable
fun AnimalScreen(viewModel: AnimalViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Факты о животных", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier.fillMaxWidth().height(200.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                if (viewModel.isLoading) {
                    CircularProgressIndicator()
                } else {
                    Text(
                        text = viewModel.currentFact,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(onClick = { viewModel.loadNewFact() }) {
            Text("Новый факт!")
        }
    }
}