package com.example.partiejetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.partiejetpackcompose.ui.theme.PartiejetpackcomposeTheme

// 1. La classe principale de votre écran Android
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PremiereComposante()
        }
    }
}

@Composable
fun PremiereComposante() {
    Text("bounjour")
}

@Composable
fun MyTitre() {
    var s = ""
    for(i in 1..100){
        s+= i.toString()
    }
    Text(s,Modifier.padding(40.dp),fontSize = 30.sp)
}