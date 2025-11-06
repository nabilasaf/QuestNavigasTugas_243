package com.example.questnavigastugas

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController

enum class Navigasi {
    Halaman,

    Detail,

    Fromulir
}
@Composable
fun DataApp (
    navController: NavHostController = rememberNavController(),
    modifier: Modifier
) {}