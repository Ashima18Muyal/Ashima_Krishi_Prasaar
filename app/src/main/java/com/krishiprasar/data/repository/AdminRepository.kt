package com.krishiprasar.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class AdminRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    val isLoggedIn: Boolean get() = auth.currentUser != null

    suspend fun login(email: String, password: String) {
        auth.signInWithEmailAndPassword(email, password).await()
    }

    fun logout() = auth.signOut()

    suspend fun upsert(collection: String, documentId: String, value: Any) {
        firestore.collection(collection).document(documentId).set(value).await()
    }

    suspend fun delete(collection: String, documentId: String) {
        firestore.collection(collection).document(documentId).delete().await()
    }
}
