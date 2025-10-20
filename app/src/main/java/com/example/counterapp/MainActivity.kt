package com.example.counterapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.counterapp.ui.theme.CounterAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val viewModel : CounterViewModel by viewModels()

        setContent {
            CounterApp(viewModel)
        }
    }
}


@Composable
fun CounterApp(counterViewModel: CounterViewModel){
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,

        ) {
        Text("Counter value",
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            fontSize = 30.sp,
            textAlign = TextAlign.Center
        )
        Text("${counterViewModel.count}",
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            fontSize = 20.sp,
            textAlign = TextAlign.Center)
       Row(horizontalArrangement = Arrangement.SpaceBetween,
           modifier = Modifier.fillMaxWidth().padding(8.dp)){
           Button(onClick = {counterViewModel.decrement()}) {
               Text("-", modifier = Modifier.padding(8.dp))
           }

           Button(onClick = {counterViewModel.increment()}) {
               Text("+", modifier = Modifier.padding(12.dp))
           }
       }


    }

}
