package app.rofoof.features.stores.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.stores.domain.model.AddAndUpdateStoreRequest
import app.rofoof.features.stores.domain.repository.StoresRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UpdateStoresUseCase @Inject constructor(
    private val storesRepository: StoresRepository
) : BaseUseCase<AddAndUpdateStoreRequest, Flow<DataState<Unit>>> {

    override suspend fun execute(input: AddAndUpdateStoreRequest): Flow<DataState<Unit>> {
        return storesRepository.updateStore(input)
    }
}