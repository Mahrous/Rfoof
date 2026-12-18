package app.rofoof.features.auth.data.data_source



import app.rofoof.api.DemoAppApi
import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.auth.data.request.LoginRequestDto
import app.rofoof.features.auth.data.response.UserResponseDto
import javax.inject.Inject

class AuthRemoteDataSourceImpl @Inject constructor(
    private val api: DemoAppApi
) : AuthRemoteDataSource {
    override suspend fun login(
        model: LoginRequestDto
    ): ResponseDto<UserResponseDto> {
        return api.login(model = model)
    }


}