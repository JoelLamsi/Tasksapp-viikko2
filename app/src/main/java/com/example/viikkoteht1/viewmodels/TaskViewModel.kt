package com.example.viikkoteht1.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.viikkoteht1.domain.*
import java.time.LocalDate

class TaskViewModel : ViewModel() {
    var tasks by mutableStateOf(listOf<Task>())
        private set

    init {
        tasks = listOf(Task(1, "Fysiikan perusteet tietotekniikassa", "SI-järjestelmä", 5, LocalDate.of(2026, 1, 9), false),
            Task(2, "Mobiiliohjelmointi natiiviteknologioilla", "Kotlin-perusteet", 5, LocalDate.of(2026, 1, 15), false),
            Task(3, "Web- ja hybriditeknologiat mobiiliohjelmoinnissa", "Tavoitesyke", 5, LocalDate.of(2026, 1, 14), true),
            Task(4, "Fysiikan perusteet tietotekniikassa", "Kinematiikka", 5, LocalDate.of(2026, 1, 14), false),
            Task(5, "Mobiiliohjelmointi natiiviteknologioilla", "Käyttöliittymä", 5, LocalDate.of(2026, 1, 21), false),
            Task(6, "Web- ja hybriditeknologiat mobiiliohjelmoinnissa", "Modal", 5, LocalDate.of(2026, 1, 21), false))
    }



    fun addTask(task: Task)  {
        tasks = tasks + task
    }

    fun toggleDone(id: Int) {
        tasks = tasks.map { task ->
            if (task.id == id) {
                task.copy(done = !task.done)
            } else {
                task
            }
        }
    }

    fun filterByDone(done: Boolean) {
        tasks = tasks.filter { it.done == done }
    }

    fun sortByDueDate() {
        tasks = tasks.sortedByDescending { it.dueDate }
    }

    fun removeTask(id: Int) {
        tasks = removeTask(tasks, id)
    }
}