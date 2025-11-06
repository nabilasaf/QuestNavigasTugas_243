package com.example.questnavigastugas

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
import com.example.questnavigastugas.View.Formulir
import com.example.questnavigastugas.View.HalamanUtama
import com.example.questnavigastugas.View.TampilData
import com.example.questnavigastugas.ui.theme.QuestNavigasTugasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            QuestNavigasTugasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Formulir(
                        modifier = Modifier.padding(innerPadding),
                        onBackBtnClick = {}
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    QuestNavigasTugasTheme {
        Greeting("Android")
    }
}