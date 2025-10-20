package com.example.shared.details

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetValue
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.material3.rememberStandardBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.shared.components.AsyncImageWithFallback
import com.example.shared.components.CustomTopBar
import com.example.shared.data.model.RecipeDetails
import com.example.shared.recipes.RecipesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(
    modifier: Modifier = Modifier,
    selectedRecipe: RecipeDetails,
    viewModel: RecipesViewModel,
    onNavigateToSource: (String) -> Unit,
    onBackPressed: () -> Unit
) {
    val sheetState = rememberStandardBottomSheetState(
        initialValue = SheetValue.PartiallyExpanded,
        skipHiddenState = true
    )

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val screenHeight = maxHeight

        BottomSheetScaffold(
            scaffoldState = rememberBottomSheetScaffoldState(bottomSheetState = sheetState),
            sheetPeekHeight = screenHeight / 2,
            sheetContent = {
                DetailsPage(
                    selectedRecipe = selectedRecipe,
                    viewModel = viewModel,
                    onNavigateToSource = { onNavigateToSource(selectedRecipe.sourceUrl) }
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                AsyncImageWithFallback(
                    imageUrl = selectedRecipe.image,
                    contentDescription = "food image",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                )

                CustomTopBar(onBackPressed = onBackPressed)
            }
        }
    }
}