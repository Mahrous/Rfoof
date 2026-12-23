package app.rofoof.features.profile.data.repository

import android.util.Log
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.Constants
import app.rofoof.core.common.DataState
import app.rofoof.core.network.CheckInternet
import app.rofoof.core.network.ConstantsErrorHandler
import app.rofoof.core.network.handleError
import app.rofoof.features.auth.data.mapper.mapFromDomain3
import app.rofoof.features.auth.data.mapper.mapFromDomain4
import app.rofoof.features.auth.data.mapper.mapFromModel6
import app.rofoof.features.auth.domain.model.RefreshRequest
import app.rofoof.features.profile.data.data_source.ProfileRemoteDataSource
import app.rofoof.features.profile.data.mapper.mapFromModel
import app.rofoof.features.profile.data.mapper.mapFromModel2
import app.rofoof.features.profile.data.mapper.mapToModel
import app.rofoof.features.profile.data.response.RecentlyViewResponseDto
import app.rofoof.features.profile.data.response.UnreadNotificationCountResponseDTO
import app.rofoof.features.profile.domain.model.About
import app.rofoof.features.profile.domain.model.RecentlyViews
import app.rofoof.features.profile.domain.model.Support
import app.rofoof.features.profile.domain.model.UpdateProfileRequest
import app.rofoof.features.profile.domain.model.UpdateProfileResponse
import app.rofoof.features.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.json.JSONObject
import retrofit2.HttpException
import java.net.SocketTimeoutException
import javax.inject.Inject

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

    override suspend fun aboutApp(): Flow<DataState<About>> =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = profileRemoteDataSource.aboutApp(

                    )
                    if (response.code == Constants.SUCCESS) {
                        emit(DataState.Success(response.data!!.mapFromModel()))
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



    override suspend fun support(): Flow<DataState<Support>> =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = profileRemoteDataSource.support()

                    if (response.code == Constants.SUCCESS) {
                        emit(DataState.Success(response.data!!.mapFromModel2()))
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



    override suspend fun termsAndConditions(): Flow<DataState<About>> =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = profileRemoteDataSource.termsAndConditions()
                    if (response.code == Constants.SUCCESS) {
                        emit(DataState.Success(response.data!!.mapFromModel()))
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

    override suspend fun deleteProfile(): Flow<DataState<Unit>> =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = profileRemoteDataSource.deleteProfile(
                        token = AppPreferences.getAccessToken()
                    )
                    if (response.code == Constants.SUCCESS) {
                        emit(DataState.Success(response.data!!))
                    } else {
                        emit(DataState.Failure(message = response.message))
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

    override suspend fun logOut(domain: RefreshRequest): Flow<DataState<Unit>> =
    flow{
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = profileRemoteDataSource.logOut(
                    token = AppPreferences.getAccessToken(),
                    model = domain.mapFromDomain3()
                )
                if (response.code == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!))
                } else {
                    emit(DataState.Failure(message = response.message))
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

    override suspend fun getUnreadNotifications(domain: Unit): Flow<DataState<UnreadNotificationCountResponseDTO>> =
        flow {

            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = profileRemoteDataSource.getUnreadNotifications(
                        token = AppPreferences.getAccessToken()
                    )
                    if (response.code == Constants.SUCCESS) {
                        emit(DataState.Success(response.data!!))
                        Log.e("TAG", "login:response.data ${response.data}")

                    } else {
                        emit(DataState.Failure(message = response.message))
                        Log.e("TAG", "login: response ${response.message}")
                    }
                } catch (exception: SocketTimeoutException) {
                    emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))

                } catch (exception: HttpException) {

                    val errorBody = exception.response()?.errorBody()
                    if (errorBody != null) {
                        val errorMessage = JSONObject(errorBody.string())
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

    override suspend fun getRecentViewedStores(domain: Unit): Flow<DataState<RecentlyViews>> =
        flow {

            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = profileRemoteDataSource.getRecentViewedStores(
                        token = AppPreferences.getAccessToken()
                    )
                    if (response.code == Constants.SUCCESS) {
                        emit(DataState.Success(response.data!!.mapToModel()))
                        Log.e("TAG", "login:response.data ${response.data}")

                    } else {
                        emit(DataState.Failure(message = response.message))
                        Log.e("TAG", "login: response ${response.message}")
                    }
                } catch (exception: SocketTimeoutException) {
                    emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))

                } catch (exception: HttpException) {

                    val errorBody = exception.response()?.errorBody()
                    if (errorBody != null) {
                        val errorMessage = JSONObject(errorBody.string())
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
