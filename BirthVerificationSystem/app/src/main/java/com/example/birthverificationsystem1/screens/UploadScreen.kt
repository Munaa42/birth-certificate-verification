package com.example.birthverificationsystem1.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.example.birthverificationsystem1.data.ApiClient
import com.example.birthverificationsystem1.data.SessionManager
import com.example.birthverificationsystem1.navigation.Routes
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun UploadScreen(navController: NavController) {

    var imageUri by remember {
        mutableStateOf<Uri?>(null)
    }
    var description by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    val imagePicker =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri: Uri? ->
            imageUri = uri
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text("Submit Birth Certificate", style = MaterialTheme.typography.headlineSmall)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Birth details / description") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                imagePicker.launch("image/*")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Choose Birth Certificate")
        }

        Spacer(modifier = Modifier.height(20.dp))

        imageUri?.let {

            Image(
                painter = rememberAsyncImagePainter(it),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
            )

        }

        Spacer(modifier = Modifier.height(20.dp))

        message?.let {
            Text(text = it, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(12.dp))
        }

        Button(
            enabled = !loading && description.isNotBlank(),
            onClick = {
                val user = SessionManager.currentUser
                if (user == null) {
                    message = "Please login first"
                    return@Button
                }
                loading = true
                message = null
                scope.launch {
                    runCatching {
                        withContext(Dispatchers.IO) {
                            ApiClient.createVerification(user.id, description.trim(), imageUri?.toString())
                        }
                    }.onSuccess {
                        message = "Request submitted successfully"
                        navController.navigate(Routes.STATUS)
                    }.onFailure {
                        message = it.message ?: "Submission failed"
                    }
                    loading = false
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (loading) "Submitting..." else "Submit Request")
        }

    }

}
