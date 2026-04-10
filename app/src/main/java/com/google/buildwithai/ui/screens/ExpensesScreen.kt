package com.google.buildwithai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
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
private val LightGrey = Color(0xFFEEEEEE)

@Composable
fun ExpensesScreen(onBackClick: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(BgColor)
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 24.dp, bottom = 120.dp)
        ) {
            item { LogExpenseTopBar(onBackClick) }
            item { Spacer(modifier = Modifier.height(32.dp)) }
            item { AmountInputSection() }
            item { Spacer(modifier = Modifier.height(32.dp)) }
            item { CategorySelectionCard() }
            item { Spacer(modifier = Modifier.height(16.dp)) }
            item { TransactionDateCard() }
            item { Spacer(modifier = Modifier.height(16.dp)) }
            item { MerchantInputCard() }
            item { Spacer(modifier = Modifier.height(16.dp)) }
            item { ReceiptAttachmentCard() }
            item { Spacer(modifier = Modifier.height(16.dp)) }
            item { ReceiptImagePreview() }
        }

        // Finalize Button
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 24.dp)
                .padding(horizontal = 20.dp)
        ) {
            Button(
                onClick = { /* Finalize Expense */ },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = DarkBlue),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Finalize Expense Record", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}

@Composable
fun LogExpenseTopBar(onBackClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBackClick) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = DarkBlue)
            }
            Text("Log Expense", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.CloudQueue, contentDescription = "Saving Offline", modifier = Modifier.size(16.dp), tint = DarkBlue)
            Spacer(modifier = Modifier.width(4.dp))
            Text("SAVING OFFLINE...", fontSize = 9.sp, fontWeight = FontWeight.Bold, color = DarkBlue)
            Spacer(modifier = Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(DarkBlue),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = "Profile", tint = Color.White)
            }
        }
    }
}

@Composable
fun AmountInputSection() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("AMOUNT DISBURSED", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Gray, letterSpacing = 1.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.Top) {
            Text("$", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF5F8B9D), modifier = Modifier.padding(top = 8.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("0.00", fontSize = 56.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0D3B54))
        }
    }
}

@Composable
fun CategorySelectionCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("SELECT CATEGORY", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextDark, letterSpacing = 1.sp)
            Spacer(modifier = Modifier.height(16.dp))

            // Mock grid
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                CategoryChip(text = "Dining", icon = Icons.Default.Restaurant, isSelected = true, modifier = Modifier.weight(1f))
                CategoryChip(text = "Travel", icon = Icons.Default.Flight, isSelected = false, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                CategoryChip(text = "Lodging", icon = Icons.Default.Bed, isSelected = false, modifier = Modifier.weight(1f))
                CategoryChip(text = "Transport", icon = Icons.Default.DirectionsCar, isSelected = false, modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(
                    modifier = Modifier
                        .height(48.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(LightGrey)
                        .padding(horizontal = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("...", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = TextDark)
                }
            }
        }
    }
}

@Composable
fun CategoryChip(text: String, icon: ImageVector, isSelected: Boolean, modifier: Modifier = Modifier) {
    val bgColor = if (isSelected) DarkBlue else LightGrey
    val contentColor = if (isSelected) Color.White else TextDark

    Box(
        modifier = modifier
            .height(48.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(bgColor),
        contentAlignment = Alignment.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = contentColor)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = contentColor)
        }
    }
}

@Composable
fun TransactionDateCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("TRANSACTION DATE", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextDark, letterSpacing = 1.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFF5F5F5))
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CalendarToday, contentDescription = null, tint = DarkBlue, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(16.dp))
                        Text("05/24/2024", fontSize = 16.sp, color = TextDark)
                    }
                    Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp))
                }
            }
        }
    }
}

@Composable
fun MerchantInputCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("MERCHANT / DETAIL", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = TextDark, letterSpacing = 1.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFF5F5F5))
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Storefront, contentDescription = null, tint = DarkBlue, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(16.dp))
                    Text("e.g. Blue Bottle Coffee", fontSize = 16.sp, color = Color.Gray)
                }
            }
        }
    }
}

@Composable
fun ReceiptAttachmentCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(CyanAccent),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Receipt, contentDescription = null, tint = DarkBlue)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Receipt Attached", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = TextDark)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        "Digitally archive your proof of purchase",
                        fontSize = 11.sp,
                        color = Color.Gray,
                        lineHeight = 14.sp
                    )
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Switch(
                checked = true,
                onCheckedChange = { /* Toggle */ },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = DarkBlue
                )
            )
        }
    }
}

@Composable
fun ReceiptImagePreview() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFCFD9DF), Color(0xFFE2EBF0))
                )
            ),
        contentAlignment = Alignment.BottomStart
    ) {
        // Overlay to mimic the real image feel from mock-up
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.1f))
        )
        // Outlined Retake Photo button
        Box(
            modifier = Modifier
                .padding(16.dp)
                .border(width = 1.dp, color = Color.White.copy(alpha = 0.5f), shape = RoundedCornerShape(24.dp))
                .padding(horizontal = 16.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CameraAlt, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Retake Photo", fontSize = 12.sp, color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}
