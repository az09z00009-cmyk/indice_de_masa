package orozco.omar.indice_de_masa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import orozco.omar.indice_de_masa.ui.theme.Indice_de_masaTheme
import androidx.compose.runtime.getValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            pantalla_indice() //funcion del comportamiento del programa
        }
    }
}




@Preview(showBackground = true)
@Composable
fun pantalla_indice(){

    // variables reactivas para el calculo del indice:
    var peso by remember { mutableStateOf(TextFieldValue("")) }
    var altura by remember { mutableStateOf(TextFieldValue("")) }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        //espacio entre cada item
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ){

        Spacer(modifier = Modifier.height(32.dp)) // espacio vacío arriba

        Text(text = "Calculadora de IMC", style = MaterialTheme.typography.headlineMedium)

        //fila
        Row(   modifier = Modifier.fillMaxWidth(), //abarca el espacio nesesario
                // espacio entre campos
                horizontalArrangement = Arrangement.spacedBy(12.dp)
        ){
            OutlinedTextField( // campo en donde se introdice el peso
                value = peso,
                onValueChange = { peso = it },
                label = { Text("Peso [kg]") },
                modifier = Modifier.weight(1f) // ocupa mitad del ancho
            )

            OutlinedTextField( // campo en donde se introdice el peso
                value = altura,
                onValueChange = { altura = it },
                label = { Text("altura en [m]") },
                modifier = Modifier.weight(1f) // ocupa mitad del ancho
            )

        }

        Spacer(modifier = Modifier.height(32.dp)) // espacio vacío arriba

        Button(
            onClick = { //si es clikeado
                //extracion de numero flotante
                //o declaracion nula
                val p = peso.text.toDoubleOrNull()
                val a = altura.text.toDoubleOrNull()
                //condicional para no resibir datos nulos
                if (p != null && a != null && a > 0) {
                    val imc = p / (a * a)
                    resultado = String.format("Tu IMC es: %.2f", imc)
                } else {
                    resultado = "Por favor ingresa valores válidos"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular IMC")
        }

        if (resultado.isNotEmpty()) {// si el resultado no esta vacio muestra el resultado
            Text(text = resultado, style = MaterialTheme.typography.bodyLarge)
        }

    }
}


@Composable
fun GreetingPreview() {
    Indice_de_masaTheme {
        Greeting("Android")
    }
}

@Composable
fun Greeting(x0: String) {
    TODO("Not yet implemented")
}