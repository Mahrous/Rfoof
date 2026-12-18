package app.rofoof.features.profile.data.data_source



import app.rofoof.api.DemoAppApi
import javax.inject.Inject

class ProfileRemoteDataSourceImpl @Inject constructor(
    private val api: DemoAppApi
) : ProfileRemoteDataSource {


}