
package com.margaret.sponsorbridge.ui.theme.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.margaret.sponsorbridge.R
import com.margaret.sponsorbridge.navigation.ROUTE_LOGIN
import com.margaret.sponsorbridge.ui.theme.BridgeBlue
import com.margaret.sponsorbridge.ui.theme.DarkNavy
import com.margaret.sponsorbridge.ui.theme.SoftBlue
import com.margaret.sponsorbridge.ui.theme.SponsorBridgeTheme
  import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavHostController) {
    LaunchedEffect(Unit) {
        delay(3000)
        navController.navigate(ROUTE_LOGIN) {
            popUpTo(0) // Clear backstack
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color.White, SoftBlue)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        )  {
            // Branding Image - Circular logo using pic2.jpg
            Box(
                modifier = Modifier
                    .padding(bottom = 24.dp)
                    .size(140.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.pic2),
                    contentDescription = "SponsorBridge Logo",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            
            // App Name - Extra Large, High-end Gradient Typography
            Text(
                text = "SponsorBridge",
                style = MaterialTheme.typography.displayLarge.copy(
                    fontSize = 64.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = (-3.5).sp,
                    brush = Brush.verticalGradient(
                        colors = listOf(BridgeBlue, DarkNavy)
                    )
                )
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            // Tagline - Elegant and spaced
            Text(
                text = "Connecting Hearts, Changing Lives".uppercase(),
                style = MaterialTheme.typography.labelLarge.copy(
                    color = DarkNavy.copy(alpha = 0.5f),
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 3.sp,
                    fontSize = 12.sp
                )
            )
        }
        
        // Footer Text - Modern minimal styling
        Text(
            text = "Empowering Children Worldwide".uppercase(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 60.dp),
            style = MaterialTheme.typography.labelSmall.copy(
                color = BridgeBlue.copy(alpha = 0.4f),
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )
        )
    }
}


@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SponsorBridgeTheme {
        SplashScreen(rememberNavController())
    }
}
