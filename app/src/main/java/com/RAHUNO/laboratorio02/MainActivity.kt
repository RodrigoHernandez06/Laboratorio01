package com.RAHUNO.laboratorio02

import android.R.attr.value
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsEndWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.RAHUNO.laboratorio02.ui.theme.Laboratorio01Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Layout()
        }
    }
}


@Composable
@Preview
fun Layout(){
    val user: MutableState<String> = remember { mutableStateOf("") }
    val userList = remember { mutableStateListOf<String>()}
    Spacer(Modifier.padding(16.dp))
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 0.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
    ) {
        TextField(
            value = user.value,
            onValueChange = {
                user.value = it
            }
        )
        Button(
            modifier = Modifier
                .padding(horizontal = 0.dp, vertical = 16.dp),
            onClick = {
                userList.add(user.value)
                user.value = ""
            }
        ) {
            Text("Guardar", style = TextStyle(
                fontSize = 20.sp,

            ))
        }
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Listado de nombres y posición en la lista",
                Modifier.padding(horizontal = 10.dp)
                        .weight(0.5f),
            )

            Button(
                modifier = Modifier
                    .padding(horizontal = 10.dp, vertical = 16.dp)
                    .weight(0.2f),
                onClick = {
                    userList.clear()
                },
            ) {
                Text("Vaciar")
            }
        }
        LazyColumn {
            itemsIndexed(userList.toList()) { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Text(
                        text = item
                    )
                    Text(
                        text = (index + 1).toString()
                    )
                }

            }
        }
    }

}