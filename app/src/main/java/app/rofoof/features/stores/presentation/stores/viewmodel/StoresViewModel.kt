
package app.rofoof.features.stores.presentation.stores.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.common.DataState
import app.rofoof.features.categories.domain.model.Category
import app.rofoof.features.stores.data.request.AddFavoriteRequestDto
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.model.Stores
import app.rofoof.features.stores.domain.model.StoresFilter
import app.rofoof.features.stores.domain.usecase.AddFavoriteUseCase
import app.rofoof.features.stores.domain.usecase.GetStoresUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StoresViewModel @Inject constructor(
    private val getStoresUseCase: GetStoresUseCase ,
    private val addFavoriteUseCase: AddFavoriteUseCase
) : ViewModel() {

    var formState by mutableStateOf(StoresState())

    private val _getStoresState = mutableStateOf<DataState<Stores>>(DataState.Init)
    val getStoresState: State<DataState<Stores>> = _getStoresState

    private val _addFavoriteState = mutableStateOf<DataState<Unit>>(DataState.Init)
    val addFavoriteState: State<DataState<Unit>> = _addFavoriteState

    private var originalStores: List<Store> = emptyList()

    init {
        onEvent(StoresEvent.GetStores)
    }

    fun onEvent(event: StoresEvent) {
        when (event) {

            is StoresEvent.ChangeFilter -> {
                formState = formState.copy(
                    selectedFilter = event.filter,
                    filters = formState.filters.map { filter ->
                        filter.copy(
                            isSelected = filter.id == event.filter.id
                        )
                    }
                )
                filterStores()
            }

            is StoresEvent.GetStores -> {
                viewModelScope.launch {
                    getStores()
                }
            }

            is StoresEvent.AddFavorite -> {
                viewModelScope.launch {
                    addFavorite(event.storeId)
                }
            }
        }
    }

    private suspend fun getStores() {
        getStoresUseCase.execute(StoresFilter()).collect { result ->
            _getStoresState.value = result

            if (result is DataState.Success) {
                originalStores = result.data.results
                filterStores()
            }
        }
    }

    private suspend fun addFavorite(storeId: Int) {
        addFavoriteUseCase.execute(AddFavoriteRequestDto(storeId)).collect { result ->

            _addFavoriteState.value = result

            if (result is DataState.Success) {

                originalStores = originalStores.map { store ->
                    if (store.id == storeId) {
                        store.copy(
                            isFavorited = store.isFavorited != true
                        )
                    } else {
                        store
                    }
                }

                filterStores()
            }
        }
    }

    private fun filterStores() {
        val selectedFilter = formState.selectedFilter

        val filteredStores = originalStores.filter { store ->
            when {
                selectedFilter.isFavorite == true ->
                    store.isFavorited == true

                selectedFilter.isTrending == true ->
                    store.isTrending == true

                selectedFilter.isRecommended == true ->
                    store.isRecommended == true

                selectedFilter.isRecentlyAdded == true ->
                    store.isRecentlyAdded == true

                selectedFilter.isTopRated == true ->
                    store.isTop == true

                selectedFilter.isOffers == true ->
                    store.hasDeals == true

                else -> true
            }
        }

        val currentState = _getStoresState.value

        if (currentState is DataState.Success) {
            _getStoresState.value = DataState.Success(
                currentState.data.copy(
                    results = filteredStores
                )
            )
        }
    }
}

sealed class StoresEvent {

    data class ChangeFilter(val filter: Category) : StoresEvent()
    data class AddFavorite(val storeId: Int) : StoresEvent()
    object GetStores : StoresEvent()
}

data class StoresState(
    val filters: List<Category> = listOf(
        Category(id = 7, name = "Favourites", nameAr = "المفضلة", isSelected = false, isFavorite = true),
        Category(id = 1, name = "All", nameAr = "الكل", isSelected = true),
        Category(id = 2, name = "Trending", nameAr = "الأكثر رواجًا", isSelected = false, isTrending = true),
        Category(id = 3, name = "Recommended", nameAr = "موصى به", isSelected = false, isRecommended = true),
        Category(id = 4, name = "Recently Added", nameAr = "أُضيف حديثًا", isSelected = false, isRecentlyAdded = true),
        Category(id = 5, name = "Top Rated", nameAr = "الأعلى تقييمًا", isSelected = false, isTopRated = true),
        Category(id = 6, name = "Offers", nameAr = "العروض", isSelected = false, isOffers = true)
    ),

    val selectedFilter: Category = filters[1]
)
