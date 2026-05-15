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
fun SignupScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }

    var password by remember { mutableStateOf("") }

    var confirmPassword by remember { mutableStateOf("") }

    var passwordVisible by remember { mutableStateOf(false) }

    var confirmVisible by remember { mutableStateOf(false) }

    var error by remember { mutableStateOf("") }

    fun isValidEmail(email: String): Boolean {

        val regex =
            Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

        return regex.matches(email)
    }

    fun isValidPassword(password: String): Boolean {

        val regex =
            Regex("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#\$%^&+=!])(?=\\S+$).{8,}$")

        return regex.matches(password)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF020617),
                        Color(0xFF0F172A),
                        Color(0xFF1E293B)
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
                    text = "Create Account",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Sign up to get started",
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

                Spacer(modifier = Modifier.height(18.dp))

                // CONFIRM PASSWORD
                OutlinedTextField(
                    value = confirmPassword,

                    onValueChange = {
                        confirmPassword = it
                    },

                    leadingIcon = {
                        Icon(
                            Icons.Default.Lock,
                            contentDescription = null,
                            tint = Color(0xFF60A5FA)
                        )
                    },

                    label = {
                        Text("Confirm Password")
                    },

                    visualTransformation =
                        if (confirmVisible)
                            VisualTransformation.None
                        else
                            PasswordVisualTransformation(),

                    trailingIcon = {

                        if (confirmPassword.isNotEmpty()) {

                            IconButton(
                                onClick = {
                                    confirmVisible = !confirmVisible
                                }
                            ) {

                                Icon(
                                    imageVector =
                                        if (confirmVisible)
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

                // ERROR
                if (error.isNotEmpty()) {

                    Text(
                        text = error,
                        color = Color(0xFFFF6B6B),
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                }

                // SIGNUP BUTTON
                Button(
                    onClick = {

                        when {

                            email.isEmpty()
                                    || password.isEmpty()
                                    || confirmPassword.isEmpty() -> {

                                error = "All fields are required"
                            }

                            !isValidEmail(email) -> {

                                error = "Enter valid email"
                            }

                            !isValidPassword(password) -> {

                                error =
                                    "Password must contain:\n" +
                                            "• 8 characters\n" +
                                            "• One uppercase letter\n" +
                                            "• One lowercase letter\n" +
                                            "• One number\n" +
                                            "• One special character\n" +
                                            "• No spaces"
                            }

                            password != confirmPassword -> {

                                error = "Passwords do not match"
                            }

                            else -> {

                                error = ""

                                FirebaseHelper.signup(
                                    email = email,
                                    password = password,

                                    onSuccess = {

                                        navController.navigate("login") {

                                            popUpTo("signup") {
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
                        "SIGN UP",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // LOGIN NAVIGATION
                TextButton(
                    onClick = {
                        navController.navigate("login")
                    }
                ) {

                    Text(
                        "Already have an account? Login",
                        color = Color(0xFF93C5FD),
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}