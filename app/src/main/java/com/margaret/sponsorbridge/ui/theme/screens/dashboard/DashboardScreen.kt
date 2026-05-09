package com.margaret.sponsorbridge.ui.theme.screens.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.margaret.sponsorbridge.R
import com.margaret.sponsorbridge.ui.theme.BridgeBlue
import com.margaret.sponsorbridge.ui.theme.DarkNavy
import com.margaret.sponsorbridge.ui.theme.SoftBlue
import com.margaret.sponsorbridge.ui.theme.SponsorBridgeTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(onProfileClick: () -> Unit = {}, onUpdatesClick: () -> Unit = {}) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "SponsorBridge",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Black,
                            color = DarkNavy,
                            letterSpacing = (-1).sp
                        )
                    )
                },
                actions = {
                    IconButton(onClick = { /* Handle Notifications */ }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = BridgeBlue)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = SoftBlue
                )
            )
        },
        containerColor = SoftBlue
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Welcome Message
            WelcomeHeader(userName = "Margaret Kavengi Mitau")

            Spacer(modifier = Modifier.height(28.dp))

            // 2. Sponsored Child Summary Card
            SectionTitle(title = "Your Sponsored Child")
            Spacer(modifier = Modifier.height(12.dp))
            ChildSummaryCard(
                name = "Emanuel Ochieng",
                age = "8 years old",
                gender = "Male",
                school = "St. Jude Primary School"
            )

            Spacer(modifier = Modifier.height(28.dp))

            // 3. Layout Update Section (Recent Activity)
            SectionTitle(title = "Recent Updates")
            Spacer(modifier = Modifier.height(12.dp))
            UpdateItem(
                title = "New Progress Report",
                date = "Oct 24, 2023",
                icon = Icons.Rounded.Description
            )
            UpdateItem(
                title = "School Term Started",
                date = "Oct 15, 2023",
                icon = Icons.Rounded.School
            )

            Spacer(modifier = Modifier.height(32.dp))

            // 4. Action Buttons Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DashboardActionCard(
                    label = "Profile",
                    icon = Icons.Rounded.Person,
                    modifier = Modifier.weight(1f),
                    onClick = onProfileClick
                )
                DashboardActionCard(
                    label = "Updates",
                    icon = Icons.Rounded.Newspaper,
                    modifier = Modifier.weight(1f),
                    onClick = onUpdatesClick
                )
                DashboardActionCard(
                    label = "Messages",
                    icon = Icons.Rounded.ChatBubble,
                    modifier = Modifier.weight(1f),
                    onClick = { /* Navigate to Messages */ }
                )
            }
            
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun WelcomeHeader(userName: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Welcome back,",
                style = MaterialTheme.typography.bodyLarge,
                color = DarkNavy.copy(alpha = 0.6f)
            )
            Text(
                text = userName,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Black,
                    color = DarkNavy
                )
            )
        }
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(Color.White)
        ) {
            Image(
                painter = painterResource(id = R.drawable.pic),
                contentDescription = "User Profile",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Composable
fun ChildSummaryCard(name: String, age: String, gender: String, school: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = DarkNavy
                    )
                )
                Text(text = "$age • $gender", color = DarkNavy.copy(alpha = 0.6f))
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.LocationOn, contentDescription = null, modifier = Modifier.size(14.dp), tint = BridgeBlue)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = school, style = MaterialTheme.typography.bodySmall, color = BridgeBlue, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        modifier = Modifier.fillMaxWidth(),
        style = MaterialTheme.typography.titleMedium.copy(
            fontWeight = FontWeight.Bold,
            color = DarkNavy
        )
    )
}

@Composable
fun UpdateItem(title: String, date: String, icon: ImageVector) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
             .padding(vertical = 8.dp)
            .background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = BridgeBlue, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(text = title, fontWeight = FontWeight.Bold, color = DarkNavy)
            Text(text = date, style = MaterialTheme.typography.bodySmall, color = DarkNavy.copy(alpha = 0.5f))
        }
    }
}

@Composable
fun DashboardActionCard(label: String, icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedCard(
        onClick = onClick,
        modifier = modifier.height(110.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.outlinedCardColors(containerColor = Color.White),
        border = CardDefaults.outlinedCardBorder().copy(brush = androidx.compose.ui.graphics.SolidColor(BridgeBlue.copy(alpha = 0.1f)))
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, tint = BridgeBlue, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkNavy
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenPreview() {
    SponsorBridgeTheme {
        DashboardScreen()
    }
}
