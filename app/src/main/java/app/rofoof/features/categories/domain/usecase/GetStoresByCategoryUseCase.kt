package app.rofoof.features.categories.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.categories.domain.repository.CategoryRepository
import app.rofoof.features.stores.domain.model.Stores
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetStoresByCategoryUseCase @Inject constructor(
    private val categoryRepository: CategoryRepository
) : BaseUseCase<String, Flow<DataState<Stores>>> {

    override suspend fun execute(input: String): Flow<DataState<Stores>> {
        return categoryRepository.getStoresWithCategory(input)
    }
}