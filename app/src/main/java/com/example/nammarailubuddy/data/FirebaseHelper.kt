package com.example.nammarailubuddy.data

import com.google.firebase.auth.FirebaseAuth

object FirebaseHelper {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    // SIGNUP
    fun signup(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Signup Failed")
            }
    }

    // LOGIN
    fun login(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (String) -> Unit
    ) {

        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onFailure(it.message ?: "Login Failed")
            }
    }

    // LOGOUT
    fun logout() {
        auth.signOut()
    }

    // CHECK USER
    fun isUserLoggedIn(): Boolean {
        return auth.currentUser != null
    }

    // CURRENT USER EMAIL
    fun getCurrentUserEmail(): String {
        return auth.currentUser?.email ?: ""
    }
}