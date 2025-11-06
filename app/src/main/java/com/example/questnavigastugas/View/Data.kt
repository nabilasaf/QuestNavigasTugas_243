package com.example.questnavigastugas.View

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.questnavigastugas.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TampilData (
    modifier: Modifier = Modifier,
    onformBtnClick: () -> Unit,
    onBackBtnClick:()-> Unit
) {
    val items = listOf(
        Pair(stringResource(id = R.string.nama_lengkap), "Nabiilah 'Afiifah Zalfaa' Safitri"),
        Pair(stringResource(id = R.string.jenis_kelamin), "Perempuan"),
        Pair(stringResource(id = R.string.status_perkawinan), "Belum Menikah"),
        Pair(stringResource(id = R.string.alamat), "Di Hati mu")
    )
    Scaffold(
        modifier = Modifier.padding(top = 70.dp),
        {
            TopAppBar(
                title = {
                    Text(
                        stringResource(id = R.string.list),
                        fontFamily = FontFamily.Serif,
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(colorResource(id = R.color.teal_700))
            )
        }) { isiRuang ->
        Column(
            modifier = Modifier.padding(isiRuang),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column (modifier = Modifier.padding(dimensionResource(id = R.dimen.padding_medium)),
                verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.padding_small))){
                items.forEach { item ->
                    Column {
                        Text(
                            text = item.first.uppercase(),
                            fontSize = 16.sp
                        )
                        Text(
                            text = item.second,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Cursive, fontSize = 22.sp
                        )
                    }
                    HorizontalDivider(thickness = 1.dp, color = Color.Black)
                }
            }
            Spacer(modifier = Modifier.height(height = 30.dp))
            Button(
                modifier = Modifier.padding(horizontal = 50.dp)
                    .width(width = 450.dp),
                onClick = onBackBtnClick
            ) {
                Text(stringResource(id = R.string.back))
            }
            Spacer(modifier = Modifier.height(height = 30.dp))
            Button(
                modifier = Modifier.padding(horizontal = 50.dp)
                    .width(width = 450.dp),
                onClick = onBackBtnClick
            ) {
                Text(stringResource(id = R.string.form))
            }
        }
    }
}
