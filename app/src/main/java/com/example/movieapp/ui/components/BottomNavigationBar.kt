package com.example.movieapp.ui.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MainBottomNavigation(
    currentRoute: String,
    onItemSelected: (String) -> Unit
) {
    val navigationItems = listOf(
        NavigationItem(
            route = "home",
            icon = Icons.Default.Home
        ),
        NavigationItem(
            route = "list",
            icon = Icons.AutoMirrored.Filled.List
        ),
        NavigationItem(
            route = "watch",
            icon = Icons.Default.PlayArrow
        ),
        NavigationItem(
            route = "notifications",
            icon = Icons.Default.Notifications
        )
    )

    NavigationBar(
        containerColor = Color.Black,
        modifier = Modifier.height(70.dp)
    ) {
        navigationItems.forEach { item ->
            NavigationBarItem(
                icon = {
                    Icon(
                        item.icon,
                        contentDescription = getScreenTitle(item.route),
                        modifier = Modifier.size(28.dp)
                    )
                },
                selected = currentRoute == item.route,
                onClick = { onItemSelected(item.route) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color.White,
                    unselectedIconColor = Color.LightGray,
                    selectedTextColor = Color.White,
                    unselectedTextColor = Color.LightGray,
                    indicatorColor = Color.Green
                ),
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}

private fun getScreenTitle(route: String): String {
    return when (route) {
        "home" -> "Главная"
        "list" -> "Список"
        "watch" -> "Смотреть"
        "notifications" -> "Уведомления"
        else -> ""
    }
}

data class NavigationItem(
    val route: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)