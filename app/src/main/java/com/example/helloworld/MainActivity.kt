package com.example.helloworld

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.helloworld.ui.theme.HelloWorldTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            HelloWorldTheme {
                Scaffold() { paddingValues ->
                Greeting(
                    modifier = Modifier.padding(paddingValues),
                    text = "Hello World")
            } }

        }
    }

    @Composable
    private fun Greeting(
        modifier: Modifier = Modifier,
        text: String,

        ) {

        val words = text.split(" ")
            .map{ word ->
            word.filter {it.isLetter()}.uppercase()
        }

        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(8.dp)
                .background(MaterialTheme.colorScheme.background),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            words.forEachIndexed { rowIndex, word ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    for ((index, char) in word.withIndex()) {
                        Box(
                            modifier = modifier
                                .background(color = if(rowIndex % 2 == 0){
                                    val isYellow = Random.nextBoolean()
                                    if (isYellow){
                                        MaterialTheme.colorScheme.tertiary
                                    }else{
                                        MaterialTheme.colorScheme.secondary
                                    }
                                }else{
                                    MaterialTheme.colorScheme.primary
                                })

                                .fillMaxWidth()
                                .weight(1f)
                                .aspectRatio(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                textAlign = TextAlign.Center,
                                text = char.toString(),
                                fontWeight = FontWeight.ExtraBold,
                                color = MaterialTheme.colorScheme.onPrimary,
                                fontSize = 20.sp,
                            )
                        }

                    }
                }
            }
        }


    }

}
