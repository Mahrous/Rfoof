package app.rofoof.features.categories.presentation.stores_by_category.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.common.DataState
import app.rofoof.features.categories.domain.model.Category
import app.rofoof.features.categories.domain.usecase.GetStoresByCategoryUseCase
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.model.Stores
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class StoresByCategoryViewModel @Inject constructor(
    private val getStoresByCategoryUseCase: GetStoresByCategoryUseCase
) : ViewModel() {

    var formState by mutableStateOf(GetStoresByCategoryState())
        private set

    private val _getStoresByCategoryState = mutableStateOf<DataState<Stores>>(DataState.Init)
    val getStoresByCategoryState: State<DataState<Stores>> = _getStoresByCategoryState

    private var originalStores: List<Store> = emptyList()


    fun onEvent(event: GetStoresByCategoryEvents) {
        when (event) {
            is GetStoresByCategoryEvents.GetStoresByCategory -> {
                viewModelScope.launch {
                    getStoresByCategory(event.categoryID)
                }
            }

            is GetStoresByCategoryEvents.OnSearchQueryChanged -> {
                formState = formState.copy(searchQuery = event.query)
                filterStores()
            }
            is GetStoresByCategoryEvents.ChangeFilter -> {
                formState = formState.copy(selectedFilter = event.filter)
                filterStores()


            }
        }
    }


    private suspend fun getStoresByCategory(categoryID: String) {
        getStoresByCategoryUseCase.execute(categoryID).collect { result ->
            _getStoresByCategoryState.value = result
            if (result is DataState.Success) {
                if (result.data.results.isNotEmpty() && result.data.results[0].categories.isNotEmpty()) {
                    if (result.data.results[0].categories.isNotEmpty()) {
                        formState = formState.copy(categoryName = result.data.results[0].categories[0].nameEn!!)
                    }
                }
                originalStores = result.data.results
                formState = formState.copy(stores = originalStores)
            }
        }
    }



    private fun filterStores() {
        val selectedFilter = formState.selectedFilter
        val query = formState.searchQuery

        val filtered = originalStores.filter { store ->

            // Search by name
            val matchesQuery = query.isBlank() ||
                    store.name.orEmpty().contains(query, ignoreCase = true) ||
                    store.nameEn.orEmpty().contains(query, ignoreCase = true) ||
                    store.nameAr.orEmpty().contains(query, ignoreCase = true)

            // Filter by selected category
            val matchesFilter = when {
                selectedFilter.id == 0 -> true
                selectedFilter.isTopRated == true -> store.isTop == true
                selectedFilter.isOffers == true -> store.hasDeals == true
                selectedFilter.isTrending == true -> store.isTrending == true
                selectedFilter.isFavorite == true -> store.isFavorited == true
                else -> true
            }

            matchesQuery && matchesFilter
        }

        formState = formState.copy(stores = filtered)
    }

}


data class GetStoresByCategoryState(
    val categoryName: String = "",
    val searchQuery: String = "",
    val stores: List<Store> = emptyList(),
    val categories: List<Category> = listOf(
        Category(id = 4, name = "Favourites", nameAr = "المفضل",isSelected = true , isFavorite = true),
        Category(id = 0, name = "all", nameAr = "الكل",isSelected = true),
        Category(id = 1, name = "Top Rated", nameAr = "الأعلى تقييما", isSelected = false, isTopRated = true),
        Category(id = 2, name = "Offers" , nameAr = "العروض", isSelected = false, isOffers = true),
        Category(id = 3, name = "Trending" , nameAr = "الأكثر تداولاً", isSelected = false, isTrending = true)
    ),
    val selectedFilter: Category = categories.first(),

)

sealed class GetStoresByCategoryEvents {
    data class GetStoresByCategory(val categoryID: String) : GetStoresByCategoryEvents()
    data class OnSearchQueryChanged(val query: String) : GetStoresByCategoryEvents()
    data class ChangeFilter(val filter: Category) : GetStoresByCategoryEvents()

}
