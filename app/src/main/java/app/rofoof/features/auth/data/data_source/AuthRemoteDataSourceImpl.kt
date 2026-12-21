package app.rofoof.features.auth.data.data_source



import app.rofoof.api.RfoofApi
import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.auth.data.request.LoginRequestDto
import app.rofoof.features.auth.data.response.LoginResponseDto
import app.rofoof.features.auth.data.response.UserResponseDto
import javax.inject.Inject

class AuthRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : AuthRemoteDataSource {
    override suspend fun login(
        model: LoginRequestDto
    ): ResponseDto<LoginResponseDto> {
        return api.login(model = model)
    }


}