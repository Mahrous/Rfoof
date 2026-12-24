package app.rofoof.features.categories.domain.repository

import app.rofoof.core.common.DataState
import app.rofoof.features.categories.domain.model.Categories
import app.rofoof.features.categories.domain.model.Category
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.model.Stores
import app.rofoof.features.stores.domain.model.StoresFilter
import kotlinx.coroutines.flow.Flow


interface CategoryRepository {

    suspend fun getStoresWithCategory( id: String): Flow<DataState<Stores>>
    suspend fun getCategories(): Flow<DataState<Categories>>

}