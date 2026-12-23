package app.rofoof.features.stores.presentation.stores.viewmodel


import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.common.DataState

import app.rofoof.features.stores.domain.model.Category
import app.rofoof.features.stores.domain.model.Stores
import app.rofoof.features.stores.domain.model.StoresFilter
import app.rofoof.features.stores.domain.usecase.GetStoresUseCase

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.Boolean

@HiltViewModel
class CategoriesViewModel @Inject constructor(
    private val getStoresUseCase: GetStoresUseCase,


    ) : ViewModel() {


    var formState by mutableStateOf(StoresState())
    private val _getStoresState = mutableStateOf<DataState<Stores>>(DataState.Init)
    val getStoresState: State<DataState<Stores>> = _getStoresState


    init {
        onEvent(StoresEvent.GetStores)
    }

    fun onEvent(event: StoresEvent) {
        viewModelScope.launch {
            when (event) {


                is StoresEvent.ChangeFilter -> {
                    formState = formState.copy(selectedFilter = event.filter)
                    getStores()
                }

                is StoresEvent.GetStores -> {
                    getStores()
                }
            }
        }
    }

    private suspend fun getStores() {

        getStoresUseCase.execute(
            if (formState.selectedFilter.id == 1) {
                StoresFilter(
                    isTop = null,
                    isRecommended = null,
                    isRecentlyAdded = null,
                    isTrending = null,
                    isOffers = null,
                    hasDeals = null,
                )
            } else {
                StoresFilter(
                    isTop = formState.selectedFilter.isTopRated,
                    isRecommended = formState.selectedFilter.isRecommended,
                    isRecentlyAdded = formState.selectedFilter.isRecentlyAdded,
                    isTrending = formState.selectedFilter.isTrending,
                    isOffers = formState.selectedFilter.isOffers,
                    hasDeals = formState.selectedFilter.isOffers,
                )
            }
        ).collect {
            _getStoresState.value = it
        }
    }


}

sealed class StoresEvent {

    data class ChangeFilter(val filter: Category) : StoresEvent()
    object GetStores : StoresEvent()
}

data class StoresState(
    val dummy: String = "Mahrous",
    val filters: List<Category> = listOf(
        Category(id = 1, name = "all", isSelected = true),
        Category(id = 2, name = "Trending", isSelected = false, isTrending = true),
        Category(id = 3, name = "Recommended", isSelected = false, isRecommended = true),
        Category(id = 4, name = "Recently Added", isSelected = false, isRecentlyAdded = true),
        Category(id = 5, name = "Top Rated", isSelected = false, isTopRated = true),
        Category(id = 6, name = "Offers", isSelected = false, isOffers = true)
    ),

    val selectedFilter: Category = filters.first(),
)
