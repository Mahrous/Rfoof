package app.rofoof.features.profile.data.data_source


import app.rofoof.api.RfoofApi
import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.auth.data.request.RefreshRequestDto
import app.rofoof.features.profile.data.request.UpdateProfileRequestDto
import app.rofoof.features.profile.data.response.AboutResponseDto
import app.rofoof.features.profile.data.response.RecentlyViewResponseDto
import app.rofoof.features.profile.data.response.SupportResponseDto
import app.rofoof.features.profile.data.response.UnreadNotificationCountResponseDTO
import app.rofoof.features.profile.data.response.UpdateProfileResponseDto
import javax.inject.Inject

class ProfileRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : ProfileRemoteDataSource {

    override suspend fun updateProfile(
        token: String,
        model: UpdateProfileRequestDto
    ): ResponseDto<UpdateProfileResponseDto> {
        return api.updateProfile(token, model)
    }

    override suspend fun aboutApp(): ResponseDto<AboutResponseDto> {
        return api.aboutApp()
    }

    override suspend fun support(): ResponseDto<SupportResponseDto> {
        return api.support()
    }

    override suspend fun termsAndConditions(): ResponseDto<AboutResponseDto> {
        return api.termsAndConditions()
    }

    override suspend fun deleteProfile(token: String): ResponseDto<Unit> {
        return api.deleteProfile(token)
    }

    override suspend fun logOut(
        token: String,
        model: RefreshRequestDto
    ): ResponseDto<Unit> {
        return api.logOut(token, model)
    }

    override suspend fun getUnreadNotifications(token: String): ResponseDto<UnreadNotificationCountResponseDTO> {
        return api.getUnreadNotifications(token)
    }

    override suspend fun getRecentViewedStores(token: String): ResponseDto<RecentlyViewResponseDto> {
        return api.getRecentViewedStores(token)
    }


}