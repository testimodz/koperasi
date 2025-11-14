package com.envy.koperasi

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.envy.koperasi.ui.BottomBar
import com.envy.koperasi.ui.home.HomeScreen
import com.envy.koperasi.ui.login.LoginActivity
import com.envy.koperasi.ui.pinjaman.PinjamanScreen
import com.envy.koperasi.ui.profile.ProfileScreen
import com.envy.koperasi.ui.simpanan.SimpananScreen
import com.envy.koperasi.ui.theme.KoperasiTheme
import com.envy.koperasi.ui.transaksi.TransaksiScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KoperasiTheme {
                MainApp()
            }
        }
    }
}

@Composable
fun MainApp() {
    val navController = rememberNavController()
    val currentBackStackEntry = navController.currentBackStackEntryAsState()

    // Tentukan list screen yang akan memiliki bottomBar
    val bottomBarScreens = listOf("home", "simpanan", "pinjaman", "transaksi", "profile")

    Scaffold(
        bottomBar = {
            if (currentBackStackEntry.value?.destination?.route in bottomBarScreens) {
                BottomBar(navController = navController)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") { HomeScreen() }
            composable("simpanan") { SimpananScreen() }
            composable("pinjaman") { PinjamanScreen() }
            composable("transaksi") { TransaksiScreen() }
            composable("profile") {
                ProfileScreen(
                    onLogoutClick = {
                        // Logout logic
                        navController.context.startActivity(
                            Intent(navController.context, LoginActivity::class.java).apply {
                                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                            }
                        )
                    },
                    onChangePasswordClick = {
                        // TODO: Navigasi ganti password
                    }
                )
            }
        }
    }
}
