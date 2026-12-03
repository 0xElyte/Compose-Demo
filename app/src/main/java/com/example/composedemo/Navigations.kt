package com.example.composedemo

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BusinessCenter
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.ui.graphics.vector.ImageVector

interface Navigations {
    val route: String
}

object BottomTabNavigation : Navigations {
    override val route = "BottomTabNavigation"
}

object TaskApp : Navigations {
    const val TASKS_COMPLETED = "tasksCompleted"
    override val route = "TaskApp"
}

object ComposeQuadrantApp : Navigations {
    override val route = "ComposeQuadrantApp"
}

object ComposeTutorialApp : Navigations {
    override val route = "ComposeTutorialApp"
}

object LittleLemonApp : Navigations {
    override val route = "LittleLemonApp"
}

object HomePageApp : Navigations {
    override val route = "HomePageApp"
}

object LoginScreenApp : Navigations {
    override val route = "LoginScreenApp"
}

object AnimationDemoApp : Navigations {
    override val route = "AnimationDemoApp"
}

object WoofApp : Navigations {
    override val route = "WoofApp"
}

// ================ Bottom Tab Navigation ================
interface BottomNavItem {
    val title: String
    val icon: ImageVector
    val route: String
}

object TaskAppBottomNav : BottomNavItem {
    override val title = "Task App"
    override val icon = Icons.Default.Home
    override val route = TaskApp.route
}

object ComposeTutorialAppBottomNav : BottomNavItem {
    override val title = "Compose Tutorial"
    override val icon = Icons.Default.Home
    override val route = ComposeTutorialApp.route
}

object ComposeQuadrantAppBottomNav : BottomNavItem {
    override val title = "Compose Quadrant"
    override val icon = Icons.Default.ThumbUp
    override val route = ComposeQuadrantApp.route
}

object LittleLemonAppBottomNav : BottomNavItem {
    override val title = "Little Lemon"
    override val icon = Icons.Default.ShoppingCart
    override val route = LittleLemonApp.route
}

object LoginScreenAppBottomNav : BottomNavItem {
    override val title = "Login"
    override val icon = Icons.Default.Settings
    override val route = LoginScreenApp.route
}

object AnimationDemoBottomNav : BottomNavItem {
    override val title = "Animation Demo"
    override val icon = Icons.Default.PlayArrow
    override val route = AnimationDemoApp.route
}

object WoofAppBottomNav : BottomNavItem {
    override val title = "Woof App"
    override val icon = Icons.Default.BusinessCenter
    override val route = WoofApp.route
}

// Little Lemon Tabbed Navigation
interface LittleLemonTabDestinations {
    val route: String
    val icon: Int
    val title: String
}

object LittleLemonMenuScreen : LittleLemonTabDestinations {
    override val route = "Menu"
    override val icon = R.drawable.ic_menu
    override val title = "Menu"
}

object LittleLemonHomeScreen : LittleLemonTabDestinations {
    override val route = "Home"
    override val icon = R.drawable.ic_home
    override val title = "Home"
}

object LittleLemonLocationScreen : LittleLemonTabDestinations {
    override val route = "Location"
    override val icon = R.drawable.ic_location
    override val title = "Location"
}

// ================ Animation Demo Navigation ================
interface AnimationDemoNav {
    val route: String
}

object TextStylingDemoApp : AnimationDemoNav {
    override val route = "TextStylingAppDemo"
}