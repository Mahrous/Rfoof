package app.rofoof.features.stores.presentation.add_shop.viewmodel


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.rofoof.features.categories.domain.model.Category

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddShopViewModel @Inject constructor(


    ) : ViewModel() {


    var formState by mutableStateOf(AddShopState())




    fun onEvent(event: AddShopEvent) {
        viewModelScope.launch {
            when (event) {


                is AddShopEvent.ChangeDummy -> {
                    formState = formState.copy(dummy = event.dummy)
                }


            }
        }
    }




}

sealed class AddShopEvent {

    data class ChangeDummy(val dummy: String) : AddShopEvent()

}

data class AddShopState(
    val dummy: String = "Mahrous",
    val categories: List<Category> = listOf(
        Category(id = 1, name = "all" , isSelected = true ),
        Category(id = 2, name = "Trending", isSelected = false , isTrending = true),
        Category(id = 3, name = "Recommended",  isSelected = false , isRecommended = true),
        Category(id = 4, name = "Recently Added", isSelected = false , isRecentlyAdded = true),
        Category(id = 5, name = "Top Rated", isSelected = false , isTopRated = true),
        Category(id = 6, name = "Offers", isSelected = false , isOffers = true)
    ),


    )
