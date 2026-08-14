package com.eps.escalade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.eps.escalade.ui.EscaladeNavHost
import com.eps.escalade.ui.theme.EscaladeAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EscaladeAppTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    EscaladeNavHost()
                }
            }
        }
    }
}
