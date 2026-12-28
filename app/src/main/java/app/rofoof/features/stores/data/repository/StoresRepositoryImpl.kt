package app.rofoof.features.stores.data.repository

import android.util.Log
import app.rofoof.core.app.AppPreferences
import app.rofoof.core.app.Constants
import app.rofoof.core.common.DataState
import app.rofoof.core.network.CheckInternet
import app.rofoof.core.network.ConstantsErrorHandler
import app.rofoof.core.network.handleError
import app.rofoof.features.stores.data.data_source.StoresRemoteDataSource
import app.rofoof.features.stores.data.mapper.mapFromDomain6
import app.rofoof.features.stores.data.mapper.mapFromDomain7
import app.rofoof.features.stores.data.mapper.mapFromDomain8
import app.rofoof.features.stores.data.mapper.mapFromModel12
import app.rofoof.features.stores.data.mapper.mapFromModel13
import app.rofoof.features.stores.data.mapper.mapFromModel4
import app.rofoof.features.stores.data.mapper.mapFromModel5
import app.rofoof.features.stores.data.mapper.mapListFromModel
import app.rofoof.features.stores.data.request.AddFavoriteRequestDto
import app.rofoof.features.stores.data.response.BranchesResponseDto
import app.rofoof.features.stores.data.response.ProductResponseDto
import app.rofoof.features.stores.domain.model.AddAndUpdateBranchRequest
import app.rofoof.features.stores.domain.model.AddAndUpdateProductRequest
import app.rofoof.features.stores.domain.model.AddAndUpdateStoreRequest
import app.rofoof.features.stores.domain.model.Product
import app.rofoof.features.stores.domain.model.ProductsResponse
import app.rofoof.features.stores.domain.model.Store
import app.rofoof.features.stores.domain.model.Stores
import app.rofoof.features.stores.domain.model.StoresFilter
import app.rofoof.features.stores.domain.repository.StoresRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.json.JSONObject
import retrofit2.HttpException

import javax.inject.Inject
import kotlin.collections.map

class StoresRepositoryImpl @Inject constructor(
    private val storesRemoteDataSource: StoresRemoteDataSource,
    private val checkInternet: CheckInternet,
) : StoresRepository {
    override suspend fun getStores(

        model: StoresFilter
    ): Flow<DataState<Stores>> =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = storesRemoteDataSource.getStores(
                        model = model.mapFromDomain6(),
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


    override suspend fun getStoreDetails(
        id: String
    ): Flow<DataState<Store>> =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = storesRemoteDataSource.getStoreDetails(
                        id = id,
                        token = AppPreferences.getAccessToken()
                    )
                    if (response.code == Constants.SUCCESS) {
                        emit(DataState.Success(response.data!!.mapFromModel4()))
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

    override suspend fun getRegisteredStores(): Flow<DataState<List<Store>>> =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = storesRemoteDataSource.getRegisteredStores(
                        token = AppPreferences.getAccessToken()
                    )
                    if (response.code == Constants.SUCCESS) {
                        emit(DataState.Success(response.data!!.mapListFromModel()))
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

    override suspend fun createStore(model: AddAndUpdateStoreRequest): Flow<DataState<Unit>> =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = storesRemoteDataSource.createStore(
                        token = AppPreferences.getAccessToken(),
                        model = model.mapFromDomain7(),

                    )

                    if (response.code == Constants.SUCCESS || response.code == Constants.SUCCESS_BUT_PENDING) {
                        emit(DataState.Success(Unit))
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
    override suspend fun updateStore(model: AddAndUpdateStoreRequest): Flow<DataState<Unit>> =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = storesRemoteDataSource.updateStore(
                        token = AppPreferences.getAccessToken(),
                        model = model.mapFromDomain7(),

                    )

                    if (response.code == Constants.SUCCESS || response.code == Constants.SUCCESS_BUT_PENDING) {
                        emit(DataState.Success(Unit))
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

    override suspend fun deleteStore(id: String): Flow<DataState<Unit>>  =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = storesRemoteDataSource.deleteStore(
                        token = AppPreferences.getAccessToken(),
                        id = id
                    )

                    if (response.code == Constants.SUCCESS || response.code == Constants.SUCCESS_BUT_PENDING) {
                        emit(DataState.Success(Unit))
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

    override suspend fun addFavorite(model: AddFavoriteRequestDto): Flow<DataState<Unit>>  =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = storesRemoteDataSource.addFavorite(
                        token = AppPreferences.getAccessToken(),
                        model = model
                    )

                    if (response.code == Constants.SUCCESS || response.code == Constants.SUCCESS_BUT_PENDING) {
                        emit(DataState.Success(Unit))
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

    override suspend fun addProduct(model: AddAndUpdateProductRequest): Flow<DataState<Unit>> =
        flow{
        emit(DataState.Loading)
        if (checkInternet.isCheck()) {
            try {
                val response = storesRemoteDataSource.addProduct(
                    token = AppPreferences.getAccessToken(),
                    model = model.mapFromDomain8(),

                    )

                if (response.code == Constants.SUCCESS || response.code == Constants.SUCCESS_BUT_PENDING) {
                    emit(DataState.Success(Unit))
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

    override suspend fun updateProduct(model: AddAndUpdateProductRequest): Flow<DataState<Unit>> =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = storesRemoteDataSource.updateProduct(
                        token = AppPreferences.getAccessToken(),
                        model = model.mapFromDomain8(),

                        )

                    if (response.code == Constants.SUCCESS || response.code == Constants.SUCCESS_BUT_PENDING) {
                        emit(DataState.Success(Unit))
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

    override suspend fun deleteProduct(id: String): Flow<DataState<Unit>> =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = storesRemoteDataSource.deleteProduct(
                        token = AppPreferences.getAccessToken(),
                        id = id
                    )

                    if (response.code == Constants.SUCCESS || response.code == Constants.SUCCESS_BUT_PENDING) {
                        emit(DataState.Success(Unit))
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


    override suspend fun getProducts(storeId: String): Flow<DataState<List<Product>>>  =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = storesRemoteDataSource.getProducts(
                        token = AppPreferences.getAccessToken(),
                        storeId = storeId
                    )

                    if (response.code == Constants.SUCCESS || response.code == Constants.SUCCESS_BUT_PENDING) {
                        emit(DataState.Success(data = response.data!!.map { it.mapFromModel12() }))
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


    override suspend fun getProduct(id: String): Flow<DataState<Product>>  =
        flow{
            emit(DataState.Loading)
            if (checkInternet.isCheck()) {
                try {
                    val response = storesRemoteDataSource.getProduct(
                        token = AppPreferences.getAccessToken(),
                        id = id
                    )

                    if (response.code == Constants.SUCCESS || response.code == Constants.SUCCESS_BUT_PENDING) {
                        emit(DataState.Success(data = response.data!!.mapFromModel12()))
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


//    override suspend fun addBranch(request: AddAndUpdateBranchRequest): Flow<DataState<Unit>>  =
//        flow{
//            emit(DataState.Loading)
//            if (checkInternet.isCheck()) {
//                try {
//                    val response = storesRemoteDataSource.addBranch(
//                        token = AppPreferences.getAccessToken(),
//                        request = request,
//                        storeId = request
//
//                    )
//
//                    if (response.code == Constants.SUCCESS || response.code == Constants.SUCCESS_BUT_PENDING) {
//                        emit(DataState.Success(data = response.data!!.mapFromModel12()))
//                        Log.e("TAG", "login:response.data ${response.data}", )
//
//                    } else {
//                        emit(DataState.Failure(message = response.message))
//                        Log.e("TAG", "login: response ${response.message}")
//                    }
//                } catch (exception: HttpException) {
//
//                    val errorBody = exception.response()?.errorBody()
//                    if (errorBody != null) {
//                        val errorMessage =   JSONObject(errorBody.string())
//                            .optString("message", "Unknown error")
//
//                        emit(DataState.Failure(message = errorMessage))
//                    } else {
//                        emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
//                    }
//                }
//            } else {
//                emit(DataState.Failure(uiText = handleError(ConstantsErrorHandler.EXCEPTION_MESSAGE)))
//            }
//
//        }
//
//
//    override suspend fun updateBranch(request: AddAndUpdateStoreRequest): Flow<DataState<Unit>> {
//        TODO("Not yet implemented")
//    }
//
//    override suspend fun getBranches(storeId: String): Flow<DataState<BranchesResponseDto>> {
//        TODO("Not yet implemented")
//    }

}
