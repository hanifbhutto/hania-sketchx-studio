package com.hanif.sketchxstudio

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.Context
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.util.Calendar

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFFD4AF37),
                    secondary = Color(0xFF996515),
                    background = Color(0xFF121212),
                    surface = Color(0xFF1E1E1E),
                    onPrimary = Color.Black,
                    onBackground = Color.White,
                    onSurface = Color.White
                )
            ) {
                MainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var selectedTab by remember { mutableStateOf(0) }
    val items = listOf(
        "Home" to Icons.Default.Home,
        "Pricing" to Icons.Default.AttachMoney,
        "Shipping" to Icons.Default.LocalShipping,
        "Emergency Goal" to Icons.Default.Favorite,
        "X Posts" to Icons.Default.Share
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("SKETCH X STUDIO LTD", fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37)) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1A1A1A))
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF1A1A1A)) {
                items.forEachIndexed { index, item ->
                    NavigationBarItem(
                        icon = { Icon(item.second, contentDescription = item.first, tint = if (selectedTab == index) Color(0xFFD4AF37) else Color.Gray) },
                        label = { Text(item.first, color = if (selectedTab == index) Color(0xFFD4AF37) else Color.Gray, fontSize = 10.sp) },
                        selected = selectedTab == index,
                        onClick = { selectedTab = index }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            when (selectedTab) {
                0 -> HomeScreen()
                1 -> PricingScreen()
                2 -> ShippingScreen()
                3 -> DonationScreen()
                4 -> SocialPostsScreen()
            }
        }
    }
}

@Composable
fun HomeScreen() {
    val context = LocalContext.current
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Welcome to SketchX Studio", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("UK Private Limited Company (No. 17429707)\nSpecializing in custom hand-drawn pencil portraits, pet portraits, family portraits, memorial portraits, oil portraits, logo and design work.", fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://sketchxstudioltd.com"))
                            context.startActivity(intent)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD4AF37))
                    ) {
                        Text("Visit Official Website", color = Color.Black)
                    }
                }
            }
        }
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Portrait Ordering Guidelines", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("• Maximum subjects depend on size (bigger sizes allow more subjects).\n• Oil portraits cost about double the pencil price.\n• Production time: 3-5 days.\n• A proof photo is sent for approval before shipping.\n• Artwork ships rolled, without frames.")
                }
            }
        }
    }
}

@Composable
fun PricingScreen() {
    val prices = listOf(
        "A4 Pencil" to "1 Subject: $150",
        "A3 Pencil" to "1 Subject: $200 | 2 Subjects: $350",
        "16x20 in Pencil" to "1 Sub: $250 | 2 Sub: $400 | 3 Sub: $500",
        "18x24 in Pencil" to "1 Sub: $300 | 2 Sub: $450 | 3 Sub: $600 | 4 Sub: $700",
        "20x30 in Pencil" to "1 Sub: $350 | 2 Sub: $500 | 3 Sub: $650 | 4 Sub: $750 | 5 Sub: $800",
        "24x36 in Pencil" to "1 Sub: $400 | 2 Sub: $600 | 3 Sub: $700 | 4 Sub: $850",
        "30x40 in Pencil" to "1 Sub: $500 | 2 Sub: $700 | 3 Sub: $850 | 4 Sub: $1000"
    )

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Pricing Rules & Rates", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
            Text("Oil portraits cost about double the pencil price. Larger sizes accommodate more subjects.", fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(4.dp))
        }
        items(prices) {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))) {
                Column(modifier = Modifier.padding(12.dp).fillMaxWidth()) {
                    Text(it.first, fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37), fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(it.second, fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
fun ShippingScreen() {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Worldwide Shipping Details", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
            Spacer(modifier = Modifier.height(8.dp))
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("FedEx Shipping", fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
                    Text("Cost: $75\nDelivery: 3-5 days")
                }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("UPS Shipping", fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
                    Text("Cost: $55\nDelivery: 12-15 days")
                }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Important Notes", fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
                    Text("• A proof photo is sent for approval before shipping.\n• Artwork ships rolled, securely inside sturdy tubes, without frames.")
                }
            }
        }
    }
}

@Composable
fun DonationScreen() {
    const val DONATION_URL = "https://sketchxstudioltd.com/donate"
    val context = LocalContext.current

    var timeLeft by remember {
        mutableStateOf("14 Days 08 Hours left")
    }

    LaunchedEffect(Unit) {
        while(true) {
            delay(1000L)
            // Simple countdown ticker simulation
            val c = Calendar.getInstance()
            val days = 14 - (c.get(Calendar.DAY_OF_YEAR) % 14)
            val hours = 23 - c.get(Calendar.HOUR_OF_DAY)
            timeLeft = "$days Days $hours Hours left"
        }
    }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF2C1E1E)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Emergency Goal: £1,500", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFFFF5252))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(timeLeft, fontSize = 14.sp, color = Color.LightGray)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        "Every stroke tells a story, and right now, we are facing an urgent challenge. We need your support to reach our £1,500 emergency goal to keep our studio running and fulfill our commitments. Please share, retweet, and support if you can.",
                        fontSize = 14.sp
                    )
                }
            }
        }
        item {
            Text("Suggested Donation Amounts", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFFD4AF37))
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("£5", "£10", "£25", "£50").forEach {
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(DONATION_URL))
                            context.startActivity(intent)
                        },
                        modifier = Modifier.weight(1.5f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF333333))
                    ) {
                        Text(it, color = Color(0xFFD4AF37), fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        item {
            Button(
                onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(DONATION_URL))
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD4AF37))
            ) {
                Text("Donate Now (£1,500 Goal)", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
        item {
            Text("Official Link: $DONATION_URL", fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun SocialPostsScreen() {
    const val DONATION_URL = "https://sketchxstudioltd.com/donate"
    val context = LocalContext.current

    val posts = listOf(
        "We are facing a critical moment at SKETCH X STUDIO LTD. Our emergency goal of £1,500 is vital for us to overcome current hurdles. Please support us, retweet, and share our journey. Every little bit counts. $DONATION_URL",
        "Art is our passion, but right now we need your solidarity. Help us reach our £1,500 emergency goal so we can continue creating custom hand-drawn portraits for you. Share & support: $DONATION_URL",
        "Times are tough, but our artistic spirit remains unbroken. Support SKETCH X STUDIO LTD's £1,500 emergency fund appeal. Please retweet and donate if you can: $DONATION_URL"
    }

    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("X (Twitter) Caption Generator", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFFD4AF37))
            Text("Emotional, truthful, ready to share.", fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(4.dp))
        }
        items(posts) {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1E1E1E))) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(it, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            val sendIntent = Intent().apply {
                                action = Intent.ACTION_SEND
                                putExtra(Intent.EXTRA_TEXT, it)
                                type = "text/plain"
                            }
                            context.startActivity(Intent.createChooser(sendIntent, null))
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD4AF37))
                    ) {
                        Text("Share to X / Social", color = Color.Black)
                    }
                }
            }
        }
    }
}
