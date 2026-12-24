package app.rofoof.features.categories.presentation.category.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.common.DataState
import app.rofoof.features.categories.domain.model.Categories
import app.rofoof.features.categories.domain.model.Category
import app.rofoof.features.categories.domain.usecase.CategoryUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val categoryUseCase: CategoryUseCase
) : ViewModel() {

    var formState by mutableStateOf(CategoryState())
        private set

    private val _categoryState =
        mutableStateOf<DataState<Categories>>(DataState.Init)

    val categoryState: State<DataState<Categories>> = _categoryState

    private var originalCategories: List<Category> = emptyList()

    init {
        onEvent(CategoryEvent.GetCategories)
    }

    fun onEvent(event: CategoryEvent) {
        when (event) {
            is CategoryEvent.GetCategories -> {
                viewModelScope.launch {
                    getCategories()
                }
            }

            is CategoryEvent.OnSearchQueryChanged -> {
                formState = formState.copy(searchQuery = event.query)
                filterCategories(event.query)
            }
        }
    }

    private suspend fun getCategories() {
        categoryUseCase.execute(Unit).collect { result ->

            _categoryState.value = result

            if (result is DataState.Success) {
                originalCategories = result.data.results
                filterCategories(formState.searchQuery)
            }
        }
    }

    private fun filterCategories(query: String) {
        val filtered = if (query.isBlank()) {
            originalCategories
        } else {
            originalCategories.filter { category ->
                category.name.contains(query, ignoreCase = true) ||
                        category.nameEn.orEmpty().contains(query, ignoreCase = true) ||
                        category.nameAr.orEmpty().contains(query, ignoreCase = true)
            }
        }

        formState = formState.copy(categories = filtered)
    }
}



data class CategoryState(
    val searchQuery: String = "",
    val categories: List<Category> = emptyList()
)

sealed class CategoryEvent {
    object GetCategories : CategoryEvent()
    data class OnSearchQueryChanged(val query: String) : CategoryEvent()

}


