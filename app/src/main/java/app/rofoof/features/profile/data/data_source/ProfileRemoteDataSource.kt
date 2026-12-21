package app.rofoof.features.profile.data.data_source

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.profile.data.request.UpdateProfileRequestDto
import app.rofoof.features.profile.data.response.UpdateProfileResponseDto


interface ProfileRemoteDataSource {

    suspend fun updateProfile(token: String, model: UpdateProfileRequestDto): ResponseDto<UpdateProfileResponseDto>






}