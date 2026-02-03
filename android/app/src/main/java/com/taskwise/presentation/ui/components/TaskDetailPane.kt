package com.taskwise.presentation.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.taskwise.domain.model.Task

@Composable
fun TaskDetailPane(
    selectedTask: Task?,
    breadcrumb: List<Task>,
    onAddSubtask: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier.fillMaxSize()) {
        if (selectedTask == null) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "Select a task",
                    style = MaterialTheme.typography.headlineSmall
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Choose a task from the sidebar to view details.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            return@Surface
        }

        Column(modifier = Modifier.padding(24.dp)) {
            if (breadcrumb.isNotEmpty()) {
                Row(modifier = Modifier.padding(bottom = 12.dp)) {
                    Text(
                        text = breadcrumb.joinToString(" / ") { it.title },
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Text(
                text = selectedTask.title,
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            CategoryChip(category = selectedTask.category)

            Spacer(modifier = Modifier.height(12.dp))

            Button(onClick = onAddSubtask) {
                Text("Add Subtask")
            }

            if (selectedTask.description.isNotBlank()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = selectedTask.description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = if (selectedTask.isCompleted) "Completed" else "Active",
                style = MaterialTheme.typography.labelLarge,
                color = if (selectedTask.isCompleted) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.onSurface
                }
            )
        }
    }
}
