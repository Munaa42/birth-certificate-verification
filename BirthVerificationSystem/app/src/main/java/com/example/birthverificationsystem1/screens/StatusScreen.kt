package com.example.birthverificationsystem1.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.birthverificationsystem1.data.ApiClient
import com.example.birthverificationsystem1.data.SessionManager
import com.example.birthverificationsystem1.data.VerificationItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun StatusScreen(navController: NavController) {
    val user = SessionManager.currentUser
    var loading by remember { mutableStateOf(true) }
    var message by remember { mutableStateOf<String?>(null) }
    var requests by remember { mutableStateOf<List<VerificationItem>>(emptyList()) }
    val scope = rememberCoroutineScope()

    fun loadRequests() {
        if (user == null) {
            message = "Please login first"
            loading = false
            return
        }

        loading = true
        scope.launch {
            runCatching {
                withContext(Dispatchers.IO) { ApiClient.getVerifications(user) }
            }.onSuccess {
                requests = it
                message = null
            }.onFailure {
                message = it.message ?: "Failed to load requests"
            }
            loading = false
        }
    }

    LaunchedEffect(user?.id) {
        loadRequests()
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = if (user?.role == "USER") "My Verification Status" else "Verification Requests",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (loading) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }

        message?.let {
            Text(text = it, color = MaterialTheme.colorScheme.error)
            Spacer(modifier = Modifier.height(10.dp))
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(requests) { item ->
                VerificationCard(item, user?.role ?: "USER") {
                    loadRequests()
                }
            }
        }
    }
}

@Composable
private fun VerificationCard(item: VerificationItem, role: String, onUpdated: () -> Unit) {
    var remarks by remember { mutableStateOf(item.staffDescription ?: "") }
    var updating by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()
    val canReview = role == "STAFF" || role == "ADMIN"

    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(text = item.citizenName, style = MaterialTheme.typography.titleMedium)
            Text(text = item.description)
            Text(text = "Status: ${item.status}", color = MaterialTheme.colorScheme.primary)
            item.staffDescription?.let { Text(text = "Remarks: $it") }

            if (canReview) {
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = remarks,
                    onValueChange = { remarks = it },
                    label = { Text("Staff remarks") },
                    modifier = Modifier.fillMaxWidth()
                )
                error?.let { Text(text = it, color = MaterialTheme.colorScheme.error) }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 8.dp)) {
                    Button(enabled = !updating, onClick = {
                        updating = true
                        scope.launch {
                            runCatching {
                                withContext(Dispatchers.IO) { ApiClient.reviewVerification(item.id, "VALID", remarks) }
                            }.onSuccess { onUpdated() }
                                .onFailure { error = it.message ?: "Update failed" }
                            updating = false
                        }
                    }) {
                        Text("Approve")
                    }
                    OutlinedButton(enabled = !updating, onClick = {
                        updating = true
                        scope.launch {
                            runCatching {
                                withContext(Dispatchers.IO) { ApiClient.reviewVerification(item.id, "INVALID", remarks) }
                            }.onSuccess { onUpdated() }
                                .onFailure { error = it.message ?: "Update failed" }
                            updating = false
                        }
                    }) {
                        Text("Reject")
                    }
                }
            }
        }
    }
}

