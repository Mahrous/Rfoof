package app.rofoof.features.profile.domain.usecase


import app.rofoof.core.common.DataState
import app.rofoof.core.generic.usecase.BaseUseCase
import app.rofoof.features.profile.domain.model.RecentlyViews
import app.rofoof.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetRecentlyViewedUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) : BaseUseCase<Unit, Flow<DataState<RecentlyViews>>> {

    override suspend fun execute(input: Unit): Flow<DataState<RecentlyViews>> {
        return profileRepository.getRecentViewedStores(input)
    }
}