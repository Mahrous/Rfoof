package app.rofoof.features.auth.data.data_source

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.auth.data.request.LoginRequestDto
import app.rofoof.features.auth.data.response.LoginResponseDto
import app.rofoof.features.auth.data.response.UserResponseDto

interface AuthRemoteDataSource {
    suspend fun login(model: LoginRequestDto): ResponseDto<LoginResponseDto>






}