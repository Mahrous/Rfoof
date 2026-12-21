package app.rofoof.features.auth.data.repository

import android.util.Log
import app.rofoof.core.app.Constants
import app.rofoof.core.common.DataState
import app.rofoof.core.network.CheckInternet
import app.rofoof.core.network.ConstantsErrorHandler
import app.rofoof.core.network.handleError
import app.rofoof.features.auth.data.data_source.AuthRemoteDataSource
import app.rofoof.features.auth.data.mapper.mapFromDomain
import app.rofoof.features.auth.data.mapper.mapFromModel
import app.rofoof.features.auth.data.mapper.mapFromModel5

import app.rofoof.features.auth.domain.model.*
import app.rofoof.features.auth.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.json.JSONObject
import retrofit2.HttpException
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authRemoteDataSource: AuthRemoteDataSource,
    private val checkInternet: CheckInternet,
) : AuthRepository {
    override suspend fun login(domain: LoginRequest): Flow<DataState<LoginResponse>> = flow {
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = authRemoteDataSource.login(
                    model = domain.mapFromDomain()
                )
                if (response.code == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromModel5()))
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
