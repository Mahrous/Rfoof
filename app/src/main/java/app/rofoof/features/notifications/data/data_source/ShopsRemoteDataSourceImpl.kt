package app.rofoof.features.notifications.data.data_source



import app.rofoof.api.RfoofApi
import app.rofoof.features.search.data.data_source.RxUploadRemoteDataSource
import javax.inject.Inject

class ShopsRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : RxUploadRemoteDataSource {


}