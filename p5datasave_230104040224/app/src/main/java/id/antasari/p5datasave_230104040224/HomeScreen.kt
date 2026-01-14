package id.antasari.p5datasave_230104040224

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3F6F9))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // ===== ICON HEADER =====
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(Color(0xFF2ECC71), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = null,
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Keva",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Keep-Value Data Saver Lab",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(12.dp))

        AssistChip(
            onClick = {},
            label = { Text("Educational Practicum Project") }
        )

        Spacer(modifier = Modifier.height(24.dp))

        // ===== SHARED PREF CARD =====
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF2ECC71)),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    text = "SharedPreferences Demo",
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Save small data like name & NIM using key-value pairs",
                    color = Color.White.copy(alpha = 0.9f)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row {
                    SuggestionChip(
                        onClick = {},
                        label = { Text("Key-Value") }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    SuggestionChip(
                        onClick = {},
                        label = { Text("Persistent") }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ===== FILE HANDLING CARD =====
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF3498DB)),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    text = "File Handling Demo",
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Write & read notes in internal storage",
                    color = Color.White.copy(alpha = 0.9f)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row {
                    SuggestionChip(
                        onClick = {},
                        label = { Text("Text Files") }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    SuggestionChip(
                        onClick = {},
                        label = { Text("Storage") }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // ===== TIP BOX =====
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFE8F0FE)
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Tip: SharedPreferences cocok untuk data kecil (string/boolean). File lebih fleksibel untuk teks panjang.",
                modifier = Modifier.padding(16.dp),
                color = Color.DarkGray
            )
        }
    }
}
