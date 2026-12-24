package app.rofoof.features.home.domain.usecase

import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.home.domain.model.HomeSection
import app.rofoof.features.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetHomeUseCase @Inject constructor(
    private val homeRepository: HomeRepository
) : BaseUseCase<Unit, Flow<DataState<List<HomeSection>>>> {

    override suspend fun execute(input: Unit): Flow<DataState<List<HomeSection>>> {
        return homeRepository.getHome(input)
    }
}