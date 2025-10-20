package com.example.shared.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shared.util.formatRecipeSummary
import com.example.shared.components.ButtonGroup
import com.example.shared.data.database.entities.FavoritesEntity
import com.example.shared.data.database.entities.GroceryEntity
import com.example.shared.data.model.Grocery
import com.example.shared.data.model.RecipeDetails
import com.example.shared.recipes.RecipesViewModel
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalMaterial3Api::class, ExperimentalTime::class)
@Composable
fun DetailsPage(
    modifier: Modifier = Modifier,
    selectedRecipe: RecipeDetails,
    viewModel: RecipesViewModel,
    onNavigateToSource: (String) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    var snackbarMessage by remember { mutableStateOf<String?>(null) }
    var isFavorite by remember { mutableStateOf(false) }

    LaunchedEffect(selectedRecipe.recipeId) {
        isFavorite = viewModel.isFavorite(selectedRecipe.recipeId)
    }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            snackbarMessage = null // Reset after showing
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        LazyColumn(
            modifier = modifier
                .fillMaxWidth()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            item { DetailsHeader(selectedRecipe = selectedRecipe) }

            item {
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "Summary",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(modifier = Modifier.height(16.dp))
                ListItem(
                    headlineContent = {},
                    supportingContent = {
                        Text(text = selectedRecipe.summary.formatRecipeSummary())
                    }
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                ButtonGroup(
                    modifier = Modifier.fillMaxWidth(),
                    buttonLabelTwo = "Cook Dish",
                    onFavoriteToggle = {
                        isFavorite = !isFavorite
                        if (isFavorite) {
                            val entity = FavoritesEntity(id = 0, result = selectedRecipe)
                            viewModel.insertFavoriteRecipe(entity)
                            snackbarMessage = "Added to favorites"
                        } else {
                            viewModel.deleteFavoriteRecipe(selectedRecipe.recipeId)
                            snackbarMessage = "Removed from favorites"
                        }
                    },
                    buttonActionTwo = {
                        onNavigateToSource(selectedRecipe.sourceUrl)
                    },
                    shouldTrailingIconTwoShow = true,
                    isFavorite = isFavorite
                )
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row {
                        Text(
                            text = "Ingredients",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "${selectedRecipe.servings} serves",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Light,
                            modifier = Modifier.align(Alignment.CenterVertically)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            items(selectedRecipe.extendedIngredients) { ingredient ->
                Ingredients(ingredient = ingredient)
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedButton(
                    onClick = {
                        val groceryEntity = GroceryEntity(
                            id = 0,
                            result = Grocery(
                                recipeDetails = selectedRecipe,
                                current = 0,
                                total = selectedRecipe.extendedIngredients.size,
                                date = Clock.System.now()
                                    .toLocalDateTime(TimeZone.currentSystemDefault())
                                    .date.toString()
                            )
                        )
                        viewModel.insertGroceryItem(groceryEntity)
                        snackbarMessage = "Added to grocery list"
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Add to Shopping List",
                        fontWeight = FontWeight.SemiBold,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun showSnack(snackbarHostState: SnackbarHostState, message: String) {
    LaunchedEffect(message) {
        snackbarHostState.showSnackbar(
            message = message,
            duration = SnackbarDuration.Short
        )
    }
}

@Composable
fun NutritionInfoItem(label: String, value: String, progress: Float) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(80.dp)
    ) {
        CircularProgressIndicator(
            progress = { progress },
            modifier = Modifier.size(70.dp),
            color = Color(0xFF7CA86E),
            strokeWidth = 2.dp,
            trackColor = ProgressIndicatorDefaults.circularIndeterminateTrackColor,
        )
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = value, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = label, fontSize = 12.sp, color = Color.Gray)
        }
    }
}
