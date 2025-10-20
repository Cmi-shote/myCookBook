package com.example.shared.grocery

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.shared.components.AsyncImageWithFallback
import com.example.shared.data.model.Grocery
import com.example.shared.recipes.RecipesViewModel
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import kotlinx.datetime.plus
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
@Composable
fun GroceryScreen(
    modifier: Modifier = Modifier,
    onItemClicked: (Grocery) -> Unit,
    viewModel: RecipesViewModel,
) {
    val today = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()).date
    val weekDays = remember { getCurrentWeek(today) }
    var selectedDay by remember { mutableStateOf(today) }

    val groceryList by viewModel.groceryList.collectAsStateWithLifecycle()
    val filteredGroceryList = groceryList.filter { it.result.date == selectedDay.toString() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Grocery",
            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
        )
        Spacer(modifier = Modifier.height(16.dp))
        GroceryCalendarRow(
            weekDays = weekDays,
            selectedDay = selectedDay,
            onDaySelected = { selectedDay = it }
        )
        Spacer(modifier = Modifier.height(16.dp))
        if (filteredGroceryList.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No grocery list for ${selectedDay.month.name.lowercase().replaceFirstChar { it.uppercase() }} ${selectedDay.dayOfMonth}",
                    color = Color.LightGray,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredGroceryList) { grocery ->
                    GroceryItemCard(
                        grocery = grocery.result,
                        onItemClicked = { onItemClicked(grocery.result) }
                    )
                }
            }
        }
    }
}

@Composable
fun GroceryCalendarRow(
    weekDays: List<LocalDate>,
    selectedDay: LocalDate,
    onDaySelected: (LocalDate) -> Unit
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(weekDays) { day ->
            val isSelected = day == selectedDay
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (isSelected) Color(0xFFE6F4EA) else Color.Transparent)
                    .clickable { onDaySelected(day) }
                    .padding(vertical = 8.dp, horizontal = 12.dp)
            ) {
                Text(
                    text = day.dayOfWeek.name.take(3),
                    color = if (isSelected) Color(0xFF7CA86E) else Color.Gray,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = day.day.toString(),
                    color = if (isSelected) Color(0xFF7CA86E) else Color.Gray,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Composable
fun GroceryItemCard(
    grocery: Grocery,
    onItemClicked: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp)
            .clickable(onClick = onItemClicked),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp)
        ) {
            AsyncImageWithFallback(
                imageUrl = grocery.recipeDetails.image,
                contentDescription = grocery.recipeDetails.title,
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = grocery.recipeDetails.title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = "${grocery.current} / ${grocery.total} ingredients",
                    fontSize = 13.sp,
                    color = Color.Gray
                )
            }
            if (grocery.current == grocery.total) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Complete",
                    tint = Color(0xFF7CA86E),
                    modifier = Modifier.padding(end = 8.dp)
                )
            }
        }
    }
}

private fun getCurrentWeek(today: LocalDate): List<LocalDate> {
    val startOfWeek = today.minus(today.dayOfWeek.ordinal, DateTimeUnit.DAY)
    return (0..6).map { startOfWeek.plus(it, DateTimeUnit.DAY) }
}
