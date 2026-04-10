package com.google.buildwithai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val SetBgCol = Color(0xFFF8F9FA)
private val SetDarkBlue = Color(0xFF004D71)
private val SetTextDark = Color(0xFF1A1A1A)
private val SetCyanAccent = Color(0xFF008B8B)
private val SetLightGrey = Color(0xFFEEEEEE)

@Composable
fun SettingsScreen(onBackClick: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(SetBgCol)
                .padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 24.dp, bottom = 120.dp)
        ) {
            item { SettingsTopBar(onBackClick) }
            item { Spacer(modifier = Modifier.height(32.dp)) }
            item { ProfileSection() }
            item { Spacer(modifier = Modifier.height(32.dp)) }
            item { GeneralSettingsCard() }
            item { Spacer(modifier = Modifier.height(24.dp)) }
            item { OfflineModeCard() }
            item { Spacer(modifier = Modifier.height(24.dp)) }
            item { NotificationsCard() }
            item { Spacer(modifier = Modifier.height(24.dp)) }
            item { SupportCard() }
            item { Spacer(modifier = Modifier.height(48.dp)) }
            item { FooterLinks() }
        }
    }
}

@Composable
fun SettingsTopBar(onBackClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBackClick) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = SetDarkBlue)
            }
            Text("Settings", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = SetDarkBlue)
        }
        Text(
            text = "GLOBAL CUSTODIAN",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = SetDarkBlue,
            letterSpacing = 1.sp
        )
    }
}

@Composable
fun ProfileSection() {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Avatar Placeholder
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(SetDarkBlue),
                contentAlignment = Alignment.BottomEnd
            ) {
                Icon(Icons.Default.Person, contentDescription = null, tint = Color.White, modifier = Modifier.fillMaxSize().padding(8.dp))
                // Verified Badge
                Box(
                    modifier = Modifier
                        .offset(x = 8.dp, y = 8.dp)
                        .size(20.dp)
                        .clip(CircleShape)
                        .background(SetDarkBlue)
                        .padding(2.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Verified, contentDescription = null, tint = SetCyanAccent)
                }
            }
            Spacer(modifier = Modifier.width(24.dp))
            Column {
                Text("Julian Thorne", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = SetDarkBlue)
                Spacer(modifier = Modifier.height(4.dp))
                Text("j.thorne@concierge-intl.com", fontSize = 12.sp, color = Color.Gray)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { /* Edit Profile */ },
            colors = ButtonDefaults.buttonColors(containerColor = SetCyanAccent),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.height(36.dp)
        ) {
            Text("Edit Profile", color = SetDarkBlue, fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
    }
}

@Composable
fun GeneralSettingsCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Tune, contentDescription = null, tint = SetDarkBlue)
                Spacer(modifier = Modifier.width(12.dp))
                Text("General", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = SetTextDark)
            }
            Spacer(modifier = Modifier.height(24.dp))
            
            // Currency row
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Default Currency", fontWeight = FontWeight.Medium, fontSize = 14.sp, color = SetTextDark)
                    Text("Base currency for all global reporting", fontSize = 10.sp, color = Color.Gray, lineHeight = 14.sp)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(SetBgCol)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("USD", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = SetTextDark)
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, modifier = Modifier.size(14.dp), tint = SetTextDark)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Language row
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Language", fontWeight = FontWeight.Medium, fontSize = 14.sp, color = SetTextDark)
                    Text("Regional formatting and display", fontSize = 10.sp, color = Color.Gray, lineHeight = 14.sp)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(SetBgCol)
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("ENGLISH (UK)", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = SetTextDark)
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, modifier = Modifier.size(14.dp), tint = SetTextDark)
                    }
                }
            }
        }
    }
}

@Composable
fun OfflineModeCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SetDarkBlue),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = SetCyanAccent)
                Spacer(modifier = Modifier.width(12.dp))
                Text("Offline Mode", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = SetCyanAccent)
            }
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Offline Sync", color = Color.White, fontSize = 14.sp)
                Switch(
                    checked = true,
                    onCheckedChange = { /* Toggle */ },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = SetCyanAccent,
                        checkedTrackColor = Color.White.copy(alpha = 0.2f)
                    )
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = Color.White.copy(alpha = 0.1f))
            Spacer(modifier = Modifier.height(16.dp))
            
            Text("STORAGE USAGE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = SetCyanAccent, letterSpacing = 1.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.Bottom) {
                Text("1.4", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Spacer(modifier = Modifier.width(4.dp))
                Text("GB", fontSize = 14.sp, color = Color.White, modifier = Modifier.padding(bottom = 4.dp))
            }
            Spacer(modifier = Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { 0.6f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = SetCyanAccent,
                trackColor = Color.White.copy(alpha = 0.2f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text("Includes maps and offline receipts", fontSize = 10.sp, color = Color.White.copy(alpha = 0.7f))
        }
    }
}

@Composable
fun NotificationsCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Notifications, contentDescription = null, tint = SetDarkBlue)
                Spacer(modifier = Modifier.width(12.dp))
                Text("Notifications", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = SetTextDark)
            }
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Push Notifications", fontWeight = FontWeight.Medium, fontSize = 13.sp, color = SetTextDark)
                Checkbox(checked = true, onCheckedChange = { /* Toggle */ }, colors = CheckboxDefaults.colors(checkedColor = SetDarkBlue))
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Email Summaries", fontWeight = FontWeight.Medium, fontSize = 13.sp, color = SetTextDark)
                Checkbox(checked = true, onCheckedChange = { /* Toggle */ }, colors = CheckboxDefaults.colors(checkedColor = SetDarkBlue))
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("Expense Alerts", fontWeight = FontWeight.Medium, fontSize = 13.sp, color = SetTextDark)
                Checkbox(checked = false, onCheckedChange = { /* Toggle */ }, colors = CheckboxDefaults.colors(checkedColor = SetDarkBlue))
            }
        }
    }
}

@Composable
fun SupportCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.SupportAgent, contentDescription = null, tint = Color(0xFF8D6E63))
                Spacer(modifier = Modifier.width(12.dp))
                Text("Support", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = SetTextDark)
            }
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(24.dp).clip(CircleShape).background(SetDarkBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Text("?", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Help Center", fontWeight = FontWeight.Medium, fontSize = 14.sp, color = SetTextDark)
                    Text("Browse guides and tutorials", fontSize = 10.sp, color = Color.Gray)
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(24.dp).clip(CircleShape).background(SetDarkBlue),
                    contentAlignment = Alignment.Center
                ) {
                    Text("i", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("About", fontWeight = FontWeight.Medium, fontSize = 14.sp, color = SetTextDark)
                    Text("Version 2.4.1-Stable", fontSize = 10.sp, color = Color.Gray)
                }
            }
        }
    }
}

@Composable
fun FooterLinks() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(start = 16.dp)) {
            Text("PRIVACY POLICY", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = SetDarkBlue, letterSpacing = 0.5.sp)
            Spacer(modifier = Modifier.width(24.dp))
            Text("TERMS OF SERVICE", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = SetDarkBlue, letterSpacing = 0.5.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            Text("LOG OUT", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFFC62828), modifier = Modifier.padding(end = 16.dp))
        }
    }
}
