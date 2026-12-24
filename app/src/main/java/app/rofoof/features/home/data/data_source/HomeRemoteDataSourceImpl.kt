package app.rofoof.features.home.data.data_source



import app.rofoof.api.RfoofApi
import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.home.data.request.UpdateFCMTokenRequestDto
import app.rofoof.features.home.data.response.HomeSectionDto
import javax.inject.Inject

class HomeRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : HomeRemoteDataSource {
    override suspend fun getHome(token: String): ResponseDto<List<HomeSectionDto>> {
        return api.getHome(token)
    }


}