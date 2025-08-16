package com.example.multimodulecomposeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.multimodulecomposeapp.feature.home.HomeScreen
import com.example.multimodulecomposeapp.feature.profile.ProfileScreen
import com.example.multimodulecomposeapp.feature.search.SearchScreen

class MainActivity : ComponentActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContent { App() }
	}
}

private enum class BottomTab(val route: String, val label: String, val icon: ImageVector) {
	Home("home", "Home", Icons.Filled.Home),
	Search("search", "Search", Icons.Filled.Search),
	Profile("profile", "Profile", Icons.Filled.AccountCircle)
}

@Composable
private fun App() {
	val navController = rememberNavController()
	val items = listOf(BottomTab.Home, BottomTab.Search, BottomTab.Profile)

	Scaffold(
		bottomBar = {
			NavigationBar {
				val navBackStackEntry by navController.currentBackStackEntryAsState()
				val currentDestination = navBackStackEntry?.destination
				items.forEach { item ->
					NavigationBarItem(
						selected = currentDestination?.route == item.route,
						onClick = {
							navController.navigate(item.route) {
								popUpTo(navController.graph.findStartDestination().id) {
									saveState = true
								}
								launchSingleTop = true
								restoreState = true
							}
						},
						icon = { Icon(item.icon, contentDescription = item.label) },
						label = { Text(item.label) }
					)
				}
			}
		}
	) { paddingValues ->
		NavHost(
			navController = navController,
			startDestination = BottomTab.Home.route
		) {
			composable(BottomTab.Home.route) { HomeScreen() }
			composable(BottomTab.Search.route) { SearchScreen() }
			composable(BottomTab.Profile.route) { ProfileScreen() }
		}
	}
}