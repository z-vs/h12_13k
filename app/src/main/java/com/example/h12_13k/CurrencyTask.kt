package com.example.h12_13k

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

class CurrencyViewModel : ViewModel() {

    private val _currency = MutableStateFlow(90.0)
    val currency = _currency.asStateFlow()

    init {
        viewModelScope.launch {
            while (true) {
                delay(5000)
                generateNewRate()
            }
        }
    }

    fun forceUpdate() {
        generateNewRate()
    }

    private fun generateNewRate() {
        val volatility = Random.nextDouble(-2.0, 2.0)
        val newRate = 90.5 + volatility
        _currency.value = newRate
    }
}

@Composable
fun CurrencyScreen(viewModel: CurrencyViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {
    val rate by viewModel.currency.collectAsStateWithLifecycle()
    var previousRate by remember { mutableDoubleStateOf(rate) }
    val color = if (rate >= previousRate) Color.Green else Color.Red
    val arrow = if (rate >= previousRate) "↑" else "↓"

    SideEffect {
        previousRate = rate
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Курс USD -> RUB", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier.size(200.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "%.2f ₽".format(rate),
                        fontSize = 40.sp,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = arrow,
                        fontSize = 40.sp,
                        color = color
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        Text("Последнее обновление: только что")
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { viewModel.forceUpdate() }) {
            Text("Обновить сейчас")
        }
    }
}