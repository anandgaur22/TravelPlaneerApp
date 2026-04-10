package com.google.buildwithai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val BgColor = Color(0xFFF8F9FA)
private val CopperBrown = Color(0xFFF28C28)
private val TealGreen = Color(0xFF008B8B)

@Composable
fun TripsScreen() {
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(BgColor)
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 24.dp, bottom = 120.dp) // space for bottom nav + fab
        ) {
            item { TripsTopBar() }
            item { Spacer(modifier = Modifier.height(24.dp)) }
            item { TripHeader() }
            item { Spacer(modifier = Modifier.height(20.dp)) }
            item { TotalSpendCard() }
            item { Spacer(modifier = Modifier.height(20.dp)) }
            item { LocationImageCard() }
            item { Spacer(modifier = Modifier.height(20.dp)) }
            item { BudgetHealthCard() }
            item { Spacer(modifier = Modifier.height(32.dp)) }
            item {
                Text(
                    text = "Logged Expenses",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextDark
                )
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
            item { ExpenseFiltersRow() }
            item { Spacer(modifier = Modifier.height(24.dp)) }
            item { LoggedExpensesList() }
        }

        // Floating Action Button
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
        ) {
            Button(
                onClick = { /* Generate Invoice */ },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = DarkBlue),
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(56.dp)
            ) {
                Icon(Icons.Default.Description, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Generate Invoice", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}

@Composable
fun TripsTopBar() {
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
            tint = DarkBlue,
            modifier = Modifier.size(28.dp)
        )
    }
}

@Composable
fun TripHeader() {
    Column {
        Text(
            text = "BUSINESS VOYAGE",
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = CopperBrown,
            letterSpacing = 1.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Zurich Summit\n2024",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = DarkBlue,
            lineHeight = 36.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.CalendarToday, contentDescription = null, modifier = Modifier.size(14.dp), tint = Color.DarkGray)
            Spacer(modifier = Modifier.width(6.dp))
            Text("Oct 12 — Oct 18, 2024", fontSize = 12.sp, color = Color.DarkGray)
        }
    }
}

@Composable
fun TotalSpendCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                text = "TOTAL TRIP SPEND",
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Gray,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "$4,282.50",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = DarkBlue
            )
        }
    }
}

@Composable
fun LocationImageCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF2C3E50), Color(0xFF000000))
                )
            ),
        contentAlignment = Alignment.BottomStart
    ) {
        // Here an Image composable would normally be used for the city background
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.LocationOn, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Switzerland", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}

@Composable
fun BudgetHealthCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F7FA)), // Light Cyan
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(TealGreen),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.BarChart, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Budget Health", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TealGreen)
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { 0.68f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = TealGreen,
                trackColor = Color.White.copy(alpha = 0.6f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text("68% of budget utilized", fontSize = 12.sp, color = TealGreen)
        }
    }
}

@Composable
fun ExpenseFiltersRow() {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        item {
            FilterChipItem(title = "All", icon = Icons.Default.FilterList, selected = true)
        }
        item {
            FilterChipItem(title = "Food", icon = Icons.Default.Restaurant, selected = false)
        }
        item {
            FilterChipItem(title = "Transport", icon = Icons.Default.DirectionsCar, selected = false)
        }
        item {
            FilterChipItem(title = "Lodging", icon = Icons.Default.Bed, selected = false)
        }
    }
}

@Composable
fun FilterChipItem(title: String, icon: ImageVector, selected: Boolean) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(if (selected) DarkBlue else Color(0xFFEEEEEE))
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) Color.White else Color.DarkGray,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                title,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = if (selected) Color.White else Color.DarkGray
            )
        }
    }
}

@Composable
fun LoggedExpensesList() {
    Column {
        LoggedExpenseItem(
            iconColor = Color(0xFFEEEEEE), iconTint = DarkBlue, icon = Icons.Default.Bed,
            title = "The Dolder Grand", subtitle = "Accommodation • Oct 16, 2024",
            amount = "$2,150.00", tag = "REIMBURSABLE", tagColor = CopperBrown
        )
        LoggedExpenseItem(
            iconColor = Color(0xFFEEEEEE), iconTint = DarkBlue, icon = Icons.Default.Restaurant,
            title = "Kronenhalle Restaurant", subtitle = "Dining • Oct 15, 2024",
            amount = "$480.20", tag = "PENDING REVIEW", tagColor = TealGreen
        )
        LoggedExpenseItem(
            iconColor = Color(0xFFEEEEEE), iconTint = DarkBlue, icon = Icons.Default.Flight,
            title = "Swiss Air - LX1342", subtitle = "Transport • Oct 12, 2024",
            amount = "$1,452.30", tag = "REIMBURSABLE", tagColor = CopperBrown
        )
        LoggedExpenseItem(
            iconColor = Color(0xFFEEEEEE), iconTint = DarkBlue, icon = Icons.Default.DirectionsCar,
            title = "Zurich HB Taxi", subtitle = "Transport • Oct 14, 2024",
            amount = "$200.00", tag = "REIMBURSABLE", tagColor = CopperBrown
        )
    }
}

@Composable
fun LoggedExpenseItem(
    iconColor: Color, iconTint: Color, icon: ImageVector,
    title: String, subtitle: String, amount: String, tag: String, tagColor: Color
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
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(24.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = TextDark)
                Spacer(modifier = Modifier.height(2.dp))
                Text(subtitle, fontSize = 11.sp, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(amount, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = DarkBlue)
                Spacer(modifier = Modifier.height(4.dp))
                Text(tag, fontSize = 8.sp, fontWeight = FontWeight.Bold, color = tagColor, letterSpacing = 0.5.sp)
            }
        }
    }
}
