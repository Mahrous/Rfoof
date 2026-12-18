package app.rofoof.features.home.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UpdateFCMTokenUseCase @Inject constructor(
    private val homeRepository: HomeRepository
) : BaseUseCase<Unit, Flow<DataState<Unit>>> {

    override suspend fun execute(input: Unit): Flow<DataState<Unit>> {
        return homeRepository.updateFCMToken(input)
    }
}