package com.example.birthverificationsystem1.data

data class AppUser(
    val id: Long,
    val fullName: String,
    val email: String,
    val username: String,
    val zanId: String,
    val role: String,
    val gender: String?,
    val address: String?
)

data class VerificationItem(
    val id: Long,
    val description: String,
    val status: String,
    val staffDescription: String?,
    val filePath: String?,
    val url: String?,
    val citizenName: String
)

object SessionManager {
    var currentUser: AppUser? = null
}
