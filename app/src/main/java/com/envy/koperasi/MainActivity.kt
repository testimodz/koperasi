package com.envy.koperasi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.envy.koperasi.ui.BottomBar
import com.envy.koperasi.ui.home.HomeScreen
import com.envy.koperasi.ui.login.LoginActivity
import com.envy.koperasi.ui.pinjaman.PinjamanScreen
import com.envy.koperasi.ui.profile.ProfileScreen
import com.envy.koperasi.ui.simpanan.SimpananScreen
import com.envy.koperasi.ui.transaksi.TransaksiScreen
import com.envy.koperasi.ui.theme.KoperasiTheme
import dagger.hilt.android.AndroidEntryPoint
import android.content.Intent

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KoperasiTheme {
                val navController = rememberNavController()
                MainAppNavigator(navController)
            }
        }
    }
}

@Composable
fun MainAppNavigator(navController: NavHostController) {
    NavHost(navController, "home") {
        composable("home") { HomeScreen() }
        composable("simpanan") { SimpananScreen() }
        composable("pinjaman") { PinjamanScreen() }
        composable("transaksi") { TransaksiScreen() }
        composable("profile") {
            ProfileScreen(
                onLogoutClick = {
                    // Logout logic dan pindah ke LoginActivity
                    navController.context.startActivity(
                        Intent(navController.context, LoginActivity::class.java).apply {
                            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                        }
                    )
                },
                onChangePasswordClick = {
                    // TODO: Navigasi ke ganti password
                }
            )
        }
    }
}

@Composable
fun AppScaffold(navController: NavHostController) {
    Scaffold(
        bottomBar = { BottomBar(navController) }
    ) { paddingItems ->
        NavHost(
            navController = navController,
            startDestination = "home",
            Modifier.padding(paddingItems)
        ) {
            composable("home") { HomeScreen() }
            composable("simpanan") { SimpananScreen() }
            composable("pinjaman") { PinjamanScreen() }
            composable("transaksi") { TransaksiScreen() }
            composable("profile") {
                ProfileScreen(
                    onLogoutClick = {
                        navController.context.startActivity(
                            Intent(navController.context, LoginActivity::class.java).apply {
                                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                            }
                        )
                    },
                    onChangePasswordClick = {
                        // TODO: Navigasi ke ganti password
                    }
                )
            }
        }
    }
}
