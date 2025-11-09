package com.example.calculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.example.calculadora.ui.theme.CalculadoraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculadoraApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculadoraApp() {

    var valor1 by remember { mutableStateOf("") }
    var valor2 by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    fun calcular(op: Char) {
        val n1 = valor1.toDoubleOrNull()
        val n2 = valor2.toDoubleOrNull()

        resultado = when {
            n1 == null || n2 == null -> "Entrada inválida"
            op == '+' -> (n1 + n2).toString()
            op == '-' -> (n1 - n2).toString()
            op == '×' -> (n1 * n2).toString()
            op == '÷' && n2 != 0.0 -> (n1 / n2).toString()
            op == '÷' && n2 == 0.0 -> "Erro (divisão por zero)"
            else -> ""
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedTextField(
            value = valor1,
            onValueChange = { valor1 = it },
            label = { Text(text = "Valor 1") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = valor2,
            onValueChange = { valor2 = it },
            label = { Text(text = "Valor 2") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            listOf('+', '-', '×', '÷').forEach { simbolo ->
                Button(
                    onClick = { calcular(simbolo) },
                    shape = CircleShape,
                    modifier = Modifier.size(64.dp)
                ) {
                    Text(text = simbolo.toString(), style = MaterialTheme.typography.titleLarge)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Resultado: $resultado",
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCalculadora() {
    CalculadoraTheme {
        CalculadoraApp()
    }
}
