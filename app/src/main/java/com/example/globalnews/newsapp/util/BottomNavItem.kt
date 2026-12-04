package com.example.globalnews.newsapp.util

import androidx.compose.ui.graphics.vector.ImageVector
import com.example.globalnews.presentation.screen.main.navigation.MainScreenNavigationRoute

data class BottomNavItem (
    val icon: ImageVector,
    val titleResId: Int,
    val route: MainScreenNavigationRoute
) {
}