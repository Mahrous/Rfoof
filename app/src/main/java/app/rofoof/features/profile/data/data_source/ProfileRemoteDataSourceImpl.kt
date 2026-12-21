package app.rofoof.features.profile.data.data_source



import app.rofoof.api.RfoofApi
import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.profile.data.request.UpdateProfileRequestDto
import app.rofoof.features.profile.data.response.UpdateProfileResponseDto
import javax.inject.Inject

class ProfileRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : ProfileRemoteDataSource {

    override suspend fun updateProfile(
        token: String,
        model: UpdateProfileRequestDto
    ): ResponseDto<UpdateProfileResponseDto> {
        return api.updateProfile(token,model)
    }
}