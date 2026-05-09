package com.margaret.sponsorbridge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.margaret.sponsorbridge.navigation.AppNavHost
import com.margaret.sponsorbridge.ui.theme.SponsorBridgeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SponsorBridgeTheme {
                AppNavHost()
            }
        }
    }
}
