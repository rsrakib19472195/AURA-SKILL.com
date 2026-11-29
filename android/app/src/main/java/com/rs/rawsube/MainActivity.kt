package com.rs.rawsube

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Green = Color(0xFF16A34A)
private val Ink = Color(0xFF101510)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                RAWSUBEApp()
            }
        }
    }
}

@Composable
private fun RAWSUBEApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF7F9F7)) {
        Column(modifier = Modifier.fillMaxSize()) {
            when (selectedTab) {
                0 -> FeedScreen()
                1 -> DiscoverScreen()
                2 -> CreateScreen()
                3 -> InboxScreen()
                else -> ProfileScreen()
            }
            Spacer(modifier = Modifier.weight(1f))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 8.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf("⌂" to "Home", "⌕" to "Discover", "+" to "Create", "♡" to "Inbox", "○" to "Profile")
                    .forEachIndexed { index, item ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clickable { selectedTab = index }.padding(horizontal = 8.dp)
                        ) {
                            Text(item.first, color = if (selectedTab == index) Green else Ink, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                            Text(item.second, color = if (selectedTab == index) Green else Color.Gray, fontSize = 10.sp)
                        }
                    }
            }
        }
    }
}

@Composable
private fun FeedScreen() {
    var liked by remember { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF101510))) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Following", color = Color.LightGray, fontSize = 15.sp)
            Text("   |   ", color = Color.Gray)
            Text("For You", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        }
        Box(
            modifier = Modifier.weight(1f).fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Color(0xFF1B3325), Color(0xFF0A0D0B), Color(0xFF17291E)))),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("RAWSUBE", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Black)
                Text("Your stories. Your world.", color = Color(0xFFB8E6C6), fontSize = 13.sp)
                Spacer(Modifier.height(14.dp))
                Text("Your video feed starts here", color = Color.White.copy(alpha = .75f), fontSize = 12.sp)
            }
            Column(
                modifier = Modifier.align(Alignment.BottomEnd).padding(end = 16.dp, bottom = 26.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Text(if (liked) "♥" else "♡", color = if (liked) Color(0xFFFF5A70) else Color.White, fontSize = 32.sp,
                    modifier = Modifier.clickable { liked = !liked })
                Text("0", color = Color.White, fontSize = 11.sp)
                Text("●", color = Color.White, fontSize = 24.sp)
                Text("0", color = Color.White, fontSize = 11.sp)
                Text("↗", color = Color.White, fontSize = 28.sp)
            }
            Column(modifier = Modifier.align(Alignment.BottomStart).padding(18.dp)) {
                Text("@rawsube_creator", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text("Welcome to RAWSUBE ✨", color = Color.White, fontSize = 13.sp)
                Text("#RAWSUBE #Bangladesh", color = Color(0xFFB8E6C6), fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun DiscoverScreen() = SimpleScreen("Discover", "Find creators and videos you love.")

@Composable
private fun CreateScreen() = SimpleScreen("Create", "Video upload will be connected in the next phase.")

@Composable
private fun InboxScreen() = SimpleScreen("Inbox", "Your likes, comments and messages will appear here.")

@Composable
private fun ProfileScreen() = SimpleScreen("Your Profile", "Set up your creator profile on RAWSUBE.")

@Composable
private fun SimpleScreen(title: String, subtitle: String) {
    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFFF7F9F7)).padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.size(64.dp).background(Green.copy(alpha = .12f), CircleShape), contentAlignment = Alignment.Center) {
            Text("R", color = Green, fontSize = 30.sp, fontWeight = FontWeight.Black)
        }
        Spacer(Modifier.height(18.dp))
        Text(title, color = Ink, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(subtitle, color = Color.Gray, fontSize = 14.sp)
    }
}
