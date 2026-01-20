package com.example.viikkoteht1.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.viikkoteht1.domain.*

class TaskViewModel : ViewModel() {
    private var _tasks by mutableStateOf(listOf<Task>())
    val tasks: List<Task> get() = _tasks

    init {
        _tasks = mockTasks
    }

    fun addTask(task: Task) {
        _tasks = addTask(_tasks, task)
    }

    fun toggleDone(id: Int) {
        _tasks = toggleDone(_tasks, id)
    }

    fun filterByDone(done: Boolean) {
        _tasks = filterByDone(_tasks, done)
    }

    fun sortByDueDate() {
        _tasks = sortByDueDate(tasks)
    }

    fun removeTask(id: Int) {
        _tasks = removeTask(tasks, id)
    }
}