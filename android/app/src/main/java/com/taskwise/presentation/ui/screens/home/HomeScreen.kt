package com.taskwise.presentation.ui.screens.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.hilt.navigation.compose.hiltViewModel
import com.taskwise.presentation.ui.components.TaskDetailPane
import com.taskwise.presentation.ui.components.calendar.CalendarSidebar
import com.taskwise.presentation.ui.components.tree.TaskTreeSidebar
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToAddTask: (Long?) -> Unit,
    onNavigateToEditTask: (Long) -> Unit,
    onNavigateToDailyLog: (Long?) -> Unit,
    onNavigateToTasksByDate: (Long?) -> Unit,
    onNavigateToCategories: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val calendarDrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        ModalNavigationDrawer(
            drawerState = calendarDrawerState,
            drawerContent = {
                ModalDrawerSheet(modifier = Modifier.width(280.dp)) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        CalendarSidebar(
                            dueDates = state.dueDates,
                            onDateSelected = { dateMillis ->
                                scope.launch { calendarDrawerState.close() }
                                onNavigateToTasksByDate(dateMillis)
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }
        ) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        ModalDrawerSheet(modifier = Modifier.width(280.dp)) {
                            TaskTreeSidebar(
                                items = state.treeItems,
                                selectedTaskId = state.selectedTaskId,
                                onToggleExpand = viewModel::toggleExpanded,
                                onSelectTask = { taskId ->
                                    viewModel.selectTask(taskId)
                                    scope.launch { drawerState.close() }
                                },
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                ) {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = { Text("Taskwise") },
                                navigationIcon = {
                                    IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                        Icon(Icons.Default.Menu, contentDescription = "Open task list")
                                    }
                                },
                                actions = {
                                    IconButton(onClick = { scope.launch { calendarDrawerState.open() } }) {
                                        Icon(Icons.Default.DateRange, contentDescription = "Open calendar")
                                    }
                                    TextButton(onClick = { onNavigateToDailyLog(null) }) {
                                        Text("Daily Log")
                                    }
                                    TextButton(onClick = onNavigateToCategories) {
                                        Text("Categories")
                                    }
                                }
                            )
                        },
                        bottomBar = {
                            NavigationBar {
                                NavigationBarItem(
                                    icon = { Icon(Icons.Default.Add, contentDescription = null) },
                                    label = { Text("Add Task") },
                                    selected = false,
                                    onClick = { onNavigateToAddTask(null) }
                                )
                                // TODO: Add other navigation items
                            }
                        },
                        floatingActionButton = {
                            FloatingActionButton(onClick = { onNavigateToAddTask(null) }) {
                                Icon(Icons.Default.Add, contentDescription = "Add Task")
                            }
                        }
                    ) { paddingValues ->
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(paddingValues)
                        ) {
                            if (state.isLoading) {
                                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                            }

                            TaskDetailPane(
                                selectedTask = state.selectedTask,
                                breadcrumb = state.breadcrumb,
                                onAddSubtask = {
                                    state.selectedTaskId?.let { onNavigateToAddTask(it) }
                                },
                                modifier = Modifier.fillMaxSize()
                            )

                            state.error?.let { error ->
                                Snackbar(
                                    modifier = Modifier
                                        .align(Alignment.BottomCenter)
                                        .padding(16.dp)
                                ) {
                                    Text(error)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
