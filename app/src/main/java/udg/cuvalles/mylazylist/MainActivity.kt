package udg.cuvalles.mylazylist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import udg.cuvalles.mylazylist.ui.theme.MyLazyListTheme

class MainActivity : ComponentActivity() {
    //Definicion de objeto para la clase Data
    val personas = arrayListOf<Data>(
        Data(R.drawable.person01, "Juan Perez", "Programador Web", 84),
        Data(R.drawable.person02, "Martha Diaz", "Programador Web", 104),
        Data(R.drawable.person03, "Alejandro Rubio", "Programador Web", 4),
        Data(R.drawable.person04, "Ruth Rodriguez", "Programador Web", 278),
        Data(R.drawable.person05, "Martin Alvarez", "Programador Web", 2),
        Data(R.drawable.person06, "Jorge Fasuto", "Programador Web", 19),
        Data(R.drawable.person07, "Berenice Huerta", "Programador Web", 27)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyLazyListTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        myColum()
                        //VisibilityExpansionExample()
                        //Mandar llamar a funcinón de Rows
                       // myRowLazy()
                    }
                }
            }
        }
    }

    @Composable
    fun myColum(modifier: Modifier = Modifier) {
        var isExpanded by remember { mutableStateOf(false) }
        val datos01 = listOf(
            "Lunes",
            "Marte",
            "Miercoles",
            "Jueves",
            "Viernes",
            "Sabado",
            "Domingo"
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
        ) {
            item {
                Text(
                    text = "Personal"
                )
            }
            items(personas) { item ->
                Card(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                        .background(color = MaterialTheme.colorScheme.onSecondary)
                ) {
                    Row() {
                        // Agregar imagen
                        Image(
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape),
                            contentScale = ContentScale.Crop,
                            painter = painterResource(id = item.foto),
                            contentDescription = item.desription )
                        Spacer(modifier = Modifier.size(10.dp))
                        Column() {
                            Text(text = item.nombre)
                            Text(text = item.desription)
                        }
                        Spacer(modifier = Modifier.size(10.dp))
                        Button(onClick = { isExpanded = !isExpanded }) {
                            Text(if (isExpanded) "Ocultar" else "Más..")
                        }

                    }

                }

            }
        }
    }

    @Composable
    fun VisibilityExpansionExample() {
        var isExpanded by remember { mutableStateOf(false) }
        Column(modifier = Modifier.padding(16.dp)) {
            Button(onClick = { isExpanded = !isExpanded }) {
                Text(if (isExpanded) "Ocultar Detalles" else "Mostrar Detalles")
            }
            // AnimatedVisibility maneja el fade y el slide por ti
            AnimatedVisibility(
                visible = isExpanded,
                enter = slideInVertically() + fadeIn(),
                exit = slideOutVertically() + fadeOut()
            ) {
                Text(
                    "¡Sorpresa! Este texto aparece con un deslizamiento y desvanecimiento suaves.",
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }



    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        MyLazyListTheme {
            myColum()
            //VisibilityExpansionExample()
            //myRowLazy()
        }
    }
}