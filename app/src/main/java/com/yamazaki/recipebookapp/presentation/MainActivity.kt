package com.yamazaki.recipebookapp.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.yamazaki.recipebookapp.presentation.search.SearchScreen1
import com.yamazaki.recipebookapp.presentation.ui.theme.RecipeBookAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecipeBookAppTheme {
                SearchScreen1(
                    onNavigateToSettings = {

                    },
                    onNavigateToRecipeDetail = {

                    }
                )
            }
        }
    }
}