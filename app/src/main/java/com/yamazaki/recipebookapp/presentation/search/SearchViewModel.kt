@file:OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)

package com.yamazaki.recipebookapp.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yamazaki.recipebookapp.domain.entity.Category
import com.yamazaki.recipebookapp.domain.entity.Recipe
import com.yamazaki.recipebookapp.domain.entity.RecipePreview
import com.yamazaki.recipebookapp.domain.usecase.remote.GetCategoriesUseCase
import com.yamazaki.recipebookapp.domain.usecase.remote.GetRandomRecipeUseCase
import com.yamazaki.recipebookapp.domain.usecase.remote.GetRecipesByCategoryUseCase
import com.yamazaki.recipebookapp.domain.usecase.remote.SearchRecipesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getRandomRecipeUseCase: GetRandomRecipeUseCase,
    private val getRecipesByCategoryUseCase: GetRecipesByCategoryUseCase,
    private val searchRecipesUseCase: SearchRecipesUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow<SearchState>(SearchState.Initial)
    val state = _state.asStateFlow()

    init {
        loadInitialData()
        observeSearchQuery()
    }

    fun processCommand(command: SearchCommand) {
        when (command) {
            SearchCommand.ClearSearch -> {
                clearSearch()
            }

            is SearchCommand.InputSearchQuery -> {
                inputSearchQuery(command.query)
            }

            SearchCommand.RefreshRandomRecipe -> {
                loadRandomRecipe()
            }

            is SearchCommand.SelectCategory -> {
                handleCategorySelection(command.category)
            }
        }
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            _state.update { SearchState.Loading }

            val categoriesDeferred = async { getCategoriesUseCase() }
            val randomDeferred = async { getRandomRecipeUseCase() }

            val categories = categoriesDeferred.await()
            val randomRecipe = randomDeferred.await()

            _state.update {
                SearchState.Content(
                    categories = categories,
                    randomRecipe = randomRecipe
                )
            }

        }
    }

    private fun inputSearchQuery(query: String) {
        _state.update { current ->
            if (current is SearchState.Content) {
                current.copy(
                    searchQuery = query,
                    selectedCategory = null,
                    categoryRecipes = emptyList()
                )
            } else current
        }

    }

    private fun observeSearchQuery() {
        state
            .filterIsInstance<SearchState.Content>()
            .map { it.searchQuery.trim().lowercase() }
            .debounce(SEARCH_DEBOUNCE_MS)
            .distinctUntilChanged()
            .mapLatest { query ->
                if (query.isBlank()) {
                    _state.update { current ->
                        if (current is SearchState.Content) {
                            current.copy(
                                searchResults = emptyList(),
                                isSearching = false
                            )
                        } else current
                    }
                } else {
                    performSearch(query)
                }
            }
            .launchIn(viewModelScope)
    }

    private suspend fun performSearch(query: String) {
        _state.update { currentState ->
            if (currentState is SearchState.Content) {
                currentState.copy(isSearching = true)
            } else {
                currentState
            }
        }

        val results = searchRecipesUseCase(query)
        _state.update { currentState ->
            if (currentState is SearchState.Content) {
                currentState.copy(
                    searchResults = results,
                    isSearching = false
                )
            } else {
                currentState
            }
        }

    }

    private fun loadRandomRecipe() {
        viewModelScope.launch {

            val recipe = getRandomRecipeUseCase()
            _state.update { currentState ->
                if (currentState is SearchState.Content) {
                    currentState.copy(randomRecipe = recipe)
                } else {
                    currentState
                }
            }

        }
    }

    private fun clearSearch() {
        _state.update { currentState ->
            if (currentState is SearchState.Content) {
                currentState.copy(
                    searchQuery = "",
                    searchResults = emptyList(),
                    isSearching = false,
                    selectedCategory = null,
                    categoryRecipes = emptyList()
                )
            } else {
                currentState
            }
        }
    }

    private fun handleCategorySelection(category: String) {
        val currentState = _state.value
        if (currentState !is SearchState.Content) return

        if (currentState.selectedCategory == category) {
            _state.update { previousState ->
                if (previousState is SearchState.Content) {
                    previousState.copy(
                        selectedCategory = null,
                        categoryRecipes = emptyList()
                    )
                } else {
                    previousState
                }
            }
            return
        }

        _state.update { previousState ->
            if (previousState is SearchState.Content) {
                previousState.copy(
                    searchQuery = "",
                    searchResults = emptyList(),
                    selectedCategory = category,
                    isCategoryLoading = true
                )
            } else previousState
        }

        viewModelScope.launch {
            val recipes = getRecipesByCategoryUseCase(category)
            _state.update { previousState ->
                if (previousState is SearchState.Content) {
                    previousState.copy(
                        categoryRecipes = recipes,
                        isCategoryLoading = false
                    )
                } else previousState
            }
        }
    }

    companion object {
        private const val SEARCH_DEBOUNCE_MS = 500L
    }

}

sealed interface SearchCommand {
    data class InputSearchQuery(val query: String) : SearchCommand
    data object ClearSearch : SearchCommand
    data object RefreshRandomRecipe : SearchCommand
    data class SelectCategory(val category: String) : SearchCommand
}

sealed interface SearchState {
    data object Initial : SearchState
    data object Loading : SearchState
    data class Content(
        val searchQuery: String = "",                            // 1. Текст, который ввёл пользователь в поиске
        val searchResults: List<RecipePreview> = emptyList(),    // 2. Результаты поиска по этому тексту
        val isSearching: Boolean = false,                        // 3. Флаг "поиск выполняется", чтобы показывать индикатор загрузки
        val randomRecipe: Recipe? = null,                        // 4. Случайный рецепт (Рецепт дня) на главном экране
        val categories: List<Category> = emptyList(),            // 5. Список всех категорий рецептов
        val selectedCategory: String? = null,                    // 6. Какая категория выбрана сейчас (для фильтрации)
        val categoryRecipes: List<RecipePreview> = emptyList(),  // 7. Список рецептов выбранной категории
        val isCategoryLoading: Boolean = false,                  // 8. Флаг "категория загружается", чтобы показать прогресс
    ) : SearchState {
        val isClearButtonVisible: Boolean
            get() = searchQuery.isNotBlank()

        val shouldShowSearchResults: Boolean
            get() = searchQuery.isNotBlank()

        val shouldShowCategoryResults: Boolean
            get() = selectedCategory != null

    }
}