package com.example.viikkoteht1.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.viikkoteht1.domain.*

class TaskViewModel : ViewModel() {
    var tasks by mutableStateOf(listOf<Task>())

    init {
        tasks = mockTasks
    }

    fun addTask(task: Task) {
        tasks = addTask(tasks, task)
    }

    fun toggleDone(id: Int) {
        tasks = toggleDone(tasks, id)
    }

    fun filterByDone(done: Boolean) {
        tasks = filterByDone(tasks, done)
    }

    fun sortByDueDate() {
        tasks = sortByDueDate(tasks)
    }

    fun removeTask(id: Int) {
        tasks = removeTask(tasks, id)
    }
}