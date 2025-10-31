package com.macharia.focus.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.macharia.focus.model.Subject

class StudyRepository {

    private val db = FirebaseFirestore.getInstance()
    private val collectionRef = db.collection("subjects")

    private var listenerRegistration: ListenerRegistration? = null

    // ✅ Add or update subject
    fun addSubject(subject: Subject) {
        if (subject.name.isNotEmpty()) {
            collectionRef.document(subject.name)
                .set(subject)
                .addOnSuccessListener { println("✅ Subject added/updated: ${subject.name}") }
                .addOnFailureListener { e -> println("❌ Error adding subject: ${e.message}") }
        }
    }

    // ✅ Delete subject
    fun deleteSubject(name: String) {
        if (name.isNotEmpty()) {
            collectionRef.document(name)
                .delete()
                .addOnSuccessListener { println("🗑️ Subject deleted: $name") }
                .addOnFailureListener { e -> println("❌ Error deleting subject: ${e.message}") }
        }
    }

    // ✅ Real-time listener for Firestore changes
    fun listenToSubjects(onUpdate: (List<Subject>) -> Unit) {
        // Remove previous listener (avoid duplicate callbacks)
        listenerRegistration?.remove()

        listenerRegistration = collectionRef.addSnapshotListener { snapshot, error ->
            if (error != null) {
                println("❌ Listen failed: ${error.message}")
                onUpdate(emptyList())
                return@addSnapshotListener
            }

            val subjects = snapshot?.documents?.mapNotNull { it.toObject(Subject::class.java) } ?: emptyList()
            onUpdate(subjects)
        }
    }

    // ✅ Stop listening (to prevent memory leaks)
    fun removeListener() {
        listenerRegistration?.remove()
        listenerRegistration = null
    }
}
