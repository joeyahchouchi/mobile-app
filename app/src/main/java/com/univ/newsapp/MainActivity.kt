package com.univ.newsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.univ.newsapp.ui.theme.NewsAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val newsList = listOf(
            NewsItem("Earthquake Hits Coastline", "A 6.2 magnitude quake struck early this morning causing widespread alerts.", R.drawable.ic_warning, Color(0xFFF44336)),
            NewsItem("Tech Giant Launches New Phone", "The latest flagship features a 5-day battery and satellite connectivity.", R.drawable.ic_smartphone, Color(0xFF2196F3)),
            NewsItem("Stock Markets Hit Record High", "Global markets surged as inflation fears eased across major economies.", R.drawable.ic_trending_up, Color(0xFF4CAF50)),
            NewsItem("Scientists Discover New Species", "A deep-sea fish never seen before was found near the Pacific trench.", R.drawable.ic_science, Color(0xFF9C27B0)),
            NewsItem("Local Team Wins Championship", "The city celebrated as the home team claimed the national title.", R.drawable.ic_emoji_events, Color(0xFFFF9800)),
            NewsItem("Climate Summit Ends With Deal", "World leaders signed a landmark emissions agreement at the annual summit.", R.drawable.ic_eco, Color(0xFF009688))
        )

        setContent {
            NewsAppTheme {
                NewsScreen(newsList)
            }
        }
    }
}

@Composable
fun NewsScreen(newsList: List<NewsItem>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "News",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyColumn {
            items(newsList) { item ->
                NewsItemRow(item)
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun NewsItemRow(item: NewsItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(item.iconColor),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = item.imageRes),
                contentDescription = item.title,
                tint = Color.White,
                modifier = Modifier.size(30.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = item.title,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.description,
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}