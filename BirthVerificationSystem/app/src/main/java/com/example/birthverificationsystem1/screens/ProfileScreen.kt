package com.example.birthverificationsystem1.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.birthverificationsystem1.data.SessionManager
import com.example.birthverificationsystem1.navigation.Routes

@Composable
fun ProfileScreen(navController: NavController) {
    val user = SessionManager.currentUser

    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        Text("Profile", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))
        Text("Name: ${user?.fullName ?: "-"}")
        Text("Email: ${user?.email ?: "-"}")
        Text("Username: ${user?.username ?: "-"}")
        Text("ZAN ID: ${user?.zanId ?: "-"}")
        Text("Role: ${user?.role ?: "-"}")
        Text("Gender: ${user?.gender ?: "-"}")
        Text("Address: ${user?.address ?: "-"}")

        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = {
            SessionManager.currentUser = null
            navController.navigate(Routes.LOGIN) {
                popUpTo(Routes.HOME) { inclusive = true }
            }
        }) {
            Text("Logout")
        }
    }
}

