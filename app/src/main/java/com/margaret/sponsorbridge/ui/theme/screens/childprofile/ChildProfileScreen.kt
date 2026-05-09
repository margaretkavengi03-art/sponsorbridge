package com.margaret.sponsorbridge.ui.theme.screens.childprofile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.margaret.sponsorbridge.R
import com.margaret.sponsorbridge.ui.theme.BridgeBlue
import com.margaret.sponsorbridge.ui.theme.DarkNavy
import com.margaret.sponsorbridge.ui.theme.SoftBlue
import com.margaret.sponsorbridge.ui.theme.SponsorBridgeTheme
import com.margaret.sponsorbridge.ui.theme.AppBlack

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChildProfileScreen(onBackClick: () -> Unit = {}, onViewUpdates: () -> Unit = {}, onSendMessage: () -> Unit = {}) {
    Scaffold(
        topBar = {
             // Wrapping CenterAlignedTopAppBar in a Box to prevent Scaffold measurement crashes
            // that can occur in some versions of Material 3 during layout subcomposition.
            Box {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            "Child Profile",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Black,
                                color = DarkNavy,
                                letterSpacing = (-0.5).sp,
                            )
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = BridgeBlue
                            )
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = SoftBlue
                    )
                )
            }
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
            // Profile Image Placeholder (Removed personal photo as requested)
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .clip(RoundedCornerShape(40.dp))
                    .background(Color.White)
                    .padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(36.dp))
                        .background(BridgeBlue.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile Placeholder",
                        modifier = Modifier.size(80.dp),
                        tint = BridgeBlue.copy(alpha = 0.4f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Child Name & Details
            Text(
                text = "Emanuel Ochieng",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = DarkNavy
                )
            )
            
            Row(
                modifier = Modifier.padding(top = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Replaced Badge with Surface for tag-like behavior.
                // Standalone Badge can sometimes cause issues in Scaffold measurement or layout.
                Surface(
                    color = BridgeBlue.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        "Age: 10",
                        color = BridgeBlue,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))

                Surface(
                    color = BridgeBlue.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        "Grade 4",
                        color = BridgeBlue,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // School Info
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "School:",
                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold, color = AppBlack)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "St. Jude Primary School",
                        style = MaterialTheme.typography.bodyMedium.copy(color = DarkNavy)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Description
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "About Emanuel",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = AppBlack)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Emanuel is a bright and curious boy who loves mathematics and playing football. He dreams of becoming an engineer one day. He lives with his grandmother and helps her with chores after school.",
                        style = MaterialTheme.typography.bodyMedium.copy(color = DarkNavy.copy(alpha = 0.7f), lineHeight = 22.sp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Progress Summary
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Progress Summary",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold, color = AppBlack)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    ProgressItem(label = "Education", status = "Improving", color = BridgeBlue)
                    Spacer(modifier = Modifier.height(12.dp))
                    ProgressItem(label = "Health", status = "Good", color = Color(0xFF4CAF50))
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Action Buttons
            Button(
                onClick = onViewUpdates,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BridgeBlue)
            ) {
                Icon(Icons.Default.History, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("View Updates", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = onSendMessage,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(24.dp),
                border = ButtonDefaults.outlinedButtonBorder.copy(width = 2.dp)
            ) {
                Icon(Icons.Default.Email, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Send Message", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun ProgressItem(label: String, status: String, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, style = MaterialTheme.typography.bodyMedium.copy(color = AppBlack))
        Surface(
            color = color.copy(alpha = 0.1f),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = status,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                style = MaterialTheme.typography.labelLarge.copy(color = color, fontWeight = FontWeight.ExtraBold)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChildProfileScreenPreview() {
    SponsorBridgeTheme {
        ChildProfileScreen()
    }
}
