package app.rofoof.features.stores.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.stores.data.request.AddFavoriteRequestDto
import app.rofoof.features.stores.domain.repository.StoresRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class AddFavoriteUseCase @Inject constructor(
    private val storesRepository: StoresRepository
) : BaseUseCase<AddFavoriteRequestDto, Flow<DataState<Unit>>> {

    override suspend fun execute(input: AddFavoriteRequestDto): Flow<DataState<Unit>> {
        return storesRepository.addFavorite(input)
    }
}