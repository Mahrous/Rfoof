package app.rofoof.features.stores.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.repository.StoresRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetRegisteredStoresUseCase @Inject constructor(
    private val storesRepository: StoresRepository
) : BaseUseCase<Unit, Flow<DataState<List<Store>>>> {

    override suspend fun execute(input: Unit): Flow<DataState<List<Store>>> {
        return storesRepository.getRegisteredStores()
    }
}