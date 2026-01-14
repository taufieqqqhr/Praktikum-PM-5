package id.antasari.p5datasave_230104040224.ui.screens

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
import androidx.compose.ui.unit.dp
import java.io.File

@Composable
fun FileHandlingScreen() {

    val context = LocalContext.current

    var title by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var isNewFile by remember { mutableStateOf(false) }

    var savedFilesCount by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        savedFilesCount = context.filesDir.listFiles()?.size ?: 0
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
                .background(MaterialTheme.colorScheme.primary, CircleShape),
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

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    "File Handling Demo",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                // Info chip
                AssistChip(
                    onClick = {},
                    label = {
                        Text("Saved files: $savedFilesCount · Selected")
                    },
                    colors = AssistChipDefaults.assistChipColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                )

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Your Note") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    keyboardOptions = KeyboardOptions.Default
                )

                Text(
                    "Character count: ${note.length}",
                    style = MaterialTheme.typography.bodySmall
                )

                // New File switch
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("New File", fontWeight = FontWeight.Medium)
                        Text(
                            "Clear editor for a fresh note",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    Switch(
                        checked = isNewFile,
                        onCheckedChange = {
                            isNewFile = it
                            if (it) {
                                title = ""
                                note = ""
                            }
                        }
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
                            if (title.isNotBlank()) {
                                val file = File(context.filesDir, "$title.txt")
                                file.writeText(note)
                                savedFilesCount =
                                    context.filesDir.listFiles()?.size ?: 0
                            }
                        }
                    ) {
                        Text("SAVE")
                    }

                    OutlinedButton(
                        shape = RoundedCornerShape(50),
                        onClick = {
                            if (title.isNotBlank()) {
                                val file = File(context.filesDir, "$title.txt")
                                if (file.exists()) {
                                    note = file.readText()
                                }
                            }
                        }
                    ) {
                        Text("READ")
                    }

                    OutlinedButton(
                        shape = RoundedCornerShape(50),
                        onClick = {
                            if (title.isNotBlank()) {
                                val file = File(context.filesDir, "$title.txt")
                                if (file.exists()) {
                                    file.delete()
                                    note = ""
                                    savedFilesCount =
                                        context.filesDir.listFiles()?.size ?: 0
                                }
                            }
                        }
                    ) {
                        Text("DELETE")
                    }
                }
            }
        }
    }
}
