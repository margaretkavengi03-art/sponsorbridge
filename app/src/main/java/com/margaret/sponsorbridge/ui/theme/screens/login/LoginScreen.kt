package com.margaret.sponsorbridge.ui.theme.screens.login

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.margaret.sponsorbridge.data.AuthViewModel
import com.margaret.sponsorbridge.ui.theme.BridgeBlue
import com.margaret.sponsorbridge.ui.theme.DarkNavy
import com.margaret.sponsorbridge.ui.theme.SoftBlue
import com.margaret.sponsorbridge.ui.theme.SponsorBridgeTheme

@Composable
fun LoginScreen(navController: NavHostController, onSignUpClick: () -> Unit = {}) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = SoftBlue
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Main Content Area - Scrollable for accessibility on all device sizes
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp)
                    .imePadding(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                // 1. Prominent Top Spacing: Moving branding down as requested (180.dp)
                Spacer(modifier = Modifier.height(180.dp))

                // 2. Branding Section: Modern icon integration with a clean white container
                Surface(
                    color = Color.White.copy(alpha = 0.8f),
                    shape = RoundedCornerShape(32.dp),
                    modifier = Modifier.size(120.dp),
                    shadowElevation = 2.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.VolunteerActivism,
                            contentDescription = null,
                            tint = BridgeBlue,
                            modifier = Modifier.size(90.dp) // Prominent 90.dp icon
                        )
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))

                // 3. Bold Typography: Maximum title prominence for SponsorBridge
                Text(
                    text = "SponsorBridge",
                    style = MaterialTheme.typography.displayLarge.copy(
                        fontWeight = FontWeight.Black,
                        color = DarkNavy,
                        fontSize = 52.sp, // Optimized size
                        letterSpacing = (-2.5).sp // Modern tight letter spacing
                    ),
                    maxLines = 1,
                    softWrap = false
                )

                // Tagline with refined styling
                Text(
                    text = "Connecting Hearts, Changing Lives",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = BridgeBlue,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.2.sp
                    )
                )

                Spacer(modifier = Modifier.height(56.dp))

                // 4. Input Fields: Modern style with extra "soft" rounded corners and high contrast
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email Address") },
                    placeholder = { Text("Enter your email") },
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Email, contentDescription = null, tint = BridgeBlue)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp), // Extra soft corners for compassion
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BridgeBlue,
                        unfocusedBorderColor = Color.Transparent,
                        focusedLabelColor = BridgeBlue,
                        unfocusedLabelColor = DarkNavy.copy(alpha = 0.5f),
                        cursorColor = BridgeBlue,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(24.dp)) // Increased spacing for breathability

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") },
                    leadingIcon = {
                        Icon(imageVector = Icons.Default.Lock, contentDescription = null, tint = BridgeBlue)
                    },
                    trailingIcon = {
                        val image = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(imageVector = image, contentDescription = "Toggle password visibility", tint = BridgeBlue.copy(alpha = 0.3f))
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp), // Extra soft corners
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = BridgeBlue,
                        unfocusedBorderColor = Color.Transparent,
                        focusedLabelColor = BridgeBlue,
                        unfocusedLabelColor = DarkNavy.copy(alpha = 0.5f),
                        cursorColor = BridgeBlue,
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                // Forgot Password Link
                TextButton(
                    onClick = { /* Handle Forgot Password */ },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text(
                        text = "Forgot Password?",
                        color = BridgeBlue,
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                    )
                }

                Spacer(modifier = Modifier.height(40.dp)) // More space before action button

                // 5. Action: Highly Prominent Styled Login Button
                Button(
                    onClick = {
                        val authViewModel = AuthViewModel(navController, context)
                        authViewModel.login(email.trim(), password.trim())
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp), // Prominent height
                    shape = RoundedCornerShape(24.dp), // Consistent soft corners
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BridgeBlue,
                        contentColor = Color.White
                    ),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 8.dp, // High prominence
                        pressedElevation = 2.dp
                    )
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Login",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Black,
                                letterSpacing = 2.sp // Modern tracked look
                            )
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                // Add buffer to ensure content isn't covered by anchored footer
                Spacer(modifier = Modifier.height(100.dp))
            }

            // 6. Footer: Properly anchored at the bottom with modern balance
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(bottom = 32.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Don't have an account? ",
                    color = DarkNavy.copy(alpha = 0.6f),
                    style = MaterialTheme.typography.bodyMedium
                )
                TextButton(
                    onClick = onSignUpClick,
                    contentPadding = PaddingValues(horizontal = 4.dp)
                ) {
                    Text(
                        text = "Sign Up",
                        color = BridgeBlue,
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.ExtraBold)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    SponsorBridgeTheme {
        LoginScreen(rememberNavController())
    }
}
