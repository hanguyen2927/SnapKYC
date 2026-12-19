package com.hanguyen.snapkyc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.hanguyen.snapkyc.core.ui.theme.SnapKYCTheme
import com.hanguyen.snapkyc.navigation.SnapKycNavHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SnapKYCTheme {
                Surface(Modifier.fillMaxSize()) { SnapKycNavHost() }
            }
        }
    }
}
