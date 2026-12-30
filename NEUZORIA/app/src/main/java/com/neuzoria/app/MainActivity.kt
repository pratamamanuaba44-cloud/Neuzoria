package com.neuzoria.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090711)
private val Panel = Color(0xFF171323)
private val Purple = Color(0xFFB66CFF)
private val Muted = Color(0xFFAAA2B8)
private val White = Color(0xFFF8F4FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NeuzoriaApp() }
    }
}

private data class Destination(val label: String, val icon: ImageVector)

@Composable
fun NeuzoriaApp() {
    var selected by remember { mutableStateOf("Home") }
    var petMood by remember { mutableIntStateOf(72) }
    var petEnergy by remember { mutableIntStateOf(64) }
    var ownerOpen by remember { mutableStateOf(false) }
    val destinations = listOf(
        Destination("Home", Icons.Default.Home),
        Destination("Chat", Icons.Default.ChatBubbleOutline),
        Destination("Market", Icons.Default.ShoppingBag),
        Destination("Pet", Icons.Default.Pets),
        Destination("Music", Icons.Default.MusicNote),
        Destination("Profile", Icons.Default.Person)
    )

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Purple, secondary = Color(0xFF7C4DFF),
            background = Bg, surface = Panel, onBackground = White, onSurface = White
        )
    ) {
        Scaffold(
            containerColor = Bg,
            bottomBar = {
                NavigationBar(containerColor = Panel, contentColor = White) {
                    destinations.forEach { item ->
                        NavigationBarItem(
                            selected = selected == item.label,
                            onClick = { selected = item.label; ownerOpen = false },
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Purple,
                                selectedTextColor = Purple,
                                indicatorColor = Color(0xFF352047),
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                if (ownerOpen) {
                    OwnerPreview(onBack = { ownerOpen = false })
                } else {
                    when (selected) {
                        "Home" -> HomeScreen(onOwner = { ownerOpen = true }, onNavigate = { selected = it })
                        "Chat" -> ChatScreen()
                        "Market" -> MarketScreen()
                        "Pet" -> PetScreen(
                            mood = petMood, energy = petEnergy,
                            onFeed = { petMood = (petMood + 12).coerceAtMost(100); petEnergy = (petEnergy + 5).coerceAtMost(100) },
                            onPlay = { petMood = (petMood + 8).coerceAtMost(100); petEnergy = (petEnergy - 12).coerceAtLeast(0) }
                        )
                        "Music" -> MusicScreen()
                        else -> ProfileScreen(onOwner = { ownerOpen = true })
                    }
                }
            }
        }
    }
}

@Composable
private fun Header(title: String, subtitle: String) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp)) {
        Text(title, color = White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
        Text(subtitle, color = Muted, fontSize = 12.sp)
    }
}

@Composable
private fun Tile(icon: ImageVector, title: String, detail: String, onClick: () -> Unit = {}) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 5.dp)
            .background(Panel, RoundedCornerShape(18.dp))
            .clickable { onClick() }.padding(15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(42.dp).background(Color(0xFF30203F), CircleShape), Alignment.Center) {
            Icon(icon, contentDescription = null, tint = Purple)
        }
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = White, fontWeight = FontWeight.SemiBold)
            Text(detail, color = Muted, fontSize = 12.sp)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Muted)
    }
}

@Composable
private fun HomeScreen(onOwner: () -> Unit, onNavigate: (String) -> Unit) {
    Header("NEUZORIA", "ONE APP. MULTIPLE POSSIBILITIES.")
    LazyColumn(contentPadding = PaddingValues(horizontal = 18.dp, vertical = 4.dp)) {
        item {
            Column(
                Modifier.fillMaxWidth().background(
                    androidx.compose.ui.graphics.Brush.linearGradient(
                        listOf(Color(0xFF392052), Color(0xFF171323), Color(0xFF15233C))
                    ), RoundedCornerShape(22.dp)
                ).padding(20.dp)
            ) {
                Text("WELCOME TO YOUR UNIVERSE", color = Color(0xFFE0C4FF), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Everything,\nconnected.", color = White, fontSize = 29.sp, fontWeight = FontWeight.Bold, lineHeight = 34.sp)
                Spacer(Modifier.height(14.dp))
                Text("Your space for people, play and discovery.", color = Muted, fontSize = 13.sp)
            }
            Spacer(Modifier.height(18.dp))
            Text("EXPLORE", color = Purple, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
        item { Tile(Icons.Default.Chat, "Chat & Calls", "Connect with your people") { onNavigate("Chat") } }
        item { Tile(Icons.Default.Storefront, "Marketplace", "Buy, sell, rent and offer services") { onNavigate("Market") } }
        item { Tile(Icons.Default.Pets, "Virtual Pet", "Care for your little companion") { onNavigate("Pet") } }
        item { Tile(Icons.Default.MusicNote, "Music Center", "Your music space") { onNavigate("Music") } }
        item {
            Spacer(Modifier.height(12.dp))
            OutlinedButton(onClick = onOwner, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) {
                Icon(Icons.Default.AdminPanelSettings, null)
                Spacer(Modifier.width(8.dp))
                Text("OWNER CONTROL CENTER")
            }
            Text("Preview dashboard. Production owner authentication must be connected to a secure backend.",
                color = Muted, fontSize = 10.sp, modifier = Modifier.padding(top = 7.dp, bottom = 18.dp))
        }
    }
}

@Composable
private fun ChatScreen() {
    Header("Messages", "Your conversations, all in one place")
    Column(Modifier.padding(horizontal = 18.dp)) {
        Tile(Icons.Default.Person, "NEUZORIA Community", "Group chat · Demo conversation")
        Tile(Icons.Default.VideoCall, "Watch Party", "Create a room and watch together")
        Tile(Icons.Default.Call, "Calls", "Voice and video calling integration planned")
        Text("Chat is currently a local UI preview. Connect authentication, realtime database and WebRTC for live communication.",
            color = Muted, fontSize = 12.sp, modifier = Modifier.padding(12.dp))
    }
}

@Composable
private fun MarketScreen() {
    Header("Marketplace", "Discover goods, rentals and services")
    val categories = listOf("Electronics", "Fashion", "Gaming", "Rentals", "Services", "Digital")
    LazyColumn(contentPadding = PaddingValues(horizontal = 18.dp)) {
        item {
            OutlinedTextField(
                value = "", onValueChange = {}, readOnly = true,
                placeholder = { Text("Search listings (demo)") },
                leadingIcon = { Icon(Icons.Default.Search, null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            )
            Spacer(Modifier.height(12.dp))
        }
        items(categories) { category ->
            Tile(Icons.Default.Category, category, "Browse $category listings")
        }
        item { Text("Listings and transactions will be enabled after backend and payment integration.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(12.dp)) }
    }
}

@Composable
private fun PetScreen(mood: Int, energy: Int, onFeed: () -> Unit, onPlay: () -> Unit) {
    Header("My Virtual Pet", "A tiny companion, a little everyday joy")
    Column(Modifier.padding(horizontal = 18.dp)) {
        Column(
            Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(24.dp)).padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("🐱", fontSize = 76.sp)
            Text("Mochi", color = White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
            Text("Level 1 · Curious kitten", color = Muted, fontSize = 12.sp)
            Spacer(Modifier.height(18.dp))
            StatBar("Happiness", mood)
            StatBar("Energy", energy)
            Spacer(Modifier.height(15.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(onClick = onFeed, shape = RoundedCornerShape(12.dp)) {
                    Icon(Icons.Default.Restaurant, null); Spacer(Modifier.width(5.dp)); Text("Feed")
                }
                OutlinedButton(onClick = onPlay, shape = RoundedCornerShape(12.dp)) {
                    Icon(Icons.Default.SportsEsports, null); Spacer(Modifier.width(5.dp)); Text("Play")
                }
            }
        }
        Text("Pet care is playable locally in this starter build. Progress saving and multiplayer can be added next.",
            color = Muted, fontSize = 12.sp, modifier = Modifier.padding(12.dp))
    }
}

@Composable
private fun StatBar(label: String, value: Int) {
    Column(Modifier.fillMaxWidth().padding(vertical = 5.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, color = White, fontSize = 12.sp)
            Text("$value%", color = Purple, fontSize = 12.sp)
        }
        LinearProgressIndicator(progress = { value / 100f }, modifier = Modifier.fillMaxWidth().height(7.dp), color = Purple, trackColor = Color(0xFF393142))
    }
}

@Composable
private fun MusicScreen() {
    Header("Music Center", "A home for your soundtrack")
    Column(Modifier.padding(horizontal = 18.dp)) {
        Tile(Icons.Default.MusicNote, "Spotify", "Connect through official Spotify authorization")
        Tile(Icons.Default.PlayCircle, "YouTube Music", "Use supported official integrations")
        Tile(Icons.Default.QueueMusic, "Your playlists", "Saved music collections")
        Text("Streaming playback requires provider authorization and must follow each platform's API and playback rules.",
            color = Muted, fontSize = 12.sp, modifier = Modifier.padding(12.dp))
    }
}

@Composable
private fun ProfileScreen(onOwner: () -> Unit) {
    Header("Your Profile", "Account and app preferences")
    Column(Modifier.padding(horizontal = 18.dp)) {
        Tile(Icons.Default.AccountCircle, "Personal information", "Profile details and preferences")
        Tile(Icons.Default.Palette, "Appearance", "Futuristic Black · Neon Purple")
        Tile(Icons.Default.Security, "Privacy & permissions", "Review and manage app permissions")
        Tile(Icons.Default.AdminPanelSettings, "Owner Control Center", "Restricted management area", onOwner)
    }
}

@Composable
private fun OwnerPreview(onBack: () -> Unit) {
    Header("Owner Control", "NEUZORIA · Super Owner preview")
    Column(Modifier.padding(horizontal = 18.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Lock, contentDescription = null, tint = Purple)
            Spacer(Modifier.width(8.dp))
            Text("Protected owner area", color = White, fontWeight = FontWeight.Bold)
        }
        Text("This starter screen is a UI preview, not real authentication. Do not deploy it as an admin console until server-side owner identity, MFA and access control are implemented.",
            color = Muted, fontSize = 12.sp, modifier = Modifier.padding(vertical = 12.dp))
        Tile(Icons.Default.People, "User management", "Backend connection required")
        Tile(Icons.Default.LocationOn, "Consented location sharing", "Only users who enable sharing")
        Tile(Icons.Default.Security, "Permission requests", "Camera, microphone, files and location")
        Tile(Icons.Default.History, "Audit log", "Record administrative actions")
        OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("Back to app") }
    }
}
