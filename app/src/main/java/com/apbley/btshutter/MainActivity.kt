package com.apbley.btshutter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.apbley.btshutter.core.designsystem.theme.BTShutterTheme
import com.apbley.btshutter.navigation.BtShutterNavHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BTShutterTheme {
                BtShutterNavHost()
            }
        }
    }
}