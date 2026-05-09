package com.margaret.sponsorbridge.ui.theme.screens.update

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.margaret.sponsorbridge.ui.theme.BridgeBlue
import com.margaret.sponsorbridge.ui.theme.DarkNavy
import com.margaret.sponsorbridge.ui.theme.SoftBlue
import com.margaret.sponsorbridge.ui.theme.SponsorBridgeTheme
import com.margaret.sponsorbridge.ui.theme.AppBlack

data class ChildUpdate(
    val id: Int,
    val title: String,
    val date: String,
    val description: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateScreen(onBackClick: () -> Unit = {}) {
    val updates = listOf(
        ChildUpdate(
            1,
            "Education Update",
            "Oct 24, 2025",
            "Emanuel has shown great progress in his mathematics classes this term. He is now among the top students in his grade."
        ),
        ChildUpdate(
            2,
            "Health Checkup",
            "Oct 10, 2025",
            "The quarterly health screening was conducted. Emanuel is in excellent health and has grown 2cm since the last visit."
        ),
        ChildUpdate(
            3,
            "New School Term",
            "Sept 15, 2025",
            "Emanuel has successfully started his new school year at St. Jude Primary School. He was very excited to receive his new uniform and books."
        ),
        ChildUpdate(
            4,
            "Community Day",
            "Aug 28, 2025",
            "Emanuel participated in the local community cleaning day and enjoyed playing football with his friends afterwards."
        )
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "Child Updates",
                        style = MaterialTheme.typography.displaySmall.copy(
                            fontWeight = FontWeight.Black,
                            color = DarkNavy,
                            letterSpacing = (-1.5).sp,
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
        },
        containerColor = SoftBlue
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(updates) { update ->
                UpdateCard(update)
            }
        }
    }
}

@Composable
fun UpdateCard(update: ChildUpdate) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = update.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.ExtraBold,
                        color = AppBlack,
                    )
                )
                Text(
                    text = update.date,
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = AppBlack,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = update.description,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = DarkNavy.copy(alpha = 0.7f),
                    lineHeight = 20.sp
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun UpdateScreenPreview() {
    SponsorBridgeTheme {
        UpdateScreen()
    }
}
