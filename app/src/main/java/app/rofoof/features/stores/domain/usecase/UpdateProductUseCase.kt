package app.rofoof.features.stores.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.stores.domain.model.AddAndUpdateProductRequest
import app.rofoof.features.stores.domain.repository.StoresRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UpdateProductUseCase @Inject constructor(
    private val storesRepository: StoresRepository
) : BaseUseCase<AddAndUpdateProductRequest, Flow<DataState<Unit>>> {

    override suspend fun execute(input: AddAndUpdateProductRequest): Flow<DataState<Unit>> {
        return storesRepository.updateProduct(input)
    }
}