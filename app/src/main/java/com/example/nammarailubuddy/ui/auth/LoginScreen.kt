package com.example.nammarailubuddy.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.nammarailubuddy.data.FirebaseHelper

@Composable
fun LoginScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var passwordVisible by remember { mutableStateOf(false) }

    var error by remember { mutableStateOf("") }

    fun isValidEmail(email: String): Boolean {
        val regex = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        return regex.matches(email)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0F172A),
                        Color(0xFF1E293B),
                        Color(0xFF334155)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .shadow(
                    elevation = 18.dp,
                    shape = RoundedCornerShape(28.dp)
                ),

            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF111827)
            ),

            shape = RoundedCornerShape(28.dp)
        ) {

            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "🚆",
                    fontSize = 52.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Welcome Back",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Login to continue your journey",
                    color = Color(0xFFCBD5E1),
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(28.dp))

                // EMAIL
                OutlinedTextField(
                    value = email,

                    onValueChange = {
                        email = it
                    },

                    leadingIcon = {
                        Icon(
                            Icons.Default.Email,
                            contentDescription = null,
                            tint = Color(0xFF60A5FA)
                        )
                    },

                    label = {
                        Text("Email")
                    },

                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF60A5FA),
                        unfocusedBorderColor = Color(0xFF64748B),
                        focusedLabelColor = Color(0xFF60A5FA),
                        unfocusedLabelColor = Color(0xFFCBD5E1),
                        cursorColor = Color.White,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(16.dp),

                    singleLine = true
                )

                Spacer(modifier = Modifier.height(18.dp))

                // PASSWORD
                OutlinedTextField(
                    value = password,

                    onValueChange = {
                        password = it
                    },

                    leadingIcon = {
                        Icon(
                            Icons.Default.Lock,
                            contentDescription = null,
                            tint = Color(0xFF60A5FA)
                        )
                    },

                    label = {
                        Text("Password")
                    },

                    visualTransformation =
                        if (passwordVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),

                    trailingIcon = {

                        if (password.isNotEmpty()) {

                            IconButton(
                                onClick = {
                                    passwordVisible = !passwordVisible
                                }
                            ) {

                                Icon(
                                    imageVector =
                                        if (passwordVisible)
                                            Icons.Default.VisibilityOff
                                        else
                                            Icons.Default.Visibility,

                                    contentDescription = null,
                                    tint = Color(0xFFCBD5E1)
                                )
                            }
                        }
                    },

                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF60A5FA),
                        unfocusedBorderColor = Color(0xFF64748B),
                        focusedLabelColor = Color(0xFF60A5FA),
                        unfocusedLabelColor = Color(0xFFCBD5E1),
                        cursorColor = Color.White,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    ),

                    modifier = Modifier.fillMaxWidth(),

                    shape = RoundedCornerShape(16.dp),

                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // ERROR MESSAGE
                if (error.isNotEmpty()) {

                    Text(
                        text = error,
                        color = Color(0xFFFF6B6B),
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                }

                // LOGIN BUTTON
                Button(
                    onClick = {

                        when {

                            email.isEmpty() || password.isEmpty() -> {
                                error = "All fields are required"
                            }

                            !isValidEmail(email) -> {
                                error = "Enter valid email"
                            }

                            else -> {

                                error = ""

                                FirebaseHelper.login(
                                    email = email,
                                    password = password,

                                    onSuccess = {

                                        navController.navigate("home") {

                                            popUpTo("login") {
                                                inclusive = true
                                            }
                                        }
                                    },

                                    onFailure = {
                                        error = it
                                    }
                                )
                            }
                        }
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2563EB)
                    ),

                    shape = RoundedCornerShape(16.dp)
                ) {

                    Text(
                        "LOGIN",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // SIGNUP NAVIGATION
                TextButton(
                    onClick = {
                        navController.navigate("signup")
                    }
                ) {

                    Text(
                        "New user? Sign Up",
                        color = Color(0xFF93C5FD),
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}