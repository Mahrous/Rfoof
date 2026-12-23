package app.rofoof.features.stores.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.stores.domain.model.Stores
import app.rofoof.features.stores.domain.model.StoresFilter
import app.rofoof.features.stores.domain.repository.StoresRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetStoresUseCase @Inject constructor(
    private val storesRepository: StoresRepository
) : BaseUseCase<StoresFilter, Flow<DataState<Stores>>> {

    override suspend fun execute(input: StoresFilter): Flow<DataState<Stores>> {
        return storesRepository.getStores(input)
    }
}