package app.rofoof.features.stores.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.stores.data.response.ProductsResponseDto
import app.rofoof.features.stores.domain.model.Product
import app.rofoof.features.stores.domain.model.ProductsResponse
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.repository.StoresRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductUseCase @Inject constructor(
    private val storesRepository: StoresRepository
) : BaseUseCase<String, Flow<DataState<Product>>> {

    override suspend fun execute(input: String): Flow<DataState<Product>> {
        return storesRepository.getProduct(input)
    }
}