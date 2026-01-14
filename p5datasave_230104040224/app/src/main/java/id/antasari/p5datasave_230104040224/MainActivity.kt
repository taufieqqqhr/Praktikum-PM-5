package id.antasari.p5datasave_230104040224

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import id.antasari.p5datasave_230104040224.ui.screens.AboutScreen
import id.antasari.p5datasave_230104040224.ui.theme.KevaTheme
import id.antasari.p5datasave_230104040224.ui.screens.SharedPrefsScreen
import id.antasari.p5datasave_230104040224.ui.screens.FileHandlingScreen




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KevaTheme {
                MainApp()
            }
        }
    }
}

@Composable
fun MainApp() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("home") },
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("prefs") },
                    icon = { Icon(Icons.Default.Settings, null) },
                    label = { Text("SharedPrefs") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("files") },
                    icon = { Icon(Icons.Default.List, null) },
                    label = { Text("Files") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate("about") },
                    icon = { Icon(Icons.Default.Info, null) },
                    label = { Text("About") }
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("home") { HomeScreen() }
            composable("prefs") { SharedPrefsScreen() }
            composable("files") { FileHandlingScreen() }
            composable("about") { AboutScreen() }
        }
    }
}
