package com.example.birthverificationsystem1.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.birthverificationsystem1.data.ApiClient
import com.example.birthverificationsystem1.data.ServerPreferences
import com.example.birthverificationsystem1.data.SessionManager
import com.example.birthverificationsystem1.navigation.Routes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun LoginScreen(navController: NavHostController) {

    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var serverAddress by remember { mutableStateOf(ServerPreferences.getServerAddress(context)) }
    var serverSaved by remember { mutableStateOf(true) }
    var loading by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        ApiClient.configureServer(serverAddress)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFEAF7F2),
                        Color(0xFFF8FBFF),
                        Color(0xFFFFF8EC)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Spacer(modifier = Modifier.height(28.dp))

            Surface(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(20.dp)),
                color = Color(0xFF0E7C66),
                shadowElevation = 8.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "BV",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Birth Verification",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF173B33)
            )

            Text(
                text = "Sign in to continue",
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFF60756F)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Text(
                        text = "Server Connection",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF173B33)
                    )

                    OutlinedTextField(
                        value = serverAddress,
                        onValueChange = {
                            serverAddress = it
                            serverSaved = false
                        },
                        label = { Text("IP address or host") },
                        placeholder = { Text("192.168.1.10:8080") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick = {
                            val cleanedAddress = serverAddress.trim()
                            if (cleanedAddress.isBlank()) {
                                message = "Please enter server IP address"
                            } else {
                                ServerPreferences.saveServerAddress(context, cleanedAddress)
                                ApiClient.configureServer(cleanedAddress)
                                serverSaved = true
                                message = "Server address saved"
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0E7C66))
                    ) {
                        Text(if (serverSaved) "Server Saved" else "Save Server")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    message?.let {
                        val isSuccess = it.contains("saved", ignoreCase = true)
                        Text(
                            text = it,
                            color = if (isSuccess) Color(0xFF0E7C66) else MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    Button(
                        enabled = !loading,
                        onClick = {
                            val cleanedAddress = serverAddress.trim()
                            if (cleanedAddress.isBlank()) {
                                message = "Please enter server IP address"
                                return@Button
                            }

                            ServerPreferences.saveServerAddress(context, cleanedAddress)
                            ApiClient.configureServer(cleanedAddress)
                            serverSaved = true
                            loading = true
                            message = null
                            scope.launch {
                                runCatching {
                                    withContext(Dispatchers.IO) { ApiClient.login(email.trim(), password) }
                                }.onSuccess {
                                    SessionManager.currentUser = it
                                    navController.navigate(Routes.HOME) {
                                        popUpTo(Routes.LOGIN) { inclusive = true }
                                    }
                                }.onFailure {
                                    message = it.message ?: "Login failed"
                                }
                                loading = false
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF173B33))
                    ) {
                        Text(if (loading) "Please wait..." else "Login")
                    }

                    TextButton(
                        onClick = {
                            val cleanedAddress = serverAddress.trim()
                            if (cleanedAddress.isNotBlank()) {
                                ServerPreferences.saveServerAddress(context, cleanedAddress)
                                ApiClient.configureServer(cleanedAddress)
                            }
                            navController.navigate(Routes.REGISTER)
                        }
                    ) {
                        Text("Create Account")
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))
        }
    }
}
