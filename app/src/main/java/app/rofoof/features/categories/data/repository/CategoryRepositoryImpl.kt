package app.rofoof.features.categories.data.repository

import android.util.Log
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.Constants
import app.rofoof.core.common.DataState
import app.rofoof.core.network.CheckInternet
import app.rofoof.core.network.ConstantsErrorHandler
import app.rofoof.core.network.handleError
import app.rofoof.features.categories.data.data_source.CategoryRemoteDataSource
import app.rofoof.features.categories.data.mapper.mapFromList
import app.rofoof.features.categories.data.mapper.mapFromModel2
import app.rofoof.features.categories.data.mapper.mapFromModel3
import app.rofoof.features.categories.domain.model.Categories
import app.rofoof.features.categories.domain.model.Category
import app.rofoof.features.categories.domain.repository.CategoryRepository
import app.rofoof.features.stores.data.mapper.mapFromModel5
import app.rofoof.features.stores.domain.model.Stores
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.json.JSONObject
import retrofit2.HttpException

import javax.inject.Inject

class CategoryRepositoryImpl @Inject constructor(
    private val categoryRemoteDataSource: CategoryRemoteDataSource,
    private val checkInternet: CheckInternet,
) : CategoryRepository {


    override suspend fun getStoresWithCategory(
        id: String
    ): Flow<DataState<Stores>> =
        flow{

            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = categoryRemoteDataSource.getStoresWithCategory(
                        id = id,
                        token = AppPreferences.getAccessToken()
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

    override suspend fun getCategories(): Flow<DataState<Categories>> = flow {

        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = categoryRemoteDataSource.getCategories(
                    token = AppPreferences.getAccessToken()
                )
                if (response.code == Constants.SUCCESS) {
                    emit(DataState.Success(response.data!!.mapFromModel3()))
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
