package com.example.electronicsshop.data.repository

import com.example.electronicsshop.data.model.UserProfile
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class AuthRepository @Inject constructor(private val auth: FirebaseAuth) {
    val currentUser: Flow<UserProfile?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            val user = firebaseAuth.currentUser
            trySend(user?.let { UserProfile(uid = it.uid, email = it.email.orEmpty()) })
        }
        auth.addAuthStateListener(listener)
        awaitClose { auth.removeAuthStateListener(listener) }
    }

    suspend fun login(email: String, password: String) = auth.signInWithEmailAndPassword(email.trim(), password).await()
    suspend fun signUp(email: String, password: String) = auth.createUserWithEmailAndPassword(email.trim(), password).await()
    fun logout() = auth.signOut()
    fun userId(): String? = auth.currentUser?.uid
    fun userEmail(): String = auth.currentUser?.email.orEmpty()
}
