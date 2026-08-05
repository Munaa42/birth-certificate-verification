package com.example.birthverificationsystem1.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.birthverificationsystem1.data.SessionManager
import com.example.birthverificationsystem1.navigation.Routes

@Composable
fun HomeScreen(navController: NavController) {
    val user = SessionManager.currentUser

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Welcome ${user?.fullName ?: "Home"}",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(text = "Role: ${user?.role ?: "Guest"}")

        Spacer(
            modifier = Modifier.height(30.dp)
        )


        Button(
            onClick = { navController.navigate(Routes.UPLOAD) },
            enabled = user?.role == "USER"
        ) {
            Text("Upload Birth Certificate")
        }


        Spacer(
            modifier = Modifier.height(15.dp)
        )


        Button(
            onClick = { navController.navigate(Routes.STATUS) }
        ) {
            Text(if (user?.role == "USER") "Check Verification Status" else "Review Requests")
        }


        Spacer(
            modifier = Modifier.height(15.dp)
        )


        Button(
            onClick = { navController.navigate(Routes.PROFILE) }
        ) {
            Text("Profile")
        }

    }
}
