package com.example.shared.ingredients

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SheetValue
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shared.components.AsyncImageWithFallback
import com.example.shared.components.CustomTopBar
import com.example.shared.data.model.ExtendedIngredient
import com.example.shared.data.model.Grocery
import com.example.shared.data.model.RecipeDetails

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IngredientsChecklistScreen(
    modifier: Modifier = Modifier,
    onBack: (Grocery, Int, List<ExtendedIngredient>) -> Unit,
    onDelete: (Grocery) -> Unit,
    selectedGrocery: Grocery
) {
    val snackbarHostState = remember { SnackbarHostState() }
    var snackbarMessage by remember { mutableStateOf<String?>(null) }
    val sheetState = rememberStandardBottomSheetState(
        initialValue = SheetValue.PartiallyExpanded,
        skipHiddenState = true
    )

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            snackbarMessage = null // Reset after showing
        }
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val screenHeight = maxHeight


        var currentCheckedCount by remember { mutableStateOf(selectedGrocery.current) }
        var currentIngredients by remember { mutableStateOf(selectedGrocery.recipeDetails.extendedIngredients) }

        BottomSheetScaffold(
            scaffoldState = rememberBottomSheetScaffoldState(bottomSheetState = sheetState),
            sheetPeekHeight = screenHeight / 2,
            sheetContent = {
                Content(
                    selectedRecipe = selectedGrocery.recipeDetails,
                    onCheckedCountChange = { count ->
                        currentCheckedCount = count
                    },
                    onIngredientsChange = { ingredients ->
                        currentIngredients = ingredients
                    }
                )
            }
        ) { paddingValues ->
            Box(
                modifier = modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                AsyncImageWithFallback(
                    imageUrl = selectedGrocery.recipeDetails.image,
                    contentDescription = selectedGrocery.recipeDetails.title,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                )
                CustomTopBar(
                    onBackPressed = {
                        onBack(selectedGrocery, currentCheckedCount, currentIngredients)
                    },
                    shouldOptionsShow = true,
                    onDeleteClicked = {
                        onDelete(selectedGrocery)
                        snackbarMessage = "Added to grocery list"
                    }
                )
            }
        }
    }
}

@Composable
fun Content(
    modifier: Modifier = Modifier,
    selectedRecipe: RecipeDetails,
    onCheckedCountChange: (Int) -> Unit,
    onIngredientsChange: (List<ExtendedIngredient>) -> Unit
) {
    var servings by remember { mutableStateOf(4) }
    val ingredientsSize = selectedRecipe.extendedIngredients.size
    var checkedState by remember { 
        mutableStateOf(selectedRecipe.extendedIngredients.map { it.checked }) 
    }

    // Initialize checked count when first loaded
    LaunchedEffect(Unit) {
        val initialCheckedCount = selectedRecipe.extendedIngredients.count { it.checked }
        onCheckedCountChange(initialCheckedCount)
    }

    val checkedCount = checkedState.count { it }

    // Update parent when checked count changes
    LaunchedEffect(checkedCount) {
        onCheckedCountChange(checkedCount)
    }

    // Update parent when ingredients change
    LaunchedEffect(checkedState) {
        val updatedIngredients = selectedRecipe.extendedIngredients.mapIndexed { index, ingredient ->
            ingredient.copy(checked = checkedState[index])
        }
        onIngredientsChange(updatedIngredients)
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = selectedRecipe.title,
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "$checkedCount / $ingredientsSize ingredients",
                    color = Color.Gray,
                    fontSize = 16.sp,
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Ingredients",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "$servings Serves",
                        color = Color.Gray,
                        fontSize = 15.sp
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                HorizontalDivider()
            }
        }

        itemsIndexed(selectedRecipe.extendedIngredients) { index, item ->
            val checked = checkedState[index]
            IngredientChecklistRow(
                item = item,
                checked = checked,
                onCheckedChange = {
                    checkedState = checkedState.toMutableList().also { 
                        it[index] = it[index].not()
                        // Update the ingredient's checked property
                        item.checked = it[index]
                    }
                }
            )
        }
    }
}

@Composable
fun IngredientChecklistRow(
    item: ExtendedIngredient,
    checked: Boolean,
    onCheckedChange: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange() }
            .padding(vertical = 8.dp, horizontal = 8.dp)
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = { onCheckedChange() },
            colors = CheckboxDefaults.colors(
                checkedColor = Color(0xFF7CA86E),
                uncheckedColor = Color.LightGray
            )
        )
        Text(
            text = item.name,
            modifier = Modifier.weight(1f),
            style = TextStyle(
                fontSize = 16.sp,
                textDecoration = if (checked) TextDecoration.LineThrough else null
            )
        )
        Text(
            text = item.amount.toString(),
            color = Color.Gray,
            fontSize = 15.sp
        )
    }
}