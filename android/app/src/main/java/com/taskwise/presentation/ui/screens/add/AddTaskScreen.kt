package com.taskwise.presentation.ui.screens.add

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.taskwise.domain.model.Category
import com.taskwise.presentation.ui.components.CategoryChip
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen(
    onNavigateBack: () -> Unit,
    onTaskSaved: () -> Unit = {},
    viewModel: AddTaskViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    // Handle success
    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            onTaskSaved()
        }
    }

    // Handle errors
    LaunchedEffect(uiState.error) {
        uiState.error?.let { error ->
            scope.launch {
                snackbarHostState.showSnackbar(error)
            }
            viewModel.clearError()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Task") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Navigate back"
                        )
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                AddTaskForm(
                    uiState = uiState,
                    onTitleChange = viewModel::updateTitle,
                    onDescriptionChange = viewModel::updateDescription,
                    onCategoryChange = viewModel::updateCategory,
                    onParentChange = viewModel::updateParentId,
                    onDueDateChange = viewModel::updateDueDate,
                    onSaveClick = viewModel::saveTask,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddTaskForm(
    uiState: AddTaskUiState,
    onTitleChange: (String) -> Unit,
    onDescriptionChange: (String) -> Unit,
    onCategoryChange: (Category) -> Unit,
    onParentChange: (Long?) -> Unit,
    onDueDateChange: (Long?) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var parentMenuExpanded by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState(initialSelectedDateMillis = uiState.dueDate)
    LaunchedEffect(uiState.dueDate) {
        datePickerState.setSelection(uiState.dueDate)
    }

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        val selected = datePickerState.selectedDateMillis
                        onDueDateChange(selected?.let { normalizeToLocalStartOfDay(it) })
                        showDatePicker = false
                    }
                ) { Text("Set") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Title field
        OutlinedTextField(
            value = uiState.title,
            onValueChange = onTitleChange,
            label = { Text("Task Title") },
            placeholder = { Text("Enter task title") },
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = "Task title input field" },
            singleLine = true,
            isError = uiState.title.isBlank() && uiState.title.isNotEmpty() // Show error if was filled but now blank
        )

        // Description field
        OutlinedTextField(
            value = uiState.description,
            onValueChange = onDescriptionChange,
            label = { Text("Description (Optional)") },
            placeholder = { Text("Enter task description") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .semantics { contentDescription = "Task description input field" },
            maxLines = 4
        )

        // Category selection
        Text(
            text = "Category",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurface
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            uiState.categories.forEach { category ->
                FilterChip(
                    selected = uiState.category == category,
                    onClick = { onCategoryChange(category) },
                    label = { Text(category.name) },
                    leadingIcon = {
                        CategoryChip(category = category)
                    },
                    modifier = Modifier.semantics {
                        contentDescription = "Select ${category.name} category"
                    }
                )
            }
        }

        // Parent task selection
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = formatParentLabel(uiState.parentId, uiState.parentOptions),
                onValueChange = {},
                label = { Text("Parent Task") },
                placeholder = { Text("No parent") },
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics { contentDescription = "Parent task selector" },
                readOnly = true,
                trailingIcon = {
                    IconButton(onClick = { parentMenuExpanded = true }) {
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "Select parent task"
                        )
                    }
                }
            )

            DropdownMenu(
                expanded = parentMenuExpanded,
                onDismissRequest = { parentMenuExpanded = false },
                modifier = Modifier.fillMaxWidth()
            ) {
                DropdownMenuItem(
                    text = { Text("No parent") },
                    onClick = {
                        onParentChange(null)
                        parentMenuExpanded = false
                    }
                )
                uiState.parentOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(formatParentOption(option)) },
                        onClick = {
                            onParentChange(option.id)
                            parentMenuExpanded = false
                        }
                    )
                }
            }
        }

        // Deadline
        OutlinedTextField(
            value = formatDueDate(uiState.dueDate),
            onValueChange = {},
            label = { Text("Deadline") },
            placeholder = { Text("Select a date") },
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = "Task deadline input field" },
            readOnly = true,
            trailingIcon = {
                TextButton(onClick = { showDatePicker = true }) {
                    Text("Pick")
                }
            }
        )

        if (uiState.dueDate != null) {
            TextButton(onClick = { onDueDateChange(null) }) {
                Text("Clear deadline")
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Save button
        Button(
            onClick = onSaveClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .semantics { contentDescription = "Save task button" },
            enabled = uiState.title.isNotBlank() && !uiState.isLoading
        ) {
            if (uiState.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            } else {
                Text("Save Task")
            }
        }
    }
}

private fun formatDueDate(millis: Long?): String {
    if (millis == null) return ""
    val date = Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault()).toLocalDate()
    return date.format(DateTimeFormatter.ofPattern("MMM d, yyyy"))
}

private fun formatParentLabel(parentId: Long?, options: List<ParentOption>): String {
    if (parentId == null) return "No parent"
    return options.firstOrNull { it.id == parentId }?.let { formatParentOption(it) } ?: "No parent"
}

private fun formatParentOption(option: ParentOption): String {
    val indent = "  ".repeat(option.depth)
    return "$indent${option.title}"
}

private fun normalizeToLocalStartOfDay(millis: Long): Long {
    val zone = ZoneId.systemDefault()
    val localDate = Instant.ofEpochMilli(millis).atZone(zone).toLocalDate()
    return localDate.atStartOfDay(zone).toInstant().toEpochMilli()
}
