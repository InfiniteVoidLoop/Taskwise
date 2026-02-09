package com.taskwise.presentation.ui.components.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.ZoneId

@Composable
fun CalendarSidebar(
    dueDates: Map<LocalDate, Int>,
    onDateSelected: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier.fillMaxSize()) {
        var visibleMonth by remember { mutableStateOf(YearMonth.now()) }
        val monthLabel = visibleMonth.format(DateTimeFormatter.ofPattern("MMMM yyyy"))

        Column(modifier = Modifier.fillMaxSize()) {
            Text(
                text = "Calendar",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = { visibleMonth = visibleMonth.minusMonths(1) }) {
                    Icon(Icons.Default.KeyboardArrowLeft, contentDescription = "Previous month")
                }
                Text(
                    text = monthLabel,
                    style = MaterialTheme.typography.titleSmall
                )
                IconButton(onClick = { visibleMonth = visibleMonth.plusMonths(1) }) {
                    Icon(Icons.Default.KeyboardArrowRight, contentDescription = "Next month")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            CalendarGrid(
                visibleMonth = visibleMonth,
                dueDates = dueDates,
                onDateSelected = onDateSelected,
                modifier = Modifier.padding(horizontal = 12.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Days with deadlines are marked.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}

@Composable
private fun CalendarGrid(
    visibleMonth: YearMonth,
    dueDates: Map<LocalDate, Int>,
    onDateSelected: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val today = LocalDate.now()
    val zone = ZoneId.systemDefault()
    val firstOfMonth = visibleMonth.atDay(1)
    val daysInMonth = visibleMonth.lengthOfMonth()
    val firstDayOffset = firstOfMonth.dayOfWeek.value - 1
    val totalCells = ((firstDayOffset + daysInMonth + 6) / 7) * 7
    val headerDays = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")

    Column(modifier = modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth()) {
            headerDays.forEach { label ->
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .weight(1f)
                        .padding(bottom = 6.dp)
                )
            }
        }

        var cellIndex = 0
        while (cellIndex < totalCells) {
            Row(modifier = Modifier.fillMaxWidth()) {
                repeat(7) { column ->
                    val dayNumber = cellIndex - firstDayOffset + 1
                    val isInMonth = dayNumber in 1..daysInMonth
                    val date = if (isInMonth) visibleMonth.atDay(dayNumber) else null
                    val hasDeadline = date != null && dueDates.containsKey(date)
                    val isToday = date == today

                    CalendarDayCell(
                        dayNumber = if (isInMonth) dayNumber else null,
                        isToday = isToday,
                        hasDeadline = hasDeadline,
                        onClick = {
                            if (date != null) {
                                val millis = date.atStartOfDay(zone).toInstant().toEpochMilli()
                                onDateSelected(millis)
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                    cellIndex += 1
                }
            }
        }
    }
}

@Composable
private fun CalendarDayCell(
    dayNumber: Int?,
    isToday: Boolean,
    hasDeadline: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val highlightColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
    val borderColor = MaterialTheme.colorScheme.primary

    Box(
        modifier = modifier
            .aspectRatio(1f)
            .padding(2.dp)
            .background(
                color = if (isToday) highlightColor else MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(8.dp)
            )
            .clickable(enabled = dayNumber != null, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        if (dayNumber != null) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = dayNumber.toString(),
                    style = MaterialTheme.typography.bodySmall,
                    color = if (isToday) borderColor else MaterialTheme.colorScheme.onSurface
                )
                if (hasDeadline) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .background(
                                color = MaterialTheme.colorScheme.tertiary,
                                shape = CircleShape
                            )
                    )
                }
            }
        }
    }
}
