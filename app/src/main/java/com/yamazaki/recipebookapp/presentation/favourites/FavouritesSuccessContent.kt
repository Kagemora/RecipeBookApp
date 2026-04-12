package com.yamazaki.recipebookapp.presentation.favourites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.yamazaki.recipebookapp.domain.entity.RecipePreview
import com.yamazaki.recipebookapp.presentation.search.SearchRecipePreviewCard

@Composable
fun FavouritesSuccessContent(
    paddingValues: PaddingValues,
    recipes: List<RecipePreview>,
    onRecipeClick: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        items(
            items = recipes,
            key = { it.id }
        ) { recipe ->
            SearchRecipePreviewCard(
                recipe = recipe,
                onClick = { onRecipeClick(recipe.id) }
            )
        }
    }
}