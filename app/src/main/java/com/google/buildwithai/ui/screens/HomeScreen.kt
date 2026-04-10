package com.google.buildwithai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val BackgroundColor = Color(0xFFF8F9FA)
val DarkBlue = Color(0xFF004D71)
val TextDark = Color(0xFF1A1A1A)
val CyanAccent = Color(0xFF008B8B)

@Composable
fun HomeScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 24.dp, bottom = 100.dp) // space for bottom nav
    ) {
        item { TopBar() }
        item { Spacer(modifier = Modifier.height(24.dp)) }
        item { HeaderSection() }
        item { Spacer(modifier = Modifier.height(24.dp)) }
        item { TripCard() }
        item { Spacer(modifier = Modifier.height(16.dp)) }
        item { LogExpenseCard() }
        item { Spacer(modifier = Modifier.height(32.dp)) }
        item { RecentSpendingSection() }
        item { Spacer(modifier = Modifier.height(32.dp)) }
        item { BudgetEfficiencyCard() }
        item { Spacer(modifier = Modifier.height(16.dp)) }
        item { ExploreInsightsCard() }
    }
}

@Composable
fun TopBar() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(DarkBlue),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = "Profile", tint = Color.White)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = "Global Custodian",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = DarkBlue
            )
        }
        Icon(
            imageVector = Icons.Outlined.Notifications,
            contentDescription = "Notifications",
            tint = Color.Blue,
            modifier = Modifier.size(28.dp)
        )
    }
}

@Composable
fun HeaderSection() {
    Column {
        Text(
            text = "WELCOME BACK, CURATOR",
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Gray,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Your Financial Narrative",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = DarkBlue
        )
    }
}

@Composable
fun TripCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFE4E9EC), Color(0xFFC7CDD4))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(CyanAccent)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = "UPCOMING VOYAGE",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkBlue
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text("Departure", fontSize = 10.sp, color = Color.DarkGray)
                    Text("Oct 24, 2023", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                }
            }

            Column {
                Text(
                    text = "Tokyo Business\nTrip",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = DarkBlue,
                    lineHeight = 32.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.FlightTakeoff, contentDescription = null, modifier = Modifier.size(14.dp), tint = DarkBlue)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("HND / NRT", fontSize = 12.sp, color = DarkBlue)
                    Spacer(modifier = Modifier.width(16.dp))
                    Icon(Icons.Default.Money, contentDescription = null, modifier = Modifier.size(14.dp), tint = DarkBlue)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Budget: $4,500", fontSize = 12.sp, color = DarkBlue)
                }
            }
        }
    }
}

@Composable
fun LogExpenseCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(DarkBlue)
            .padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.CameraAlt, contentDescription = null, tint = Color.White, modifier = Modifier.size(32.dp))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Log Expense", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                "Instant receipt scanning with AI classification",
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
fun RecentSpendingSection() {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
            Column {
                Text("Recent", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                Text("Spending", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Overview of your\nlast 14 days of\nactivity", fontSize = 12.sp, color = Color.Gray, lineHeight = 16.sp)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("TOTAL PERIOD", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                Text("$1,284.50", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
            }
        }
        Spacer(modifier = Modifier.height(24.dp))

        TransactionItem(
            iconColor = Color(0xFFE0F2F1),
            iconTint = Color(0xFF00897B),
            icon = Icons.Default.Restaurant,
            title = "Sushi Saito Tokyo",
            subtitle = "Entertainment • Yesterday",
            amount = "-$342.00",
            tag = "APPROVED",
            tagColor = Color(0xFFE8F5E9),
            tagTextColor = Color(0xFF2E7D32)
        )
        TransactionItem(
            iconColor = Color(0xFFE8EAF6),
            iconTint = Color(0xFF3F51B5),
            icon = Icons.Default.DirectionsCar,
            title = "Uber Premium",
            subtitle = "Transport • 2 days ago",
            amount = "-$84.20",
            tag = "PENDING",
            tagColor = Color(0xFFFFF8E1),
            tagTextColor = Color(0xFFF57F17)
        )
        TransactionItem(
            iconColor = Color(0xFFFBE9E7),
            iconTint = Color(0xFFD84315),
            icon = Icons.Default.Bed,
            title = "Park Hyatt Tokyo",
            subtitle = "Lodging • 3 days ago",
            amount = "-$858.30",
            tag = "APPROVED",
            tagColor = Color(0xFFE8F5E9),
            tagTextColor = Color(0xFF2E7D32)
        )
        TransactionItem(
            iconColor = Color(0xFFEEEEEE),
            iconTint = Color(0xFF424242),
            icon = Icons.Default.ShoppingBag,
            title = "Duty Free Narita",
            subtitle = "Personal • 3 days ago",
            amount = "-$120.00",
            tag = "PERSONAL",
            tagColor = Color(0xFFE3F2FD),
            tagTextColor = Color(0xFF1565C0)
        )
    }
}

@Composable
fun TransactionItem(
    iconColor: Color, iconTint: Color, icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String, subtitle: String, amount: String, tag: String,
    tagColor: Color, tagTextColor: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(iconColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = iconTint)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = TextDark)
                Spacer(modifier = Modifier.height(2.dp))
                Text(subtitle, fontSize = 12.sp, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(amount, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = DarkBlue)
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(tagColor)
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(tag, fontSize = 9.sp, fontWeight = FontWeight.Bold, color = tagTextColor)
                }
            }
        }
    }
}

@Composable
fun BudgetEfficiencyCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F7FA)),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF00695C)),
                contentAlignment = Alignment.Center
            ) {
                Text("85%", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
            Spacer(modifier = Modifier.width(20.dp))
            Column {
                Text("Budget Efficiency", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = DarkBlue)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "You're spending 15% less than the typical business traveler in Tokyo. Well done!",
                    fontSize = 12.sp,
                    color = Color.DarkGray,
                    lineHeight = 16.sp
                )
            }
        }
    }
}

@Composable
fun ExploreInsightsCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFAF3EC)),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF6D4C41)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Map, contentDescription = null, tint = Color.White)
            }
            Spacer(modifier = Modifier.width(20.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Explore Insights", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = DarkBlue)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Discover local expense benchmarks for your next destination.",
                    fontSize = 12.sp,
                    color = Color.DarkGray,
                    lineHeight = 16.sp
                )
            }
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = DarkBlue)
        }
    }
}
