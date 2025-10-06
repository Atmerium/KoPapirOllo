package com.example.kopapirollo

import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kopapirollo.ui.theme.KoPapirOlloTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KoPapirOllo()
        }
    }
}

@Composable
fun KoPapirOllo() {
    var NPCchoise by remember { mutableStateOf( value = 0) }
    var uzenet by remember { mutableStateOf(value = "") }
    var wins by remember { mutableStateOf( value = 0) }
    var backgroundColor by remember { mutableStateOf(Color.White) }

    fun game(valasztott:Int){
        NPCchoise = Random.nextInt(1,4)
        var eredmenyuzenet = ""
        if (valasztott == NPCchoise){
            backgroundColor = Color.LightGray
            eredmenyuzenet = "Döntetlen"
        } else if ((valasztott == 1 && NPCchoise == 3) || (valasztott == 2 && NPCchoise == 1) || (valasztott == 3 && NPCchoise == 2)){
            backgroundColor = Color.Green
            eredmenyuzenet = "Nyertél"
            wins++
        } else {
            backgroundColor = Color.Red
            eredmenyuzenet = "Vesztettél"
        }
        uzenet = "A gép választása: ${valasztasNev(NPCchoise)}\n A te választásod: ${valasztasNev(valasztott)}\n Te eredményed: $eredmenyuzenet.\n"

    }

    Column(
        modifier = Modifier.fillMaxSize()
            .background(backgroundColor),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Kő-Papír-Olló", fontSize = 30.sp)
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(onClick = {game(1)}) {
                Text(text = "Kő")
            }
            Button(onClick = {game(2)}) {
                Text(text = "Papír")
            }
            Button(onClick = {game(3)}) {
                Text(text = "Olló")
            }

        }

        Text(text = uzenet, fontSize = 20.sp, modifier = Modifier.padding(top = 24.dp))
        Text(text = "Győzelmek: $wins", fontSize = 18.sp, modifier = Modifier.padding(top = 12.dp))
    }



}
fun valasztasNev(szam: Int): String{
    if (szam == 1){
        return "Kő"
    } else if (szam == 2){
        return "Papír"
    } else if (szam == 3) {
        return "Olló"
    }
    else{
        return ""
    }
}


