package app.rofoof.features.home.data.repository

import android.util.Log
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.Constants
import app.rofoof.core.common.DataState
import app.rofoof.core.network.CheckInternet
import app.rofoof.core.network.ConstantsErrorHandler
import app.rofoof.core.network.handleError
import app.rofoof.features.home.data.data_source.HomeRemoteDataSource
import app.rofoof.features.home.data.mapper.HomeMapper
import app.rofoof.features.home.domain.model.HomeSection
import app.rofoof.features.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.json.JSONObject
import retrofit2.HttpException
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val homeRemoteDataSource: HomeRemoteDataSource,
    private val checkInternet: CheckInternet,
    private val homeMapper: HomeMapper
) : HomeRepository {

    override suspend fun getHome(
        domain: Unit
    ): Flow<DataState<List<HomeSection>>> = flow {

        emit(DataState.Loading)

        if (checkInternet.isCheck()) {
            try {
                val response = homeRemoteDataSource.getHome(AppPreferences.getAccessToken())
                if (response.code == Constants.SUCCESS) {
                    val homeSections = homeMapper.map(response)
                    Log.d("HomeRepository", "Home sections: $homeSections")
                    emit(DataState.Success(homeSections))
                } else {
                    emit(DataState.Failure(message = response.message))
                    Log.e("HomeRepository", "Response error: ${response.message}")
                }

            } catch (exception: HttpException) {

                val errorMessage = try {
                    exception.response()
                        ?.errorBody()
                        ?.string()
                        ?.let { JSONObject(it).optString("message") }
                        ?.takeIf { it.isNotBlank() }
                        ?: ConstantsErrorHandler.EXCEPTION_MESSAGE
                } catch (e: Exception) {
                    ConstantsErrorHandler.EXCEPTION_MESSAGE
                }

                emit(DataState.Failure(message = errorMessage))

            } catch (exception: Exception) {

                Log.e(
                    "HomeRepository",
                    "getHome failed",
                    exception
                )

                emit(
                    DataState.Failure(
                        uiText = handleError(
                            ConstantsErrorHandler.EXCEPTION_MESSAGE
                        )
                    )
                )

            }

        } else {
            emit(
                DataState.Failure(
                    uiText = handleError(
                        ConstantsErrorHandler.EXCEPTION_MESSAGE
                    )
                )
            )
        }
    }
}
