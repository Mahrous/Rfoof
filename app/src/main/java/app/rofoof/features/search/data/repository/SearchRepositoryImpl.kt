package app.rofoof.features.search.data.repository

import android.util.Log
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.Constants
import app.rofoof.core.common.DataState
import app.rofoof.core.network.CheckInternet
import app.rofoof.core.network.ConstantsErrorHandler
import app.rofoof.core.network.handleError

import app.rofoof.features.search.data.data_source.SearchRemoteDataSource
import app.rofoof.features.search.data.mapper.mapFromModel2
import app.rofoof.features.search.domain.model.SearchResponse
import app.rofoof.features.search.domain.repository.SearchRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.json.JSONObject
import retrofit2.HttpException
import java.net.SocketTimeoutException
import javax.inject.Inject

class SearchRepositoryImpl @Inject constructor(
    private val searchRemoteDataSource: SearchRemoteDataSource,
    private val checkInternet: CheckInternet,
) : SearchRepository {
    override suspend fun search(domain: String): Flow<DataState<SearchResponse>> =
    flow {

        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = searchRemoteDataSource.search(
                    query = domain
                )
                if (response.code == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromModel2()))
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
