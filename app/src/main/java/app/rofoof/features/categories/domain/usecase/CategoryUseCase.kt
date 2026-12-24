package app.rofoof.features.categories.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.categories.domain.model.Categories
import app.rofoof.features.categories.domain.model.Category
import app.rofoof.features.categories.domain.repository.CategoryRepository
import app.rofoof.features.stores.domain.model.Stores
import app.rofoof.features.stores.domain.repository.StoresRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoryUseCase @Inject constructor(
    private val categoryRepository: CategoryRepository
) : BaseUseCase<Unit, Flow<DataState<Categories>>> {

    override suspend fun execute(input: Unit): Flow<DataState<Categories>> {
        return categoryRepository.getCategories()
    }
}