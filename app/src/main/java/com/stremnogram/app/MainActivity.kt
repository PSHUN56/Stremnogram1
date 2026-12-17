
package com.stremnogram.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var gift by remember { mutableStateOf("") }
            var number by remember { mutableStateOf("") }
            var count by remember { mutableStateOf("1") }
            var comment by remember { mutableStateOf("") }

            MaterialTheme(colorScheme = darkColorScheme()) {
                Column(
                    Modifier.fillMaxSize()
                        .background(Color(0xFF17212B))
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("StremnoGram", fontSize = 28.sp, color = Color.White)
                    Spacer(Modifier.height(24.dp))
                    Text("Демонстрационные подарки", color = Color.White)
                    Spacer(Modifier.height(15.dp))

                    OutlinedTextField(gift, { gift = it }, label = { Text("Название подарка") })
                    OutlinedTextField(number, { number = it }, label = { Text("Номер подарка") })
                    OutlinedTextField(count, { count = it }, label = { Text("Количество") })
                    OutlinedTextField(comment, { comment = it }, label = { Text("Комментарий") })

                    Spacer(Modifier.height(20.dp))
                    Button(onClick = {
                        gift = ""
                        number = ""
                        count = "1"
                        comment = ""
                    }) {
                        Text("Добавить демо-подарок")
                    }
                }
            }
        }
    }
}
