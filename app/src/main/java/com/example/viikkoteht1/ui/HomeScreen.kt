package com.example.viikkoteht1.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier) {
    OutlinedTextField(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        label = { Text("Task") },
    )
}

@Composable
fun DescriptionTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier) {
    OutlinedTextField(
        modifier = modifier,
        value = value,
        onValueChange = onValueChange,
        label = { Text("Description") },
    )
}

@Composable
fun TaskRow(
    task: Task,
    onToggleDone: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier) {
    Row(
        modifier = modifier.padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.done,
            onCheckedChange = { onToggleDone() })

        Text(
            text = task.title,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyLarge
        )

        IconButton(onClick = onDelete) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete task",
                tint = MaterialTheme.colorScheme.error
            )
        }
    }
}

@Composable
fun HomeScreen(viewModel: TaskViewModel = viewModel()) {
    val tasklist = viewModel.tasks
    var showingDoneTasks by remember { mutableStateOf(false) }

    // Näkyvissä olevat tehtävät
    val visibleTasks = remember(tasklist, showingDoneTasks) {
        if (showingDoneTasks) {
            filterByDone(tasklist, true)
        } else {
            tasklist
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth().padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "Tasks", style = MaterialTheme.typography.headlineLarge)

        // Painikkeet valmiiden tehtävien näyttämiseen, ja lajittelu
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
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

        // Uuden tehtävän lisäys
        var newTaskTitle by remember { mutableStateOf("New task ${tasklist.size + 1}") }
        var newTaskDescription by remember { mutableStateOf("New task description") }

        TaskTextField(modifier = Modifier.fillMaxWidth(),
            value = newTaskTitle,
            onValueChange = { newTaskTitle = it })
        DescriptionTextField(modifier = Modifier.fillMaxWidth(),
            value = newTaskDescription,
            onValueChange = { newTaskDescription = it })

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
        },
            modifier = Modifier.align(Alignment.End)) {
            Text("Add task")
        }

        // Tehtävälistan esittäminen
        LazyColumn(modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(visibleTasks) { task ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    TaskRow(modifier = Modifier.fillMaxWidth(),
                        task = task,
                        onToggleDone = { viewModel.toggleDone(task.id) },
                        onDelete = { viewModel.removeTask(task.id) })
                }
            }
        }
    }
}