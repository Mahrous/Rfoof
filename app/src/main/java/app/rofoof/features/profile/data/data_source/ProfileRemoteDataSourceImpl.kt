package app.rofoof.features.profile.data.data_source



import app.rofoof.api.RfoofApi
import javax.inject.Inject

class ProfileRemoteDataSourceImpl @Inject constructor(
    private val api: RfoofApi
) : ProfileRemoteDataSource {


}