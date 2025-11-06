package com.example.questnavigastugas.View

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.content.MediaType.Companion.Text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentDataType.Companion.Text
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.questnavigastugas.R

@OptIn (ExperimentalMaterial3Api::class)

@Composable
fun HalamanUtama (
    modifier: Modifier = Modifier,
    OnSubmitBtnClick : () -> Unit

) {
    val gambar = painterResource(id = R.drawable.gambar)
    Card(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(modifier = Modifier.fillMaxSize()
            .background(color = Color.DarkGray),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center) {
            Text(text = "Selamat Datang",
                fontSize = 40.sp,
                fontFamily = FontFamily.Serif,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(height = 20.dp))
            Image(painter = gambar,
                contentDescription = null,
                contentScale = ContentScale.Fit)
            Spacer(modifier = Modifier.height(height = 20.dp))
            Column(modifier = Modifier,
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {
                Text(text = "Nabiilah 'Afiifah Zalfaa' Safitri",
                    fontSize = 20.sp,
                    fontFamily = FontFamily.Serif,
                    color = Color.Black)
                Text(text = "20230140243",
                    fontSize =20.sp,
                    fontFamily = FontFamily.Serif,
                    color = Color.Black)
            }
            Spacer(modifier = Modifier.height(height = 20.dp))
            Button(modifier = Modifier.padding(horizontal = 50.dp)
                .width(width = 450.dp),
                onClick = OnSubmitBtnClick) {
                Text(stringResource(id = R.string.submit))
            }
        }

    }
}

