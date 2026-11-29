package com.example.littlelemon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.rememberNavController
import com.example.littlelemon.data.UserPreferences
import com.example.littlelemon.navigation.Navigation

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val userPreferences = UserPreferences(applicationContext)
        setContent {
            MaterialTheme {
                Surface {
                    val navController = rememberNavController()
                    Navigation(
                        navController = navController,
                        userPreferences = userPreferences
                    )
                }
            }
        }
    }
}
