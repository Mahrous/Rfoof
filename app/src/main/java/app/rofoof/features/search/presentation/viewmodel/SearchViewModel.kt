package app.rofoof.features.search.presentation.viewmodel


import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.core.common.DataState
import app.rofoof.features.search.domain.model.Event
import app.rofoof.features.search.domain.model.Product
import app.rofoof.features.search.domain.model.SearchResponse
import app.rofoof.features.search.domain.usecase.SearchUseCase
import app.rofoof.features.stores.domain.model.Store

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchUseCase: SearchUseCase

) : ViewModel() {


    var formState by mutableStateOf(SearchState())

    private val _searchState =
        mutableStateOf<DataState<SearchResponse>>(DataState.Init)
    val searchState: State<DataState<SearchResponse>> =
        _searchState


    fun onEvent(event: SearchEvent) {
        viewModelScope.launch {
            when (event) {


                is SearchEvent.OnQueryChanged -> {
                    formState = formState.copy(searchText = event.searchText)
                    search()
                }

                SearchEvent.OnClearSearch -> {
                    formState = formState.copy(searchText = "")
                    search()
                }

                SearchEvent.Search -> {
                    search()
                }

            }
        }
    }

    private suspend fun search() {
        searchUseCase.execute(formState.searchText).collect {
            _searchState.value = it
            if (it is DataState.Success) {

                formState = formState.copy(
                    stores = it.data.stores,
                    products = it.data.products,
                    events = it.data.events
                )
            }
        }
    }

}

sealed class SearchEvent {

    data class OnQueryChanged(val searchText: String) : SearchEvent()
    object OnClearSearch : SearchEvent()
    object Search : SearchEvent()

}

data class SearchState(
    val searchText: String = "",
    val stores: List<Store> = emptyList(),
    val products: List<Product> = emptyList(),
    val events: List<Event> = emptyList()

    )
