package com.example.birthverificationsystem1.data

import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

object ApiClient {
    @Volatile
    private var serverAddress: String = ServerPreferences.DEFAULT_SERVER_ADDRESS

    fun configureServer(address: String) {
        serverAddress = address.trim().ifBlank { ServerPreferences.DEFAULT_SERVER_ADDRESS }
    }

    fun register(
        fullName: String,
        email: String,
        username: String,
        zanId: String,
        gender: String,
        password: String,
        address: String
    ): AppUser {
        val body = JSONObject()
            .put("fullName", fullName)
            .put("email", email)
            .put("username", username)
            .put("zanId", zanId)
            .put("gender", gender)
            .put("password", password)
            .put("address", address)
            .put("role", "USER")

        return parseUser(request("/auth/register", "POST", body))
    }

    fun login(email: String, password: String): AppUser {
        val body = JSONObject()
            .put("email", email)
            .put("password", password)

        return parseUser(request("/auth/login", "POST", body))
    }

    fun createVerification(userId: Long, description: String, filePath: String?): VerificationItem {
        val body = JSONObject()
            .put("userId", userId)
            .put("description", description)
            .put("filePath", filePath ?: "")
            .put("mimeType", "image/*")
            .put("url", filePath ?: "")

        return parseVerification(request("/verifications", "POST", body))
    }

    fun getVerifications(user: AppUser): List<VerificationItem> {
        val path = if (user.role == "USER") {
            "/verifications/user/${user.id}"
        } else {
            "/verifications"
        }
        val response = request(path, "GET", null)
        val array = JSONArray(response)
        return List(array.length()) { index -> parseVerification(array.getJSONObject(index).toString()) }
    }

    fun reviewVerification(id: Long, status: String, remarks: String): VerificationItem {
        val body = JSONObject()
            .put("status", status)
            .put("staffDescription", remarks)

        return parseVerification(request("/verifications/$id/review", "PUT", body))
    }

    private fun request(path: String, method: String, body: JSONObject?): String {
        val connection = (URL("${baseUrl()}$path").openConnection() as HttpURLConnection).apply {
            requestMethod = method
            connectTimeout = 15000
            readTimeout = 15000
            setRequestProperty("Content-Type", "application/json")
            setRequestProperty("Accept", "application/json")
            doInput = true
        }

        if (body != null) {
            connection.doOutput = true
            OutputStreamWriter(connection.outputStream).use { it.write(body.toString()) }
        }

        val stream = if (connection.responseCode in 200..299) {
            connection.inputStream
        } else {
            connection.errorStream
        }

        val response = BufferedReader(InputStreamReader(stream)).use { it.readText() }
        if (connection.responseCode !in 200..299) {
            val message = runCatching { JSONObject(response).optString("message") }.getOrNull()
            throw IllegalStateException(message.takeUnless { it.isNullOrBlank() } ?: "Request failed")
        }
        return response
    }

    private fun baseUrl(): String {
        var address = serverAddress.trim().ifBlank { ServerPreferences.DEFAULT_SERVER_ADDRESS }
        address = address.trimEnd('/')

        if (address.endsWith("/api")) {
            address = address.removeSuffix("/api")
        }

        if (!address.startsWith("http://") && !address.startsWith("https://")) {
            address = "http://$address"
        }

        val schemeEnd = address.indexOf("://").takeIf { it >= 0 } ?: 0
        val hostStart = if (schemeEnd > 0) schemeEnd + 3 else 0
        val pathStart = address.indexOf('/', startIndex = hostStart).takeIf { it >= 0 } ?: address.length
        val host = address.substring(hostStart, pathStart)

        if (!host.contains(":")) {
            address = address.replaceFirst(host, "$host:8080")
        }

        return "$address/api"
    }

    private fun parseUser(raw: String): AppUser {
        val json = JSONObject(raw)
        return AppUser(
            id = json.getLong("id"),
            fullName = json.optString("fullName"),
            email = json.optString("email"),
            username = json.optString("username"),
            zanId = json.optString("zanId"),
            role = json.optString("role"),
            gender = json.optString("gender").takeIf { it.isNotBlank() },
            address = json.optString("address").takeIf { it.isNotBlank() }
        )
    }

    private fun parseVerification(raw: String): VerificationItem {
        val json = JSONObject(raw)
        val user = json.optJSONObject("user")
        return VerificationItem(
            id = json.getLong("id"),
            description = json.optString("description"),
            status = json.optString("status"),
            staffDescription = json.optString("staffDescription").takeIf { it.isNotBlank() },
            filePath = json.optString("filePath").takeIf { it.isNotBlank() },
            url = json.optString("url").takeIf { it.isNotBlank() },
            citizenName = user?.optString("fullName")?.takeIf { it.isNotBlank() } ?: "Citizen"
        )
    }
}
