
package com.stremnogram.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class DemoGift(
    val title: String,
    val number: String,
    val count: String,
    val comment: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var gift by remember { mutableStateOf("") }
            var number by remember { mutableStateOf("") }
            var count by remember { mutableStateOf("1") }
            var comment by remember { mutableStateOf("") }
            var sentGifts by remember { mutableStateOf(emptyList<DemoGift>()) }

            MaterialTheme(colorScheme = darkColorScheme()) {
                Column(
                    Modifier.fillMaxSize()
                        .background(Color(0xFF17212B))
                        .padding(16.dp)
                ) {
                    Text(
                        "StremnoGram · демо-переписка",
                        fontSize = 22.sp,
                        color = Color.White
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "ДЕМО — эти подарки не отправляются в Telegram",
                        color = Color(0xFFFFCC80),
                        style = MaterialTheme.typography.labelLarge
                    )
                    Spacer(Modifier.height(12.dp))
                    Text("Переписка с тестовым контактом", color = Color.LightGray)
                    Spacer(Modifier.height(8.dp))

                    LazyColumn(
                        modifier = Modifier.weight(1f).fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(sentGifts) { sentGift ->
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = Alignment.CenterEnd
                            ) {
                                Card(
                                    modifier = Modifier.fillMaxWidth(0.9f),
                                    colors = CardDefaults.cardColors(
                                        containerColor = Color(0xFF2B5278)
                                    )
                                ) {
                                    Column(Modifier.padding(12.dp)) {
                                        Text("Вы · демо", color = Color(0xFFB8D7F2))
                                        Text(sentGift.title, color = Color.White)
                                        Text(
                                            "Номер: ${sentGift.number} · Количество: ${sentGift.count}",
                                            color = Color.White
                                        )
                                        if (sentGift.comment.isNotBlank()) {
                                            Text(sentGift.comment, color = Color.LightGray)
                                        }
                                        Text(
                                            "Локальная симуляция",
                                            color = Color(0xFFFFCC80),
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(
                        value = gift,
                        onValueChange = { gift = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Название подарка") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = number,
                        onValueChange = { number = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Номер подарка") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = count,
                        onValueChange = { count = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Количество") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = comment,
                        onValueChange = { comment = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Комментарий") },
                        singleLine = true
                    )
                    Spacer(Modifier.height(8.dp))
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            sentGifts = sentGifts + DemoGift(
                                title = gift.ifBlank { "Подарок" },
                                number = number,
                                count = count,
                                comment = comment
                            )
                            gift = ""
                            number = ""
                            count = "1"
                            comment = ""
                        }
                    ) {
                        Text("Показать подарок от себя")
                    }
                }
            }
        }
    }
}
