package app.rofoof.features.profile.domain.repository

import app.rofoof.core.common.DataState
import app.rofoof.features.profile.domain.model.UpdateProfileRequest
import app.rofoof.features.profile.domain.model.UpdateProfileResponse
import kotlinx.coroutines.flow.Flow

interface ProfileRepository
{
    suspend fun updateProfile(domain: UpdateProfileRequest): Flow<DataState<UpdateProfileResponse>>

}