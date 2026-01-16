package com.example.einktg

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.einktg.core.di.AppModule
import com.example.einktg.core.navigation.AppNavigation
import com.example.einktg.core.utils.Config
import com.example.einktg.ui.theme.EinktgTheme

class MainActivity : ComponentActivity() {
    
    private val dependencies by lazy { AppModule.provideDependencies() }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Initialize config
        Config.init(this)

        setContent {
            EinktgTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(
                        dependencies = dependencies,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
    
    override fun onDestroy() {
        super.onDestroy()
        dependencies.repository.close()
    }
}