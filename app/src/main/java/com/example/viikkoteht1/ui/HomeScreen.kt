package com.example.viikkoteht1.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.viikkoteht1.domain.Task
import com.example.viikkoteht1.domain.filterByDone
import com.example.viikkoteht1.viewmodels.TaskViewModel
import java.time.LocalDate
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton

@Composable
fun TaskTextField(
    task: String,
    onTaskChange: (String) -> Unit) {
    OutlinedTextField(
        value = task,
        onValueChange = onTaskChange,
        label = { Text("Task") },
    )
}

@Composable
fun DescriptionTextField(
    description: String,
    onDescriptionChange: (String) -> Unit) {
    OutlinedTextField(
        value = description,
        onValueChange = onDescriptionChange,
        label = { Text("Description") },
    )
}

@Composable
fun TaskRow(
    task: Task,
    onToggleDone: () -> Unit,
    onDelete: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = task.done,
            onCheckedChange = { onToggleDone() })

        Text(text = task.title,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyLarge)

        IconButton(onClick = onDelete) {
            Icon(imageVector = Icons.Default.Delete,
                contentDescription = "Delete task",
                tint = MaterialTheme.colorScheme.error)
        }
    }

@Composable
fun HomeScreen(viewModel: TaskViewModel = viewModel()) {
    val tasklist = viewModel.tasks
    var showingDoneTasks by remember { mutableStateOf(false) }

    val visibleTasks = remember(tasklist,showingDoneTasks) {
        if (showingDoneTasks) {
            filterByDone(tasklist, true)
        } else {
            tasklist
        }
    }
    Column(Modifier.padding(32.dp)) {
        Text(text = "Tasks", style = MaterialTheme.typography.headlineLarge)

        Row() {
            Button(onClick = {
                showingDoneTasks = !showingDoneTasks
            }) { Text(if (showingDoneTasks) "Show all" else "Show done") }

            Spacer(Modifier.padding(2.dp))

            Button(onClick = {
                viewModel.sortByDueDate()
            }) {
                Text("Sort by Latest")
            }
        }

        Spacer(Modifier.padding(8.dp))

        var newTaskTitle by remember { mutableStateOf("New task ${tasklist.size + 1}") }
        var newTaskDescription by remember { mutableStateOf("New task description") }

        TaskTextField(task = newTaskTitle, onTaskChange = { newTaskTitle = it })
        DescriptionTextField(description = newTaskDescription, onDescriptionChange = { newTaskDescription = it })

        Button(onClick = {
            val newTask = Task(
                id = tasklist.size + 1,
                title = newTaskTitle,
                description = newTaskDescription,
                priority = 1,
                done = false,
                dueDate = LocalDate.now().plusDays(30)
            )
            viewModel.addTask(newTask)
        }) {
            Text("Add task")
        }

        Spacer(Modifier.padding(8.dp))

        LazyColumn() {
            items(visibleTasks) { task ->
                TaskRow(task = task,
                    { viewModel.toggleDone(task.id) },
                    onDelete = { viewModel.removeTask(task.id) })
            }
        }
    }
}
