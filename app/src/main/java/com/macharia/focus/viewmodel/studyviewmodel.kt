package com.macharia.focus.viewmodel

import androidx.lifecycle.ViewModel
import com.macharia.focus.model.Subject
import com.macharia.focus.repository.StudyRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class StudyViewModel : ViewModel() {

    private val repository = StudyRepository()

    private val _subjects = MutableStateFlow<List<Subject>>(emptyList())
    val subjects: StateFlow<List<Subject>> = _subjects

    init {
        // ✅ Real-time Firestore updates
        repository.listenToSubjects { list ->
            _subjects.value = list.sortedBy { it.name } // optional sorting
        }
    }

    fun addSubject(subject: Subject) {
        repository.addSubject(subject)
    }

    fun deleteSubject(name: String) {
        repository.deleteSubject(name)
    }

    fun markSessionDone(subject: Subject) {
        val updated = subject.copy(completedSessions = subject.completedSessions + 1)
        repository.addSubject(updated)
    }

    override fun onCleared() {
        super.onCleared()
        repository.removeListener()
    }
}
