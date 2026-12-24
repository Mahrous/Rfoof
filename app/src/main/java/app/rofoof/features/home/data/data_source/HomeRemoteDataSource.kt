package app.rofoof.features.home.data.data_source

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.home.data.request.UpdateFCMTokenRequestDto
import app.rofoof.features.home.data.response.HomeSectionDto

interface HomeRemoteDataSource {
    suspend fun getHome(token: String): ResponseDto<List<HomeSectionDto>>


}