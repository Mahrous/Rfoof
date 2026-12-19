package app.rofoof.features.home.data.data_source



import app.rofoof.api.RfoofApi
import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.home.data.request.UpdateFCMTokenRequestDto
import javax.inject.Inject

class HomeRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : HomeRemoteDataSource {
    override suspend fun updateFCMToken(token:String,model: UpdateFCMTokenRequestDto): ResponseDto<Unit> {
        return ResponseDto<Unit>()
    }


}