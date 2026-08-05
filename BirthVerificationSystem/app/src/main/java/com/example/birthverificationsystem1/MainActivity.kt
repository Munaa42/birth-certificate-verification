
package com.example.birthverificationsystem1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.birthverificationsystem1.navigation.AppNavigation
import com.example.birthverificationsystem1.ui.theme.BirthVerificationSystem1Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            BirthVerificationSystem1Theme {

                AppNavigation()

            }
        }
    }
}