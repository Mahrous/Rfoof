package app.rofoof.api

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.auth.data.request.LoginRequestDto
import app.rofoof.features.auth.data.response.UserResponseDto

import retrofit2.http.*

interface DemoAppApi {

    @POST("auth/jwt/create/")
    suspend fun login(
        @Body model: LoginRequestDto
    ): ResponseDto<UserResponseDto>







}
