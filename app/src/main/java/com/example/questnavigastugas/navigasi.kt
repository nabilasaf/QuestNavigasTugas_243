package com.example.questnavigastugas

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

enum class Navigasi {
    Halaman,

    Detail,

    Fromulir
}
@Composable
fun DataApp (
    navController: NavHostController = rememberNavController(),
    modifier: Modifier
) {
    Scaffold { isiRuang ->
        NavHost(
            navController = navController,
            startDestination = Navigasi.Halaman.name,
            modifier = Modifier.padding(isiRuang)
        ) {
            //composable(route = Navigasi.Halaman.name) {
                //HalamanUtama(
                    //OnSubmitBtnClick = {
                  //      navController.navigate(Navigasi.Detail.name)
                //    }
              //  )
            //}
            //composable (route = Navigasi.Detail.name){
                //TampilData(
                  //  OnBackBtnClick = {cancelAndBackToHalaman(navController)},
                //    OnFormBtnClick = { Navigasi.Fromulir.name}
              //  )
            //}
            //composable (route = Navigasi.Fromulir.name){
                //Formulir(
                  //  OnBackBtnClick = {cancelAndBackToDetail(navController)
                    //}
                //)
           // }
        }
    }
}

private fun cancelAndBackToHalaman(navController: NavHostController){
    navController.popBackStack(Navigasi.Halaman.name, inclusive = false)
}

private fun cancelAndBackToDetail(navController: NavHostController){
    navController.popBackStack(Navigasi.Detail.name, inclusive = false)
}