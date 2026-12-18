package app.rofoof.features.home.data.data_source

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.home.data.request.UpdateFCMTokenRequestDto

interface HomeRemoteDataSource {
    suspend fun updateFCMToken(token:String,model: UpdateFCMTokenRequestDto): ResponseDto<Unit>






}