package com.example.questnavigastugas.View

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.questnavigastugas.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TampilData (
    modifier: Modifier = Modifier,
    onformBtnClick: () -> Unit,
    onBackBtnClick:()-> Unit
){
    val items = listOf(
        Pair(stringResource(id= R.string.nama_lengkap), "Nabiilah 'Afiifah Zalfaa' Safitri"),
        Pair(stringResource(id= R.string.jenis_kelamin), "Perempuan"),
        Pair(stringResource(id= R.string.status_perkawinan), "Belum Menikah"),
        Pair(stringResource(id= R.string.alamat), "Di Hati mu")
    )
    Column(modifier = Modifier,
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally){

    }


}