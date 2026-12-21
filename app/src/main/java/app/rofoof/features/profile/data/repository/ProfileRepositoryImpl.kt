package app.rofoof.features.profile.data.repository

import android.util.Log
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.Constants
import app.rofoof.core.common.DataState
import app.rofoof.core.network.CheckInternet
import app.rofoof.core.network.ConstantsErrorHandler
import app.rofoof.core.network.handleError
import app.rofoof.features.auth.data.mapper.mapFromDomain4
import app.rofoof.features.auth.data.mapper.mapFromModel6

import app.rofoof.features.profile.data.data_source.ProfileRemoteDataSource
import app.rofoof.features.profile.domain.model.UpdateProfileRequest
import app.rofoof.features.profile.domain.model.UpdateProfileResponse
import app.rofoof.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.json.JSONObject
import retrofit2.HttpException
import javax.inject.Inject
import kotlin.code

class ProfileRepositoryImpl @Inject constructor(
    private val profileRemoteDataSource: ProfileRemoteDataSource,
    private val checkInternet: CheckInternet,
) : ProfileRepository {
    override suspend fun updateProfile(domain: UpdateProfileRequest): Flow<DataState<UpdateProfileResponse>> =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = profileRemoteDataSource.updateProfile(
                        model = domain.mapFromDomain4(),
                        token = AppPreferences.getAccessToken()
                    )
                    if (response.code == Constants.SUCCESS) {
                        emit(DataState.Success(response.data!!.mapFromModel6()))
                        Log.e("TAG", "login:response.data ${response.data}", )

                    } else {
                        emit(DataState.Failure(message = response.message))
                        Log.e("TAG", "login: response ${response.message}")
                    }
                } catch (exception: HttpException) {

                    val errorBody = exception.response()?.errorBody()
                    if (errorBody != null) {
                        val errorMessage =   JSONObject(errorBody.string())
                            .optString("message", "Unknown error")

                        emit(DataState.Failure(message = errorMessage))
                    } else {
                        emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
                    }
                }
            } else {
                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
            }
        }


}
