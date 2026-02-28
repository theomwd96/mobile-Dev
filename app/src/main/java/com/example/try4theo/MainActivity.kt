package com.example.try4theo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.try4theo.ui.theme.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val newsList = listOf(
            NewsItem(
                "30-Year Tech Milestone Celebrated",
                "The company marks three decades of innovation, highlighting its journey from startup to global leader.",
                R.drawable.news1
            ),
            NewsItem(
                "Productivity Trends Shift in 2025",
                "New studies reveal how better time management is improving workplace efficiency worldwide.",
                R.drawable.news2
            ),
            NewsItem(
                "Severe Winter Storm Approaches",
                "Authorities issue warnings as heavy snowfall and freezing temperatures impact multiple regions.",
                R.drawable.news3
            ),
            NewsItem(
                "Social Platform Rolls Out Major Update",
                "The latest upgrade enhances messaging, tagging, and real-time interaction features.",
                R.drawable.news4
            ),
            NewsItem(
                "Electric Vehicle Sales Surge",
                "Automotive markets report a significant rise in demand for eco-friendly vehicles.",
                R.drawable.news5
            ),
            NewsItem(
                "360° Coverage: Market Trends Explained",
                "Experts provide a complete overview of the latest economic and technology developments.",
                R.drawable.news6
            ),
            NewsItem(
                "Banking Sector Reports Strong Growth",
                "Financial institutions see increased profits amid improved lending and digital services.",
                R.drawable.news7
            ),
            NewsItem(
                "Account Security Alert Issued",
                "Users are advised to update passwords and enable two-factor authentication after recent breaches.",
                R.drawable.news8
            )
        )

        setContent {
            AppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NewsScreen(newsList)
                }
            }
        }
    }
}

@Composable
fun NewsScreen(items: List<NewsItem>) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Title
        item {
            Text(
                text = "News",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
        }

        // News items
        items(items) { item ->
            NewsRow(item)
            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))
        }

        // 👇 This fills the remaining screen space
        item {
            Spacer(modifier = Modifier.fillParentMaxHeight())
        }
    }
}

@Composable
fun NewsRow(item: NewsItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(item.imageRes),
            contentDescription = "news image",
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = item.description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
