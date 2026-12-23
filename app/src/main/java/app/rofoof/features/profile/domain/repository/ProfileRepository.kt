package app.rofoof.features.profile.domain.repository

import app.rofoof.core.common.DataState
import app.rofoof.features.auth.domain.model.RefreshRequest
import app.rofoof.features.profile.data.response.RecentlyViewResponseDto
import app.rofoof.features.profile.data.response.UnreadNotificationCountResponseDTO
import app.rofoof.features.profile.domain.model.About
import app.rofoof.features.profile.domain.model.RecentlyViews
import app.rofoof.features.profile.domain.model.Support
import app.rofoof.features.profile.domain.model.UpdateProfileRequest
import app.rofoof.features.profile.domain.model.UpdateProfileResponse
import kotlinx.coroutines.flow.Flow

interface ProfileRepository
{
    suspend fun updateProfile(domain: UpdateProfileRequest): Flow<DataState<UpdateProfileResponse>>
    suspend fun aboutApp(): Flow<DataState<About>>
    suspend fun support(): Flow<DataState<Support>>
    suspend fun termsAndConditions(): Flow<DataState<About>>
    suspend fun deleteProfile(): Flow<DataState<Unit>>
    suspend fun logOut(domain: RefreshRequest): Flow<DataState<Unit>>

    suspend fun getUnreadNotifications(domain: Unit): Flow<DataState<UnreadNotificationCountResponseDTO>>
    suspend fun getRecentViewedStores(domain: Unit): Flow<DataState<RecentlyViews>>




}