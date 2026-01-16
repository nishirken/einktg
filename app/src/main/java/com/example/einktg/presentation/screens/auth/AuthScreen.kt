package com.example.einktg.presentation.screens.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.einktg.presentation.components.CodeInput
import com.example.einktg.presentation.components.PhoneInput
import com.example.einktg.presentation.models.AuthState

@Composable
fun AuthScreen(
    viewModel: AuthViewModel,
    onAuthenticationSuccess: () -> Unit,
    modifier: Modifier = Modifier
) {
    val authState by viewModel.authState.collectAsState()
    
    LaunchedEffect(Unit) {
        viewModel.startAuthentication()
    }
    
    LaunchedEffect(authState) {
        if (authState is AuthState.Ready) {
            onAuthenticationSuccess()
        }
    }
    
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (authState) {
            AuthState.Initializing -> {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator()
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Starting TDLib...")
                }
            }
            
            AuthState.WaitingForPhoneNumber -> {
                PhoneInput(
                    onSubmit = viewModel::submitPhoneNumber
                )
            }
            
            AuthState.WaitingForCode -> {
                CodeInput(
                    onSubmit = viewModel::submitVerificationCode
                )
            }
            
            AuthState.WaitingForPassword -> {
                // TODO: Implement password input component
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text("2FA Password Required")
                    // Add password input field here
                }
            }
            
            AuthState.Ready -> {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("✓ Authenticated successfully!")
                    Text("Redirecting...")
                }
            }
            
            is AuthState.Error -> {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Error: ${(authState as AuthState.Error).message}",
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { viewModel.startAuthentication() }
                    ) {
                        Text("Retry")
                    }
                }
            }
        }
    }
}