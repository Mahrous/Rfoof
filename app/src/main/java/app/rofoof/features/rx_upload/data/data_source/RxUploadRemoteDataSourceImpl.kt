package app.rofoof.features.rx_upload.data.data_source



import app.rofoof.api.DemoAppApi
import javax.inject.Inject

class RxUploadRemoteDataSourceImpl @Inject constructor(
    private val api: DemoAppApi
) : RxUploadRemoteDataSource {


}