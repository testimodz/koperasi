package com.envy.koperasi.ui

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(var route: String, var icon: ImageVector, var title: String) {
    object Home : BottomNavItem("home", Icons.Default.Home, "Beranda")
    object Simpanan : BottomNavItem("simpanan", Icons.Default.Book, "Simpanan")
    object Pinjaman : BottomNavItem("pinjaman", Icons.Default.NoteAdd, "Pinjaman")
    object Transaksi : BottomNavItem("transaksi", Icons.Default.History, "Transaksi")
    object Profile : BottomNavItem("profile", Icons.Default.Person, "Profil")
}

@Composable
fun BottomBar(navController: NavController = rememberNavController()) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Simpanan,
        BottomNavItem.Pinjaman,
        BottomNavItem.Transaksi,
        BottomNavItem.Profile
    )
    NavigationBar(
        containerColor = Color.White,
        contentColor = MaterialTheme.colorScheme.primary
    ) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { Text(item.title) },
                selected = currentRoute == item.route,
                onClick = {
                    if (currentRoute != item.route) {
                        navController.navigate(item.route) {
                            launchSingleTop = true
                        }
                    }
                }
            )
        }
    }
}
