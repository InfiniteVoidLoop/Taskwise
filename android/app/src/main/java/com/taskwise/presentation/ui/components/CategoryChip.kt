package com.taskwise.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.taskwise.domain.model.Category
import com.taskwise.presentation.ui.theme.*

@Composable
fun CategoryChip(
    category: Category,
    modifier: Modifier = Modifier
) {
    val backgroundColor = when (category) {
        Category.WORKING -> CategoryWorking.copy(alpha = 0.1f)
        Category.LEARNING -> CategoryLearning.copy(alpha = 0.1f)
        Category.HEALTH -> CategoryHealth.copy(alpha = 0.1f)
        Category.ENTERTAINING -> CategoryEntertaining.copy(alpha = 0.1f)
        Category.OTHERS -> CategoryOthers.copy(alpha = 0.1f)
    }

    val textColor = when (category) {
        Category.WORKING -> CategoryWorking
        Category.LEARNING -> CategoryLearning
        Category.HEALTH -> CategoryHealth
        Category.ENTERTAINING -> CategoryEntertaining
        Category.OTHERS -> CategoryOthers
    }

    Text(
        text = category.displayName,
        style = MaterialTheme.typography.labelSmall,
        color = textColor,
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    )
}