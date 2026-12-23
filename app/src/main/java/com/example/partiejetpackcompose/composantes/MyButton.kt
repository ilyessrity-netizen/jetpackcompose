package com.example.partiejetpackcompose.composantes

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MyButton(ds : String) {
    Button(onClick = {}){ Text(ds,Modifier.padding(40.dp),fontSize = 30.sp)}

}
