package com.example.shared.details

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.shared.components.AsyncImageWithFallback
import com.example.shared.data.model.ExtendedIngredient

@Composable
fun Ingredients(
    ingredient: ExtendedIngredient,
    modifier: Modifier = Modifier,
    servings: Int = 1
) {
    ListItem(
        headlineContent = {
            Text(text = ingredient.name)
        },
        leadingContent = {
            AsyncImageWithFallback(
                imageUrl = "https://img.spoonacular.com/ingredients_100x100/${ingredient.image}",
                contentDescription = ingredient.name,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
            )
        },
        trailingContent = {
            Text(
                text = ingredient.amount.toString() + " " + ingredient.unit,
                fontWeight = FontWeight.Light,
            )
        },
        modifier = modifier
    )
}

//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//fun IngredientsPreview() {
//
//    Ingredients(
//        ingredient = sampleIngredient.first()
//    )
//}
