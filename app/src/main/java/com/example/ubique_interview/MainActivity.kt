package com.example.ubique_interview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.ubique_interview.ui.AppNavigation
import com.example.ubique_interview.ui.theme.Template_projectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Template_projectTheme {
                AppNavigation()
            }
        }
    }
}