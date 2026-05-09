package com.margaret.sponsorbridge.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.margaret.sponsorbridge.ui.theme.screens.childprofile.ChildProfileScreen
import com.margaret.sponsorbridge.ui.theme.screens.dashboard.DashboardScreen
import com.margaret.sponsorbridge.ui.theme.screens.login.LoginScreen
import com.margaret.sponsorbridge.ui.theme.screens.register.RegistrationScreen
import com.margaret.sponsorbridge.ui.theme.screens.splash.SplashScreen
import com.margaret.sponsorbridge.ui.theme.screens.update.UpdateScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController = navController)
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(
                navController = navController,
                onSignUpClick = { navController.navigate(ROUTE_REGISTER) }
            )
        }
        composable(ROUTE_REGISTER) {
            RegistrationScreen(
                navController = navController,
                onLoginClick = { navController.navigate(ROUTE_LOGIN) }
            )
        }
        composable(ROUTE_DASHBOARD) {
            DashboardScreen(
                onProfileClick = { navController.navigate(ROUTE_CHILD_PROFILE) },
                onUpdatesClick = { navController.navigate(ROUTE_UPDATE) }
            )
        }
        composable(ROUTE_CHILD_PROFILE) {
            ChildProfileScreen(
                onBackClick = { navController.popBackStack() },
                onViewUpdates = { navController.navigate(ROUTE_UPDATE) }
            )
        }
        composable(ROUTE_UPDATE) {
            UpdateScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

