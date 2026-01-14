package id.antasari.p5datasave_230104040224.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun SharedPrefsScreen() {

    val context = LocalContext.current
    val sharedPref = context.getSharedPreferences(
        "keva_prefs_230104040224",
        Context.MODE_PRIVATE
    )

    // Input state
    var name by remember { mutableStateOf("") }
    var nim by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(false) }
    var darkMode by remember { mutableStateOf(false) }

    // Saved preview
    var savedName by remember { mutableStateOf("-") }
    var savedNim by remember { mutableStateOf("-") }
    var savedRemember by remember { mutableStateOf("No") }
    var savedDarkMode by remember { mutableStateOf("Off") }

    LaunchedEffect(Unit) {
        savedName = sharedPref.getString("name", "-") ?: "-"
        savedNim = sharedPref.getString("nim", "-") ?: "-"
        savedRemember =
            if (sharedPref.getBoolean("remember", false)) "Yes" else "No"
        savedDarkMode =
            if (sharedPref.getBoolean("dark_mode", false)) "On" else "Off"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Avatar
        Box(
            modifier = Modifier
                .size(72.dp)
                .background(
                    color = MaterialTheme.colorScheme.primary,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(36.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text("Keva", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        // MAIN CARD
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    "SharedPreferences Demo",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = nim,
                    onValueChange = { nim = it },
                    label = { Text("NIM (Student ID)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                // Remember Me
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Remember Me", fontWeight = FontWeight.Medium)
                        Text(
                            "Keep me logged in",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Switch(
                        checked = rememberMe,
                        onCheckedChange = { rememberMe = it }
                    )
                }

                // Dark Mode
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Dark Mode Preference", fontWeight = FontWeight.Medium)
                        Text(
                            "Toggle theme preference",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Switch(
                        checked = darkMode,
                        onCheckedChange = { darkMode = it }
                    )
                }

                // Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(
                        shape = RoundedCornerShape(50),
                        onClick = {
                            with(sharedPref.edit()) {
                                putString("name", name)
                                putString("nim", nim)
                                putBoolean("remember", rememberMe)
                                putBoolean("dark_mode", darkMode)
                                apply()
                            }
                        }
                    ) {
                        Text("SAVE")
                    }

                    OutlinedButton(
                        shape = RoundedCornerShape(50),
                        onClick = {
                            savedName =
                                sharedPref.getString("name", "-") ?: "-"
                            savedNim =
                                sharedPref.getString("nim", "-") ?: "-"
                            savedRemember =
                                if (sharedPref.getBoolean("remember", false)) "Yes" else "No"
                            savedDarkMode =
                                if (sharedPref.getBoolean("dark_mode", false)) "On" else "Off"
                        }
                    ) {
                        Text("READ")
                    }

                    OutlinedButton(
                        shape = RoundedCornerShape(50),
                        onClick = {
                            sharedPref.edit().clear().apply()
                            name = ""
                            nim = ""
                            rememberMe = false
                            darkMode = false
                            savedName = "-"
                            savedNim = "-"
                            savedRemember = "No"
                            savedDarkMode = "Off"
                        }
                    ) {
                        Text("CLEAR")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // PREVIEW CARD
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Saved Data Preview", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Name : $savedName")
                Text("NIM : $savedNim")
                Text("Remember : $savedRemember")
                Text("Dark Mode : $savedDarkMode")
            }
        }
    }
}
