package com.personalspace.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF080B18)
private val Panel = Color(0xFF151B30)
private val Violet = Color(0xFF8B6CFF)
private val Cyan = Color(0xFF4DD9E8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PersonalSpaceApp() }
    }
}

data class SpaceItem(val title: String, val subtitle: String, val icon: ImageVector)

@Composable
fun PersonalSpaceApp() {
    var selected by remember { mutableStateOf("Home") }
    var showAi by remember { mutableStateOf(false) }
    var language by remember { mutableStateOf("English") }
    var pin by remember { mutableStateOf("") }
    var pinSaved by remember { mutableStateOf(false) }

    val items = listOf(
        SpaceItem("Photos", "Your memories", Icons.Rounded.PhotoLibrary),
        SpaceItem("Videos", "Watch later", Icons.Rounded.PlayCircle),
        SpaceItem("Documents", "PDFs and files", Icons.Rounded.Description),
        SpaceItem("Contacts", "Important people", Icons.Rounded.Contacts),
        SpaceItem("Audio", "Music and recordings", Icons.Rounded.Headphones),
        SpaceItem("Private Vault", "Protected space", Icons.Rounded.Lock),
        SpaceItem("Notes", "Personal thoughts", Icons.Rounded.StickyNote2),
        SpaceItem("Passwords", "Secure credentials", Icons.Rounded.Key)
    )

    MaterialTheme(colorScheme = darkColorScheme(
        background = Night, surface = Panel, primary = Violet,
        secondary = Cyan, onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Night) {
            Column(Modifier.fillMaxSize().padding(horizontal = 20.dp)) {
                Spacer(Modifier.height(22.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(46.dp).background(
                            Brush.linearGradient(listOf(Violet, Cyan)),
                            RoundedCornerShape(15.dp)
                        ),
                        contentAlignment = Alignment.Center
                    ) { Icon(Icons.Rounded.Fingerprint, null, tint = Color.White, modifier = Modifier.size(28.dp)) }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text("PERSONAL SPACE", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.2.sp)
                        Text("YOUR WORLD. YOUR CONTROL.", color = Color.LightGray, fontSize = 9.sp, letterSpacing = 1.4.sp)
                    }
                    IconButton(onClick = { selected = "Settings" }) {
                        Icon(Icons.Rounded.Settings, "Settings", tint = Color.White)
                    }
                }
                Spacer(Modifier.height(24.dp))
                if (selected == "Home") {
                    Box(
                        Modifier.fillMaxWidth().background(
                            Brush.linearGradient(listOf(Color(0xFF29245A), Color(0xFF102C42))),
                            RoundedCornerShape(24.dp)
                        ).padding(20.dp)
                    ) {
                        Column {
                            Text("WELCOME TO YOUR SPACE", color = Cyan, fontSize = 10.sp, letterSpacing = 1.5.sp)
                            Spacer(Modifier.height(8.dp))
                            Text("Everything that matters,\nin one private place.", fontSize = 25.sp, lineHeight = 31.sp, fontWeight = FontWeight.Bold)
                            Spacer(Modifier.height(15.dp))
                            Button(onClick = { showAi = true }, colors = ButtonDefaults.buttonColors(containerColor = Violet)) {
                                Icon(Icons.Rounded.AutoAwesome, null)
                                Spacer(Modifier.width(8.dp))
                                Text("Ask Space AI")
                            }
                        }
                    }
                    Spacer(Modifier.height(22.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("YOUR COLLECTION", fontWeight = FontWeight.Bold, letterSpacing = 1.sp, modifier = Modifier.weight(1f))
                        Text("8 CATEGORIES", color = Color.LightGray, fontSize = 10.sp)
                    }
                    Spacer(Modifier.height(12.dp))
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(items) { item ->
                            CategoryCard(item) {
                                selected = item.title
                            }
                        }
                    }
                } else if (selected == "Settings") {
                    Text("Settings", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(18.dp))
                    Text("App language", color = Color.LightGray)
                    Spacer(Modifier.height(8.dp))
                    listOf("English", "मराठी", "हिंदी").forEach {
                        Row(Modifier.fillMaxWidth().clickable { language = it }.padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(it, modifier = Modifier.weight(1f))
                            RadioButton(selected = language == it, onClick = { language = it })
                        }
                    }
                    HorizontalDivider(color = Color.DarkGray)
                    Spacer(Modifier.height(14.dp))
                    Text("Private Vault PIN", fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = pin, onValueChange = { if (it.length <= 6 && it.all(Char::isDigit)) pin = it },
                        label = { Text("Set a 4–6 digit PIN") }, singleLine = true
                    )
                    Button(onClick = { pinSaved = pin.length in 4..6 }, enabled = pin.length in 4..6) {
                        Text("Save PIN")
                    }
                    if (pinSaved) Text("PIN saved for this demo session.", color = Cyan, fontSize = 12.sp)
                    Spacer(Modifier.height(12.dp))
                    Text("Security note: biometric and encrypted local storage must be fully configured before storing real private data.", color = Color.LightGray, fontSize = 12.sp)
                } else {
                    Text(selected, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        when (selected) {
                            "Private Vault" -> "A protected area for your most private files. Set up device security before adding sensitive content."
                            "Passwords" -> "Secure password storage will be enabled after encrypted storage is implemented."
                            else -> "Your $selected collection will appear here. Add and organize your content in the next build."
                        },
                        color = Color.LightGray, lineHeight = 22.sp
                    )
                    Spacer(Modifier.height(20.dp))
                    Button(onClick = { selected = "Home" }) { Text("Back to Home") }
                }
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                    NavButton("Home", Icons.Rounded.Home, selected == "Home") { selected = "Home" }
                    NavButton("Vault", Icons.Rounded.Lock, selected == "Private Vault") { selected = "Private Vault" }
                    NavButton("AI", Icons.Rounded.AutoAwesome, showAi) { showAi = true }
                    NavButton("Settings", Icons.Rounded.Settings, selected == "Settings") { selected = "Settings" }
                }
                Spacer(Modifier.height(10.dp))
            }
            if (showAi) {
                var question by remember { mutableStateOf("") }
                AlertDialog(
                    onDismissRequest = { showAi = false },
                    title = { Text("Space AI") },
                    text = {
                        Column {
                            Text("Your personal organizer assistant.")
                            Spacer(Modifier.height(10.dp))
                            OutlinedTextField(value = question, onValueChange = { question = it }, label = { Text("Ask something…") })
                            Spacer(Modifier.height(8.dp))
                            Text("AI connection is not active in this starter build. A secure AI backend/API connection is required.", color = Color.Gray, fontSize = 12.sp)
                        }
                    },
                    confirmButton = { TextButton(onClick = { showAi = false }) { Text("Close") } }
                )
            }
        }
    }
}

@Composable
private fun CategoryCard(item: SpaceItem, onClick: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().height(132.dp).background(Panel, RoundedCornerShape(20.dp))
            .clickable(onClick = onClick).padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Icon(item.icon, null, tint = Cyan, modifier = Modifier.size(28.dp))
        Column {
            Text(item.title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(item.subtitle, color = Color.LightGray, fontSize = 10.sp)
        }
    }
}

@Composable
private fun NavButton(label: String, icon: ImageVector, active: Boolean, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable(onClick = onClick).padding(5.dp)) {
        Icon(icon, null, tint = if (active) Cyan else Color.LightGray)
        Text(label, color = if (active) Cyan else Color.LightGray, fontSize = 10.sp)
    }
}
