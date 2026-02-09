package com.taskwise.presentation.ui.screens.daily

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.taskwise.domain.model.Task
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DailyLogScreen(
    onNavigateBack: () -> Unit,
    initialDateMillis: Long? = null,
    viewModel: DailyLogViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(initialDateMillis) {
        initialDateMillis?.let { viewModel.setDate(it) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Daily Log") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Navigate back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                DailyLogContent(
                    dateMillis = state.dateMillis,
                    createdTasks = state.createdTasks,
                    completedTasks = state.completedTasks,
                    onPreviousDay = viewModel::goToPreviousDay,
                    onNextDay = viewModel::goToNextDay,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@Composable
private fun DailyLogContent(
    dateMillis: Long,
    createdTasks: List<Task>,
    completedTasks: List<Task>,
    onPreviousDay: () -> Unit,
    onNextDay: () -> Unit,
    modifier: Modifier = Modifier
) {
    val formatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    val dateLabel = formatter.format(Date(dateMillis))

    Column(modifier = modifier.padding(16.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            TextButton(onClick = onPreviousDay) {
                Text("Previous")
            }
            Text(text = dateLabel, style = MaterialTheme.typography.titleMedium)
            TextButton(onClick = onNextDay) {
                Text("Next")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Created Today", style = MaterialTheme.typography.titleSmall)
        Spacer(modifier = Modifier.height(8.dp))
        DailyLogTaskList(tasks = createdTasks, emptyLabel = "No tasks created")

        Spacer(modifier = Modifier.height(16.dp))

        Text("Completed Today", style = MaterialTheme.typography.titleSmall)
        Spacer(modifier = Modifier.height(8.dp))
        DailyLogTaskList(tasks = completedTasks, emptyLabel = "No tasks completed")
    }
}

@Composable
private fun DailyLogTaskList(
    tasks: List<Task>,
    emptyLabel: String
) {
    if (tasks.isEmpty()) {
        Text(text = emptyLabel, style = MaterialTheme.typography.bodyMedium)
        return
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(tasks) { task ->
            DailyLogTaskRow(task = task)
        }
    }
}

@Composable
private fun DailyLogTaskRow(task: Task) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = task.title, style = MaterialTheme.typography.bodyLarge)
            if (task.description.isNotBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = task.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
