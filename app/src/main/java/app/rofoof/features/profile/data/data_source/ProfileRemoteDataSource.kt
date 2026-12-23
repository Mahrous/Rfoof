package app.rofoof.features.profile.data.data_source

import app.rofoof.core.generic.dto.ResponseDto
import app.rofoof.features.auth.data.request.RefreshRequestDto
import app.rofoof.features.profile.data.request.UpdateProfileRequestDto
import app.rofoof.features.profile.data.response.AboutResponseDto
import app.rofoof.features.profile.data.response.RecentlyViewResponseDto
import app.rofoof.features.profile.data.response.SupportResponseDto
import app.rofoof.features.profile.data.response.UnreadNotificationCountResponseDTO
import app.rofoof.features.profile.data.response.UpdateProfileResponseDto


interface ProfileRemoteDataSource {

    suspend fun updateProfile(token: String, model: UpdateProfileRequestDto): ResponseDto<UpdateProfileResponseDto>
    suspend fun aboutApp(): ResponseDto<AboutResponseDto>
    suspend fun support(): ResponseDto<SupportResponseDto>
    suspend fun termsAndConditions(): ResponseDto<AboutResponseDto>
    suspend fun deleteProfile(token: String, ): ResponseDto<Unit>
    suspend fun logOut(token: String,model: RefreshRequestDto ): ResponseDto<Unit>

    suspend fun getUnreadNotifications(token:String): ResponseDto<UnreadNotificationCountResponseDTO>
    suspend fun getRecentViewedStores(token:String): ResponseDto<RecentlyViewResponseDto>





}